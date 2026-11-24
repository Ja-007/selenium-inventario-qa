package com.ceiba.inventario.questions.checkout;

import com.ceiba.inventario.ui.checkout.CheckoutPage;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

/** Verifica que el contenedor y el título de confirmación de compra sean visibles. */
public class CompraConfirmada implements Question<Boolean> {

    public static CompraConfirmada esVisible() {
        return new CompraConfirmada();
    }

    @Override
    @Step("{0} valida que se muestre la confirmación de compra")
    public Boolean answeredBy(Actor actor) {
        actor.attemptsTo(
                WaitUntil.the(CheckoutPage.CONTENEDOR_CONFIRMACION, WebElementStateMatchers.isVisible())
                        .forNoMoreThan(10).seconds()
        );

        boolean contenedorVisible = CheckoutPage.CONTENEDOR_CONFIRMACION.resolveFor(actor).isVisible();
        boolean encabezadoVisible = CheckoutPage.LBL_CONFIRMACION_TITULO.resolveFor(actor).isVisible();
        return contenedorVisible && encabezadoVisible;
    }
}