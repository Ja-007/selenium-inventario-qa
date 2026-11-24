package com.ceiba.inventario.steps.products;

import com.ceiba.inventario.questions.cart.ContadorCarrito;
import com.ceiba.inventario.questions.cart.ProductosEnCarrito;
import com.ceiba.inventario.tasks.products.AgregarCantidadProductosAlCarrito;
import com.ceiba.inventario.tasks.products.AgregarProductoAlCarrito;
import com.ceiba.inventario.tasks.products.EliminarProductoMasCaroDelCarrito;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actors.OnStage;

import static com.ceiba.inventario.ui.cart.CartPage.LNK_CARRITO;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;

public class ProductosSteps {
//FLUJO1
    @Cuando("agrega al carrito el producto de menor precio")
    public void agregaAlCarritoElProductoDeMenorPrecio() {
        actorActual().attemptsTo(
                AgregarProductoAlCarrito.deMenorPrecio()
        );
    }

    @Y("agrega al carrito el producto de mayor precio")
    public void agregaAlCarritoElProductoDeMayorPrecio() {
        actorActual().attemptsTo(
                AgregarProductoAlCarrito.deMayorPrecio()
        );
    }

    @Entonces("debe ver el producto de menor precio agregado en el carrito")
    public void debeVerElProductoDeMenorPrecioAgregadoEnElCarrito() {
        actorActual().attemptsTo(Click.on(LNK_CARRITO));
        actorActual().should(
                seeThat(
                        "el producto de menor precio en el carrito",
                        ProductosEnCarrito.menorPrecioEstaPresente(),
                        is(true)
                )
        );
    }

    @Entonces("debe ver el producto de mayor precio agregado en el carrito")
    public void debeVerElProductoDeMayorPrecioAgregadoEnElCarrito() {
        actorActual().attemptsTo(Click.on(LNK_CARRITO));
        actorActual().should(
                seeThat(
                        "el producto de mayor precio en el carrito",
                        ProductosEnCarrito.mayorPrecioEstaPresente(),
                        is(true)
                )
        );
    }

    @Entonces("debe ver los productos de menor y mayor precio agregados en el carrito")
    public void debeVerLosProductosDeMenorYMayorPrecioAgregadosEnElCarrito() {
        actorActual().should(
                seeThat(
                        "los productos de menor y mayor precio en el carrito",
                        ProductosEnCarrito.seleccionadosEstanPresentes(),
                        is(true)
                )
        );
    }
    //FLUJO 2
    @Cuando("agrega {int} productos diferentes al carrito")
    public void agregaProductosDiferentesAlCarrito(int cantidad) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                AgregarCantidadProductosAlCarrito.de(cantidad)
        );
    }

    @Entonces("debe validar que el contador del carrito sea {int}")
    public void debeValidarQueElContadorDelCarritoSea(int cantidadEsperada) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(ContadorCarrito.valor(), equalTo(cantidadEsperada))
        );
    }

    @Cuando("elimina del carrito el producto de mayor precio")
    public void eliminaDelCarritoElProductoDeMayorPrecio() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                EliminarProductoMasCaroDelCarrito.delCarrito()
        );
    }
    private Actor actorActual() {
        return OnStage.theActorInTheSpotlight();
    }
}