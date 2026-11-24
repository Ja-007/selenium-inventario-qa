package com.ceiba.inventario.ui.checkout;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CheckoutPage extends PageObject {

    // --- Paso 1: Información ---
    public static final Target INPUT_FIRST_NAME = Target
            .the("campo de nombre")
            .located(By.cssSelector(
                    "[data-test='firstName'], #first-name, input[name='firstName']"
            ));

    public static final Target INPUT_LAST_NAME = Target
            .the("campo de apellido")
            .located(By.cssSelector(
                    "[data-test='lastName'], #last-name, input[name='lastName']"
            ));

    public static final Target INPUT_POSTAL_CODE = Target
            .the("campo de código postal")
            .located(By.cssSelector(
                    "[data-test='postalCode'], #postal-code, input[name='postalCode']"
            ));

    public static final Target BTN_CONTINUE = Target
            .the("botón continuar en checkout")
            .located(By.cssSelector(
                    "[data-test='continue'], #continue, input[type='submit']"
            ));

    // --- Paso 2: Resumen (Overview) ---
    public static final Target CONTENEDOR_RESUMEN = Target
            .the("contenedor del resumen de checkout")
            .located(By.cssSelector(
                    "[data-test='checkout-summary-container'], #checkout_summary_container"
            ));

    public static final Target LBL_SUBTOTAL = Target
            .the("etiqueta de subtotal")
            .located(By.cssSelector(
                    "[data-test='subtotal-label'], .summary_subtotal_label"
            ));

    public static final Target LBL_IMPUESTO = Target
            .the("etiqueta de impuesto")
            .located(By.cssSelector(
                    "[data-test='tax-label'], .summary_tax_label"
            ));

    public static final Target LBL_TOTAL = Target
            .the("etiqueta de total")
            .located(By.cssSelector(
                    "[data-test='total-label'], .summary_total_label"
            ));

    public static final Target BTN_FINISH = Target
            .the("botón finalizar compra")
            .located(By.cssSelector(
                    "[data-test='finish'], #finish, button[name='finish']"
            ));

    // --- Paso 3: Confirmación ---
    public static final Target CONTENEDOR_CONFIRMACION = Target
            .the("contenedor de confirmación de compra")
            .located(By.cssSelector(
                    "[data-test='checkout-complete-container'], #checkout_complete_container"
            ));

    public static final Target LBL_CONFIRMACION_TITULO = Target
            .the("título de confirmación de compra")
            .located(By.cssSelector(
                    "[data-test='complete-header'], .complete-header"
            ));


    // En CheckoutPage.java

    public static final Target LBL_ERROR_CHECKOUT = Target.the("mensaje de error del formulario checkout")
            .locatedBy("h3[data-test='error'], .error-message-container h3");
}