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

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/** Agrega al carrito una cantidad indicada de productos distintos y guarda sus nombres. */
public class AgregarCantidadProductosAlCarrito implements Task {

    public static final String CLAVE_PRODUCTOS_AGREGADOS = "PRODUCTOS_AGREGADOS_CARRITO";

    private final int cantidadDeseada;

    public AgregarCantidadProductosAlCarrito(int cantidadDeseada) {
        this.cantidadDeseada = cantidadDeseada;
    }

    public static AgregarCantidadProductosAlCarrito de(int cantidad) {
        return instrumented(AgregarCantidadProductosAlCarrito.class, cantidad);
    }

    @Override
    @Step("{0} agrega #cantidadDeseada productos diferentes al carrito")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(ProductPage.ITEMS_PRODUCTO, WebElementStateMatchers.isVisible())
                        .forNoMoreThan(10).seconds()
        );

        List<WebElementFacade> tarjetas = ProductPage.ITEMS_PRODUCTO.resolveAllFor(actor);
        if (tarjetas.size() < cantidadDeseada) {
            throw new IllegalStateException(
                    String.format("Se solicitaron %d productos, pero solo hay %d visibles.", cantidadDeseada, tarjetas.size())
            );
        }

        Set<String> nombresSeleccionados = new LinkedHashSet<>();

        for (WebElementFacade tarjeta : tarjetas) {
            if (nombresSeleccionados.size() == cantidadDeseada) {
                break;
            }

            String nombre = tarjeta.findElement(
                    By.cssSelector("[data-test='inventory-item-name'], [data-testid='inventory-item-name'], .inventory_item_name")
            ).getText().trim();

            if (nombresSeleccionados.add(nombre)) {
                WebElement botonAgregar = tarjeta.findElement(
                        By.cssSelector("button[data-test^='add-to-cart'], button[data-testid^='add-to-cart'], button.btn_inventory")
                );
                botonAgregar.click();
            }
        }

        actor.remember(CLAVE_PRODUCTOS_AGREGADOS, new ArrayList<>(nombresSeleccionados));
    }
}