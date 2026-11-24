package com.ceiba.inventario.steps.comunes;

import com.ceiba.inventario.models.formularios.autenticacion.Credenciales;
import com.ceiba.inventario.models.formularios.autenticacion.CredencialesDemo;
import com.ceiba.inventario.tasks.autenticacion.HacerLogin;
import com.ceiba.inventario.ui.LoginPage;
import com.ceiba.inventario.ui.home.MenuPrincipal;
import io.cucumber.java.es.Dado;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.util.Locale;

public class AutenticacionSteps { // Reutilizacion de logica de login

    // Asegurar que después de autenticarse se dirija al módulo de productos mediante el menú lateral
    @Dado("que el {string} está autenticado y se encuentra en el módulo Productos")
    public void queElUsuarioEstaAutenticadoYSeEncuentraEnElModuloProductos(String rol) {
        Actor actor = OnStage.theActorCalled(rol);
        Credenciales credenciales = resolverCredencialesPorRol(rol);

        actor.attemptsTo(
                Open.browserOn(new LoginPage()),
                HacerLogin.con(credenciales),
                WaitUntil.the(MenuPrincipal.BTN_MENU_HAMBURGUESA, WebElementStateMatchers.isClickable()).forNoMoreThan(10).seconds(),
                Click.on(MenuPrincipal.BTN_MENU_HAMBURGUESA),
                WaitUntil.the(MenuPrincipal.MENU_ALL_ITEMS, WebElementStateMatchers.isVisible()).forNoMoreThan(15).seconds(),
                Click.on(MenuPrincipal.MENU_ALL_ITEMS)
        );
    }

    private Credenciales resolverCredencialesPorRol(String rol) {
        if (rol == null || rol.isBlank()) { // usuario por defecto
            return CredencialesDemo.STANDARD_USER;
        }

        return switch (rol.trim().toLowerCase(Locale.ROOT)) {
            case "standard_user" -> CredencialesDemo.STANDARD_USER;
            case "locked_out_user" -> CredencialesDemo.LOCKED_OUT_USER;
            case "problem_user" -> CredencialesDemo.PROBLEM_USER;
            case "performance_glitch_user" -> CredencialesDemo.PERFORMANCE_GLITCH_USER;
            case "error_user" -> CredencialesDemo.ERROR_USER;
            case "visual_user" -> CredencialesDemo.VISUAL_USER;
            case "standard_user_contrasenia_incorrecta", "clave_incorrecta" ->
                    CredencialesDemo.STANDARD_USER_CONTRASENIA_INCORRECTA;
            default -> throw new IllegalArgumentException(
                    "Rol/usuario no soportado o no configurado en CredencialesDemo: " + rol
            );
        };
    }
}