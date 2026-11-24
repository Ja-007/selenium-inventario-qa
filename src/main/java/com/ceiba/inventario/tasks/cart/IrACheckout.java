package com.ceiba.inventario.tasks.cart;

import com.ceiba.inventario.ui.cart.CartPage;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/** Espera el botón de checkout en el carrito y navega hacia el flujo de compra. */
public class IrACheckout implements Task {

    public static IrACheckout desdeElCarrito() {
        return instrumented(IrACheckout.class);
    }

    @Override
    @Step("{0} avanza desde el carrito hacia el checkout")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(CartPage.BTN_CHECKOUT, WebElementStateMatchers.isVisible())
                        .forNoMoreThan(10).seconds(),
                Click.on(CartPage.BTN_CHECKOUT)
        );
    }
}