package com.ceiba.inventario.tasks.checkout;

import com.ceiba.inventario.ui.cart.CartPage;
import com.ceiba.inventario.ui.checkout.CheckoutPage;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/** Entra a checkout, llena solo los datos informados e intenta continuar esperando error. */
public class IntentarContinuarCheckoutConDatos implements Task {

    private final String nombre;
    private final String apellido;
    private final String codigoPostal;

    public IntentarContinuarCheckoutConDatos(String nombre, String apellido, String codigoPostal) {
        this.nombre = nombre == null ? "" : nombre;
        this.apellido = apellido == null ? "" : apellido;
        this.codigoPostal = codigoPostal == null ? "" : codigoPostal;
    }

    public static IntentarContinuarCheckoutConDatos incompletos(String nombre, String apellido, String codigoPostal) {
        return instrumented(IntentarContinuarCheckoutConDatos.class, nombre, apellido, codigoPostal);
    }

    public static IntentarContinuarCheckoutConDatos vacios() {
        return instrumented(IntentarContinuarCheckoutConDatos.class, "", "", "");
    }

    @Override
    @Step("{0} intenta continuar al checkout con datos incompletos (nombre='#nombre', apellido='#apellido', cp='#codigoPostal')")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(CartPage.BTN_CHECKOUT, WebElementStateMatchers.isVisible())
                        .forNoMoreThan(10).seconds(),
                Click.on(CartPage.BTN_CHECKOUT),
                WaitUntil.the(CheckoutPage.INPUT_FIRST_NAME, WebElementStateMatchers.isVisible())
                        .forNoMoreThan(10).seconds()
        );

        if (!nombre.isEmpty()) {
            actor.attemptsTo(Enter.theValue(nombre).into(CheckoutPage.INPUT_FIRST_NAME));
        }
        if (!apellido.isEmpty()) {
            actor.attemptsTo(Enter.theValue(apellido).into(CheckoutPage.INPUT_LAST_NAME));
        }
        if (!codigoPostal.isEmpty()) {
            actor.attemptsTo(Enter.theValue(codigoPostal).into(CheckoutPage.INPUT_POSTAL_CODE));
        }

        actor.attemptsTo(
                Click.on(CheckoutPage.BTN_CONTINUE),
                WaitUntil.the(CheckoutPage.LBL_ERROR_CHECKOUT, WebElementStateMatchers.isVisible())
                        .forNoMoreThan(10).seconds()
        );
    }
}