package com.ceiba.inventario.steps.autenticacion;

import com.ceiba.inventario.models.formularios.autenticacion.CredencialesDemo;
import com.ceiba.inventario.questions.home.MenuVisible;
import com.ceiba.inventario.questions.autenticacion.LoginErrorMessage;
import com.ceiba.inventario.questions.autenticacion.LoginErrorVisible;
import com.ceiba.inventario.tasks.autenticacion.HacerLogin;
import com.ceiba.inventario.ui.LoginPage;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class IniciarSesionSteps {

    @Dado("el usuario se encuentra en la página de autenticación")
    public void abrirAplicacion(){
        Actor actor  = OnStage.theActorCalled("Usuario");

        actor.attemptsTo(
                Open.browserOn(new LoginPage())
        );
    }
    @Cuando("inicia sesión con credenciales válidas")
    public void ingresarCredenciales() {

        actorActual().attemptsTo(
                HacerLogin.con(
                        CredencialesDemo.STANDARD_USER
                )
        );
    }

    @Entonces("visualiza el home")
    public void home() {

        actorActual().should(
                seeThat(
                        MenuVisible.logoutEsVisible()
                )
        );
    }

    private Actor actorActual() {
        return net.serenitybdd.screenplay.actors.OnStage
                .theActorInTheSpotlight();
    }

    @Cuando("inicia sesión con clave incorrecta")
    public void iniciaSesiónConClaveIncorrecta() {
        actorActual().attemptsTo(
                HacerLogin.con(
                        CredencialesDemo.STANDARD_USER_CONTRASENIA_INCORRECTA
                )
        );
    }

    @Entonces("no se le debe permitir el acceso")
    public void sePresentaMensajeDeError() {
        actorActual().should(
                seeThat(
                        LoginErrorVisible.esVisible()
                )
        );

    }

    @Y("debe ver el mensaje de error {string}")
    public void debeVerElMensajeDeError(String mensajeEsperado) {
        String esperadoNormalizado = mensajeEsperado.trim().replaceAll("\\s+", " ");

        actorActual().should(
                seeThat(
                        "el mensaje de error mostrado en pantalla",
                        LoginErrorMessage.text(),
                        equalTo(esperadoNormalizado)
                )
        );
    }
}