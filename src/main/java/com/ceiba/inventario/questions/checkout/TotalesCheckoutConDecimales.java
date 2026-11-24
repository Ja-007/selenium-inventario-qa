package com.ceiba.inventario.questions.checkout;

import com.ceiba.inventario.ui.checkout.CheckoutPage;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.Serenity;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.math.BigDecimal;
import java.math.RoundingMode;
/** Valida subtotal más impuesto redondeado a dos decimales para evitar falsos fallos por decimales de moneda. */
public class TotalesCheckoutConDecimales implements Question<Boolean> {

    private static final int ESCALA_MONEDA = 2;

    public static TotalesCheckoutConDecimales subtotalMasImpuestoIgualATotal() {
        return new TotalesCheckoutConDecimales();
    }

    @Override
    @Step("{0} valida que Subtotal + Impuesto sea igual al Total tolerando decimales de moneda")
    public Boolean answeredBy(Actor actor) {
        actor.attemptsTo(
                WaitUntil.the(CheckoutPage.LBL_TOTAL, WebElementStateMatchers.isVisible())
                        .forNoMoreThan(10).seconds()
        );

        String textoSubtotal = CheckoutPage.LBL_SUBTOTAL.resolveFor(actor).getText();
        String textoImpuesto = CheckoutPage.LBL_IMPUESTO.resolveFor(actor).getText();
        String textoTotal = CheckoutPage.LBL_TOTAL.resolveFor(actor).getText();

        BigDecimal subtotalCrudo = parsearMonto(textoSubtotal);
        BigDecimal impuestoCrudo = parsearMonto(textoImpuesto);
        BigDecimal totalCrudo = parsearMonto(textoTotal);

        BigDecimal subtotal = subtotalCrudo.setScale(ESCALA_MONEDA, RoundingMode.HALF_UP);
        BigDecimal impuesto = impuestoCrudo.setScale(ESCALA_MONEDA, RoundingMode.HALF_UP);
        BigDecimal total = totalCrudo.setScale(ESCALA_MONEDA, RoundingMode.HALF_UP);

        BigDecimal sumaRedondeada = subtotal.add(impuesto).setScale(ESCALA_MONEDA, RoundingMode.HALF_UP);
        boolean esValido = sumaRedondeada.compareTo(total) == 0;

        String detalle = String.format(
                "[CHECKOUT - VALIDACION TOTALES TOLERANTE DECIMALES] UI -> (%s | %s | %s) || Crudos -> (%s + %s = %s) || Redondeados(2 dec) -> Subtotal: %s + Impuesto: %s = %s vs Total UI: %s | Coincide: %s",
                textoSubtotal,
                textoImpuesto,
                textoTotal,
                subtotalCrudo.toPlainString(),
                impuestoCrudo.toPlainString(),
                subtotalCrudo.add(impuestoCrudo).toPlainString(),
                subtotal.toPlainString(),
                impuesto.toPlainString(),
                sumaRedondeada.toPlainString(),
                total.toPlainString(),
                esValido
        );

        System.out.println(detalle);
        Serenity.recordReportData()
                .withTitle("Detalle Validación Checkout (Tolerante a Decimales)")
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