package com.ceiba.inventario.steps.checkout;

import com.ceiba.inventario.questions.cart.ProductosEnCarrito;
import com.ceiba.inventario.questions.checkout.CompraConfirmada;
import com.ceiba.inventario.questions.checkout.TotalesCheckoutConDecimales;
import com.ceiba.inventario.questions.checkout.TotalesCheckoutValidos;
import com.ceiba.inventario.tasks.cart.IrACheckout;
import com.ceiba.inventario.tasks.checkout.CompletarInformacionCheckout;
import com.ceiba.inventario.tasks.checkout.FinalizarCheckout;
import com.ceiba.inventario.tasks.checkout.ValidarErroresCamposObligatoriosCheckout;
import io.cucumber.java.es.*;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

import static com.ceiba.inventario.ui.cart.CartPage.LNK_CARRITO;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.is;

public class CheckoutSteps {

//FLUJO1

    // 5. Completar el checkout (abre carrito, verifica productos seleccionados, inicia checkout y diligencia datos)
    @Y("completa el checkout")
    public void completaElCheckout() {
        actorActual().attemptsTo(
                Click.on(LNK_CARRITO)
        );

        actorActual().should(
                seeThat(
                        "los productos de menor y mayor precio en el carrito",
                        ProductosEnCarrito.seleccionadosEstanPresentes(),
                        is(true)
                )
        );

        actorActual().attemptsTo(
                IrACheckout.desdeElCarrito(),
                CompletarInformacionCheckout.conDatosPorDefecto()
        );
    }

    // 6. Validar mediante fórmula en código: Subtotal + Impuesto = Total
    @Entonces("debe validar que subtotal más impuesto sea igual al total")
    public void debeValidarQueSubtotalMasImpuestoSeaIgualAlTotal() {
        actorActual().should(
                seeThat(
                        "la fórmula Subtotal + Impuesto = Total",
                        TotalesCheckoutValidos.subtotalMasImpuestoIgualATotal(),
                        is(true)
                )
        );
    }
    @Entonces("debe validar que subtotal más impuesto sea igual al total tolerando decimales")
    public void validarSubtotalMasImpuestoIgualAlTotalTolerandoDecimales() {
        OnStage.theActorInTheSpotlight().should(
                seeThat(TotalesCheckoutConDecimales.subtotalMasImpuestoIgualATotal(), is(true))
        );
    }

    // 7. Finalizar orden y validar confirmación de compra
    @Y("debe validar la confirmación de la compra")
    public void debeValidarLaConfirmacionDeLaCompra() {
        actorActual().attemptsTo(
                FinalizarCheckout.deCompra()
        );

        actorActual().should(
                seeThat(
                        "la confirmación de la compra",
                        CompraConfirmada.esVisible(),
                        is(true)
                )
        );
    }
//FLUJO2
    @Cuando("avanza al formulario de checkout")
    public void avanzaAlFormularioDeCheckout() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                IrACheckout.desdeElCarrito()
        );
    }

    @Entonces("debe validar los mensajes de error obligatorios al intentar continuar sin datos completos")
    public void debeValidarLosMensajesDeErrorObligatoriosAlIntentarContinuarSinDatosCompletos() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                ValidarErroresCamposObligatoriosCheckout.enSecuencia()
        );
    }

    private Actor actorActual() {
        return OnStage.theActorInTheSpotlight();
    }
}