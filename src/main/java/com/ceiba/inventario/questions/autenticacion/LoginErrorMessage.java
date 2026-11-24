package com.ceiba.inventario.questions.autenticacion;

import com.ceiba.inventario.ui.LoginPage;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

/** Espera el mensaje de error de login y retorna su texto normalizado. */
public class LoginErrorMessage implements Question<String> {

    public static LoginErrorMessage text() {
        return new LoginErrorMessage();
    }

    @Override
    @Step("{0} obtiene el mensaje de error mostrado en el inicio de sesión")
    public String answeredBy(Actor actor) {
        actor.attemptsTo(
                WaitUntil.the(LoginPage.LBL_ERROR_MESSAGE, WebElementStateMatchers.isVisible())
                        .forNoMoreThan(10).seconds()
        );
        String rawText = LoginPage.LBL_ERROR_MESSAGE.resolveFor(actor).getText();
        return rawText == null ? "" : rawText.trim().replaceAll("\\s+", " ");
    }
}