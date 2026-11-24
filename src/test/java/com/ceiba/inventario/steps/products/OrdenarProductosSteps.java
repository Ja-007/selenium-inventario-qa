package com.ceiba.inventario.steps.products;

import com.ceiba.inventario.questions.products.ProductosOrdenados;
import com.ceiba.inventario.tasks.products.OrdenarProductos;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.is;

public class OrdenarProductosSteps {


    @Cuando("ordena los productos por precio de menor a mayor")
    public void ordenaLosProductosPorPrecioDeMenorAMayor() {
        actorActual().attemptsTo(
                OrdenarProductos.deMenorAMayorPrecio()
        );
    }

    @Entonces("debe ver los productos ordenados por precio de menor a mayor")
    public void debeVerLosProductosOrdenadosPorPrecioDeMenorAMayor() {
        actorActual().should(
                seeThat(
                        "los productos ordenados por precio de menor a mayor",
                        ProductosOrdenados.deMenorAMayorPrecio(),
                        is(true)
                )
        );
    }

    @Cuando("ordena los productos por precio de mayor a menor")
    public void ordenaLosProductosPorPrecioDeMayorAMayor() {
        actorActual().attemptsTo(
                OrdenarProductos.deMayorAMenorPrecio()
        );
    }

    @Entonces("debe ver los productos ordenados por precio de mayor a menor")
    public void debeVerLosProductosOrdenadosPorPrecioDeMayorAMayor() {
        actorActual().should(
                seeThat(
                        "los productos ordenados por precio de mayor a menor",
                        ProductosOrdenados.deMayorAMenorPrecio(),
                        is(true)
                )
        );
    }

    @Cuando("ordena los productos alfabéticamente de menor a mayor")
    public void ordenaLosProductosAlfabeticamenteDeMenorAMayor() {
        actorActual().attemptsTo(
                OrdenarProductos.deMenorAMayorAlfabeticamente()
        );
    }

    @Entonces("debe ver los productos ordenados alfabéticamente de menor a mayor")
    public void debeVerLosProductosOrdenadosAlfabeticamenteDeMenorAMayor() {
        actorActual().should(
                seeThat(
                        "los productos ordenados alfabéticamente de menor a mayor",
                        ProductosOrdenados.deMenorAMayorAlfabeticamente(),
                        is(true)
                )
        );
    }

    @Cuando("ordena los productos alfabéticamente de mayor a menor")
    public void ordenaLosProductosAlfabeticamenteDeMayorAMayor() {
        actorActual().attemptsTo(
                OrdenarProductos.deMayorAMenorAlfabeticamente()
        );
    }

    @Entonces("debe ver los productos ordenados alfabéticamente de mayor a menor")
    public void debeVerLosProductosOrdenadosAlfabeticamenteDeMayorAMayor() {
        actorActual().should(
                seeThat(
                        "los productos ordenados alfabéticamente de mayor a menor",
                        ProductosOrdenados.deMayorAMenorAlfabeticamente(),
                        is(true)
                )
        );
    }

    private Actor actorActual() {
        return OnStage.theActorInTheSpotlight();
    }
}