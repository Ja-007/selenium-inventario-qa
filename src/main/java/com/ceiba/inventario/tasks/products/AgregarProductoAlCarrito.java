package com.ceiba.inventario.tasks.products;

import com.ceiba.inventario.ui.product.ProductPage;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/** Agrega al carrito el producto de menor o mayor precio y guarda su nombre en memoria. */
public class AgregarProductoAlCarrito implements Task {

    public static final String CLAVE_MENOR_PRECIO = "PRODUCTO_MENOR_PRECIO";
    public static final String CLAVE_MAYOR_PRECIO = "PRODUCTO_MAYOR_PRECIO";

    private enum CriterioPrecio {
        MENOR_PRECIO,
        MAYOR_PRECIO
    }

    private record CandidatoProducto(WebElementFacade tarjeta, String nombre, BigDecimal precio) {}

    private final CriterioPrecio criterio;

    public AgregarProductoAlCarrito(CriterioPrecio criterio) {
        this.criterio = criterio;
    }

    public static AgregarProductoAlCarrito deMenorPrecio() {
        return instrumented(AgregarProductoAlCarrito.class, CriterioPrecio.MENOR_PRECIO);
    }

    public static AgregarProductoAlCarrito deMayorPrecio() {
        return instrumented(AgregarProductoAlCarrito.class, CriterioPrecio.MAYOR_PRECIO);
    }

    @Override
    @Step("{0} agrega al carrito el producto de #criterio")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(ProductPage.ITEMS_PRODUCTO, WebElementStateMatchers.isVisible())
                        .forNoMoreThan(10).seconds()
        );

        List<WebElementFacade> tarjetas = ProductPage.ITEMS_PRODUCTO.resolveAllFor(actor);
        if (tarjetas.isEmpty()) {
            throw new IllegalStateException("No se encontraron productos visibles en el catálogo.");
        }

        List<CandidatoProducto> candidatos = tarjetas.stream()
                .map(this::mapearCandidato)
                .toList();

        Comparator<CandidatoProducto> comparador = Comparator.comparing(CandidatoProducto::precio);
        CandidatoProducto elegido = (criterio == CriterioPrecio.MENOR_PRECIO)
                ? candidatos.stream().min(comparador).orElseThrow()
                : candidatos.stream().max(comparador).orElseThrow();

        WebElement botonAgregar = elegido.tarjeta.findElement(
                By.cssSelector("button[data-test^='add-to-cart'], button[data-testid^='add-to-cart'], button.btn_inventory")
        );
        botonAgregar.click();

        String claveMemoria = (criterio == CriterioPrecio.MENOR_PRECIO)
                ? CLAVE_MENOR_PRECIO
                : CLAVE_MAYOR_PRECIO;
        actor.remember(claveMemoria, elegido.nombre());
    }

    private CandidatoProducto mapearCandidato(WebElementFacade tarjeta) {
        String nombre = tarjeta.findElement(
                By.cssSelector("[data-test='inventory-item-name'], [data-testid='inventory-item-name'], .inventory_item_name")
        ).getText().trim();

        String textoPrecio = tarjeta.findElement(
                By.cssSelector("[data-test='inventory-item-price'], [data-testid='inventory-item-price'], .inventory_item_price")
        ).getText().trim();

        return new CandidatoProducto(tarjeta, nombre, parsearPrecio(textoPrecio));
    }

    private BigDecimal parsearPrecio(String textoPrecio) {
        String limpio = textoPrecio.replaceAll("[^0-9.,]", "").trim();
        if (limpio.contains(",") && limpio.contains(".")) {
            limpio = limpio.replace(",", "");
        } else if (limpio.contains(",") && !limpio.contains(".")) {
            limpio = limpio.replace(",", ".");
        }
        return new BigDecimal(limpio);
    }
}