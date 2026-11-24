package com.ceiba.inventario.questions.checkout;

import com.ceiba.inventario.ui.checkout.CheckoutPage;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.Serenity;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.math.BigDecimal;

/** Valida que la suma exacta de subtotal e impuesto coincida con el total mostrado. */
public class TotalesCheckoutValidos implements Question<Boolean> {

    public static TotalesCheckoutValidos subtotalMasImpuestoIgualATotal() {
        return new TotalesCheckoutValidos();
    }

    @Override
    @Step("{0} valida que Subtotal + Impuesto sea igual al Total")
    public Boolean answeredBy(Actor actor) {
        actor.attemptsTo(
                WaitUntil.the(CheckoutPage.LBL_TOTAL, WebElementStateMatchers.isVisible())
                        .forNoMoreThan(10).seconds()
        );

        String textoSubtotal = CheckoutPage.LBL_SUBTOTAL.resolveFor(actor).getText();
        String textoImpuesto = CheckoutPage.LBL_IMPUESTO.resolveFor(actor).getText();
        String textoTotal = CheckoutPage.LBL_TOTAL.resolveFor(actor).getText();

        BigDecimal subtotal = parsearMonto(textoSubtotal);
        BigDecimal impuesto = parsearMonto(textoImpuesto);
        BigDecimal total = parsearMonto(textoTotal);

        BigDecimal sumaCalculada = subtotal.add(impuesto);
        boolean esValido = sumaCalculada.compareTo(total) == 0;

        String detalle = String.format(
                "[CHECKOUT - VALIDACION TOTALES] UI -> (%s | %s | %s) || Calculo -> Subtotal: %s + Impuesto: %s = %s vs Total UI: %s | Coincide: %s",
                textoSubtotal,
                textoImpuesto,
                textoTotal,
                subtotal.toPlainString(),
                impuesto.toPlainString(),
                sumaCalculada.toPlainString(),
                total.toPlainString(),
                esValido
        );

        System.out.println(detalle);
        Serenity.recordReportData()
                .withTitle("Detalle Validación Matemática Checkout")
                .andContents(detalle);

        return esValido;
    }

    private BigDecimal parsearMonto(String texto) {
        if (texto == null) {
            return BigDecimal.ZERO;
        }
        String limpio = texto.replaceAll("[^0-9.,]", "").trim();
        if (limpio.contains(",") && limpio.contains(".")) {
            limpio = limpio.replace(",", "");
        } else if (limpio.contains(",") && !limpio.contains(".")) {
            limpio = limpio.replace(",", ".");
        }
        return new BigDecimal(limpio);
    }
}