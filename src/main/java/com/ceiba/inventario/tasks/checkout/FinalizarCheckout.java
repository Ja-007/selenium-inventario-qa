package com.ceiba.inventario.tasks.checkout;

import com.ceiba.inventario.ui.checkout.CheckoutPage;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/** Confirma la compra en el resumen de checkout y espera la pantalla de confirmación. */
public class FinalizarCheckout implements Task {

    public static FinalizarCheckout deCompra() {
        return instrumented(FinalizarCheckout.class);
    }

    @Override
    @Step("{0} confirma y finaliza la compra")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(CheckoutPage.BTN_FINISH, WebElementStateMatchers.isVisible())
                        .forNoMoreThan(10).seconds(),
                Click.on(CheckoutPage.BTN_FINISH),
                WaitUntil.the(CheckoutPage.CONTENEDOR_CONFIRMACION, WebElementStateMatchers.isVisible())
                        .forNoMoreThan(10).seconds()
        );
    }
}