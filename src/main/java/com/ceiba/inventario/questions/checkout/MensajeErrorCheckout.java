package com.ceiba.inventario.questions.checkout;

import com.ceiba.inventario.ui.checkout.CheckoutPage;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

/** Obtiene y normaliza el texto de error mostrado en el formulario de checkout. */
public class MensajeErrorCheckout implements Question<String> {

    public static MensajeErrorCheckout texto() {
        return new MensajeErrorCheckout();
    }

    @Override
    @Step("{0} obtiene el mensaje de error mostrado en el formulario de checkout")
    public String answeredBy(Actor actor) {
        actor.attemptsTo(
                WaitUntil.the(CheckoutPage.LBL_ERROR_CHECKOUT, WebElementStateMatchers.isVisible())
                        .forNoMoreThan(10).seconds()
        );

        String rawText = CheckoutPage.LBL_ERROR_CHECKOUT.resolveFor(actor).getText();
        return rawText == null
                ? ""
                : rawText.trim().replaceAll("\\s+", " ");
    }
}