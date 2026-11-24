package com.ceiba.inventario.models.formularios.autenticacion;

public final class CredencialesDemo {

    private CredencialesDemo() {
    }

    // A futuro se pueden reemplazar por grupos de variables con valores encriptados desde pipeline
    public static final Credenciales STANDARD_USER =
            new Credenciales(
                    "standard_user",
                    "secret_sauce"
            );

    public static final Credenciales STANDARD_USER_CONTRASENIA_INCORRECTA =
            new Credenciales(
                    "standard_user",
                    "incorrecta"
            );

    public static final Credenciales LOCKED_OUT_USER =
            new Credenciales(
                    "locked_out_user",
                    "secret_sauce"
            );

    public static final Credenciales PROBLEM_USER =
            new Credenciales(
                    "problem_user",
                    "secret_sauce"
            );

    public static final Credenciales PERFORMANCE_GLITCH_USER =
            new Credenciales(
                    "performance_glitch_user",
                    "secret_sauce"
            );

    public static final Credenciales ERROR_USER =
            new Credenciales(
                    "error_user",
                    "secret_sauce"
            );

    public static final Credenciales VISUAL_USER =
            new Credenciales(
                    "visual_user",
                    "secret_sauce"
            );
}