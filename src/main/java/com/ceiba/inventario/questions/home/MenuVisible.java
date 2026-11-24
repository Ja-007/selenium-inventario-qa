package com.ceiba.inventario.questions.home;

import com.ceiba.inventario.ui.home.MenuPrincipal;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

/** Abre el menú principal y verifica si la opción de logout está visible. */
public class MenuVisible implements Question<Boolean> {

    public static MenuVisible logoutEsVisible() {
        return new MenuVisible();
    }

    @Override
    @Step("{0} valida que el menú principal y la opción de logout sean visibles")
    public Boolean answeredBy(Actor actor) {
        actor.attemptsTo(
                WaitUntil.the(MenuPrincipal.BTN_MENU_HAMBURGUESA, WebElementStateMatchers.isVisible())
                        .forNoMoreThan(15).seconds(),
                Click.on(MenuPrincipal.BTN_MENU_HAMBURGUESA),
                WaitUntil.the(MenuPrincipal.MENU_LOGOUT, WebElementStateMatchers.isVisible())
                        .forNoMoreThan(5).seconds()
        );

        return MenuPrincipal.MENU_LOGOUT.resolveFor(actor).isVisible();
    }
}