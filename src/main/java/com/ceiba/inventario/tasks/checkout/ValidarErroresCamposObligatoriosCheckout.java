package com.ceiba.inventario.tasks.checkout;

import com.ceiba.inventario.ui.checkout.CheckoutPage;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Clear;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.Keys;

import java.util.List;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/** Valida en secuencia los errores por campos obligatorios faltantes en checkout. */
public class ValidarErroresCamposObligatoriosCheckout implements Task {

    private record CasoValidacion(String nombre, String apellido, String codigoPostal, String errorEsperado) {}

    private static final List<CasoValidacion> CASOS = List.of(
            new CasoValidacion("", "", "", "Error: First Name is required"),
            new CasoValidacion("Javinson", "", "", "Error: Last Name is required"),
            new CasoValidacion("Javinson", "Perez", "", "Error: Postal Code is required")
    );

    public static ValidarErroresCamposObligatoriosCheckout enSecuencia() {
        return instrumented(ValidarErroresCamposObligatoriosCheckout.class);
    }

    @Override
    @Step("{0} valida los mensajes de error por campos obligatorios en el formulario de checkout")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(CheckoutPage.INPUT_FIRST_NAME, WebElementStateMatchers.isVisible())
                        .forNoMoreThan(10).seconds(),
                WaitUntil.the(CheckoutPage.BTN_CONTINUE, WebElementStateMatchers.isVisible())
                        .forNoMoreThan(10).seconds()
        );

        for (int i = 0; i < CASOS.size(); i++) {
            CasoValidacion caso = CASOS.get(i);

            establecerValor(actor, CheckoutPage.INPUT_FIRST_NAME, caso.nombre());
            establecerValor(actor, CheckoutPage.INPUT_LAST_NAME, caso.apellido());
            establecerValor(actor, CheckoutPage.INPUT_POSTAL_CODE, caso.codigoPostal());

            actor.attemptsTo(
                    Click.on(CheckoutPage.BTN_CONTINUE),
                    WaitUntil.the(CheckoutPage.LBL_ERROR_CHECKOUT, WebElementStateMatchers.isVisible())
                            .forNoMoreThan(10).seconds()
            );

            String rawText = CheckoutPage.LBL_ERROR_CHECKOUT.resolveFor(actor).getText();
            String errorActual = rawText == null ? "" : rawText.trim().replaceAll("\\s+", " ");

            if (!caso.errorEsperado().equals(errorActual)) {
                throw new AssertionError(String.format(
                        "Fallo en validación %d de checkout. Esperado: '%s' | Actual: '%s'",
                        i + 1, caso.errorEsperado(), errorActual
                ));
            }
        }
    }

    private void establecerValor(Actor actor, Target campo, String valor) {
        actor.attemptsTo(Clear.field(campo));
        String actual = campo.resolveFor(actor).getValue();
        if (actual != null && !actual.isEmpty()) {
            campo.resolveFor(actor).sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
        }
        if (!valor.isEmpty()) {
            actor.attemptsTo(Enter.theValue(valor).into(campo));
        }
    }
}