package com.ceiba.inventario.tasks.products;

import com.ceiba.inventario.ui.cart.CartPage;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/** Abre el carrito, elimina el producto de mayor precio y guarda su nombre en memoria. */
public class EliminarProductoMasCaroDelCarrito implements Task {

    public static final String CLAVE_PRODUCTO_ELIMINADO = "PRODUCTO_ELIMINADO_MAYOR_PRECIO";

    private record ItemCarrito(WebElementFacade fila, String nombre, BigDecimal precio) {}

    public static EliminarProductoMasCaroDelCarrito delCarrito() {
        return instrumented(EliminarProductoMasCaroDelCarrito.class);
    }

    @Override
    @Step("{0} identifica y elimina del carrito el producto de mayor precio")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(CartPage.LNK_CARRITO, WebElementStateMatchers.isVisible())
                        .forNoMoreThan(10).seconds(),
                Click.on(CartPage.LNK_CARRITO),
                WaitUntil.the(CartPage.ITEMS_CARRITO, WebElementStateMatchers.isVisible())
                        .forNoMoreThan(10).seconds()
        );

        List<WebElementFacade> filas = CartPage.ITEMS_CARRITO.resolveAllFor(actor);
        if (filas.isEmpty()) {
            throw new IllegalStateException("El carrito no contiene ítems para evaluar y eliminar.");
        }

        List<ItemCarrito> items = filas.stream()
                .map(this::mapearItem)
                .toList();

        ItemCarrito masCaro = items.stream()
                .max(Comparator.comparing(ItemCarrito::precio))
                .orElseThrow();

        WebElement botonRemover = masCaro.fila.findElement(
                By.cssSelector("button[data-test^='remove'], button[data-testid^='remove'], button.cart_button")
        );
        botonRemover.click();

        actor.remember(CLAVE_PRODUCTO_ELIMINADO, masCaro.nombre);
    }

    private ItemCarrito mapearItem(WebElementFacade fila) {
        String nombre = fila.findElement(
                By.cssSelector("[data-test='inventory-item-name'], [data-testid='inventory-item-name'], .inventory_item_name")
        ).getText().trim();

        String textoPrecio = fila.findElement(
                By.cssSelector("[data-test='inventory-item-price'], [data-testid='inventory-item-price'], .inventory_item_price")
        ).getText().trim();

        return new ItemCarrito(fila, nombre, parsearPrecio(textoPrecio));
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