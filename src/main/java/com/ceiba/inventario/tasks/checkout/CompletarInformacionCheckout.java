package com.ceiba.inventario.tasks.checkout;

import com.ceiba.inventario.ui.checkout.CheckoutPage;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/** Diligencia los datos del comprador en checkout, continúa y espera el resumen. */
public class CompletarInformacionCheckout implements Task {

    private final String nombre;
    private final String apellido;
    private final String codigoPostal;

    public CompletarInformacionCheckout(String nombre, String apellido, String codigoPostal) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.codigoPostal = codigoPostal;
    }

    public static CompletarInformacionCheckout conDatosPorDefecto() {
        return instrumented(
                CompletarInformacionCheckout.class,
                "Juan",
                "Perez",
                "110111"
        );
    }

    @Override
    @Step("{0} completa la información del comprador y continúa al resumen")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(CheckoutPage.INPUT_FIRST_NAME, WebElementStateMatchers.isVisible())
                        .forNoMoreThan(10).seconds(),
                Enter.theValue(nombre).into(CheckoutPage.INPUT_FIRST_NAME),
                Enter.theValue(apellido).into(CheckoutPage.INPUT_LAST_NAME),
                Enter.theValue(codigoPostal).into(CheckoutPage.INPUT_POSTAL_CODE),
                Click.on(CheckoutPage.BTN_CONTINUE),
                WaitUntil.the(CheckoutPage.CONTENEDOR_RESUMEN, WebElementStateMatchers.isVisible())
                        .forNoMoreThan(10).seconds()
        );
    }
}