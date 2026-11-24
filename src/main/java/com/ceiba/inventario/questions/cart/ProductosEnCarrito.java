package com.ceiba.inventario.questions.cart;

import com.ceiba.inventario.tasks.products.AgregarProductoAlCarrito;
import com.ceiba.inventario.ui.cart.CartPage;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.util.List;

import static com.ceiba.inventario.ui.cart.CartPage.LNK_CARRITO;

/** Abre el carrito y verifica si están presentes los productos recordados según el criterio. */
public class ProductosEnCarrito implements Question<Boolean> {

    private enum AlcanceValidacion {
        SOLO_MENOR_PRECIO,
        SOLO_MAYOR_PRECIO,
        AMBOS_EXTREMOS
    }

    private final AlcanceValidacion alcance;

    private ProductosEnCarrito(AlcanceValidacion alcance) {
        this.alcance = alcance;
    }

    public static ProductosEnCarrito menorPrecioEstaPresente() {
        return new ProductosEnCarrito(AlcanceValidacion.SOLO_MENOR_PRECIO);
    }

    public static ProductosEnCarrito mayorPrecioEstaPresente() {
        return new ProductosEnCarrito(AlcanceValidacion.SOLO_MAYOR_PRECIO);
    }

    public static ProductosEnCarrito seleccionadosEstanPresentes() {
        return new ProductosEnCarrito(AlcanceValidacion.AMBOS_EXTREMOS);
    }

    @Override
    @Step("{0} verifica los productos seleccionados en el carrito (#alcance)")
    public Boolean answeredBy(Actor actor) {
        actor.attemptsTo(
                Click.on(LNK_CARRITO),
                WaitUntil.the(CartPage.CONTENEDOR_CARRITO, WebElementStateMatchers.isVisible())
                        .forNoMoreThan(10).seconds()
        );

        List<String> nombresEnCarrito = CartPage.NOMBRES_ITEMS_CARRITO.resolveAllFor(actor).stream()
                .map(WebElementFacade::getText)
                .map(nombre -> nombre == null ? "" : nombre.trim())
                .toList();

        String menorEsperado = obtenerProductoRecordado(
                actor,
                AgregarProductoAlCarrito.CLAVE_MENOR_PRECIO,
                alcance == AlcanceValidacion.SOLO_MENOR_PRECIO || alcance == AlcanceValidacion.AMBOS_EXTREMOS
        );
        String mayorEsperado = obtenerProductoRecordado(
                actor,
                AgregarProductoAlCarrito.CLAVE_MAYOR_PRECIO,
                alcance == AlcanceValidacion.SOLO_MAYOR_PRECIO || alcance == AlcanceValidacion.AMBOS_EXTREMOS
        );

        return switch (alcance) {
            case SOLO_MENOR_PRECIO -> contieneNombre(nombresEnCarrito, menorEsperado);
            case SOLO_MAYOR_PRECIO -> contieneNombre(nombresEnCarrito, mayorEsperado);
            case AMBOS_EXTREMOS -> contieneNombre(nombresEnCarrito, menorEsperado)
                    && contieneNombre(nombresEnCarrito, mayorEsperado);
        };
    }

    private String obtenerProductoRecordado(Actor actor, String clave, boolean obligatorio) {
        String esperado = actor.recall(clave);
        if (obligatorio && (esperado == null || esperado.isBlank())) {
            throw new IllegalStateException(
                    "No se encontró en la memoria del actor el producto asociado a la clave: " + clave
            );
        }
        return esperado;
    }

    private boolean contieneNombre(List<String> nombresEnCarrito, String esperado) {
        if (esperado == null || esperado.isBlank()) {
            return false;
        }
        return nombresEnCarrito.stream()
                .anyMatch(actual -> actual.equalsIgnoreCase(esperado.trim()));
    }
}