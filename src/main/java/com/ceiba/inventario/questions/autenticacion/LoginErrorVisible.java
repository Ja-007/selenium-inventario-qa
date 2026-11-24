package com.ceiba.inventario.questions.autenticacion;

import com.ceiba.inventario.ui.LoginPage;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.Serenity;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

public class LoginErrorVisible implements Question<Boolean> {

    public static LoginErrorVisible esVisible() {
        return new LoginErrorVisible();
    }

    @Override
    @Step("{0} valida que se muestre el mensaje de error en el inicio de sesión")
    public Boolean answeredBy(Actor actor) {
        actor.attemptsTo(
                WaitUntil.the(LoginPage.LBL_ERROR_MESSAGE, WebElementStateMatchers.isVisible())
                        .forNoMoreThan(10).seconds()
        );


        return LoginPage.LBL_ERROR_MESSAGE.resolveFor(actor).isVisible();
    }
}