package com.ceiba.inventario.tasks.autenticacion;

import com.ceiba.inventario.interactions.EscribirCampo;
import com.ceiba.inventario.models.formularios.autenticacion.Credenciales;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static com.ceiba.inventario.ui.LoginPage.*;
import static net.serenitybdd.screenplay.Tasks.instrumented;

/** Completa usuario y contraseña en el formulario y envía el inicio de sesión. */
public class HacerLogin implements Task {

    private final Credenciales credenciales;

    public HacerLogin(Credenciales credenciales) {
        this.credenciales = credenciales;
    }

    public static HacerLogin con(Credenciales credenciales) {
        return instrumented(HacerLogin.class, credenciales);
    }

    @Override
    @Step("{0} se autentica con el usuario '#credenciales.nombreUsuario'")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                EscribirCampo.conEspera(INPUT_USERNAME, credenciales.nombreUsuario()),
                EscribirCampo.conEspera(INPUT_PASSWORD, credenciales.contrasenia()),
                Click.on(BTN_SIGN_IN)
        );
    }
}