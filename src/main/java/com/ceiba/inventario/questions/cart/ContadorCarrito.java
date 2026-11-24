package com.ceiba.inventario.questions.cart;

import com.ceiba.inventario.ui.cart.CartPage;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

/** Retorna la cantidad numérica mostrada en el badge del carrito o cero si no está visible. */
public class ContadorCarrito implements Question<Integer> {

    public static ContadorCarrito valor() {
        return new ContadorCarrito();
    }

    @Override
    @Step("{0} consulta el contador actual del carrito")
    public Integer answeredBy(Actor actor) {
        boolean badgeVisible = CartPage.BADGE_CARRITO.resolveFor(actor).isVisible();
        return badgeVisible
                ? Integer.parseInt(CartPage.BADGE_CARRITO.resolveFor(actor).getText().trim())
                : 0;
    }
}