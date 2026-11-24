package com.ceiba.inventario.api.utils;

import com.ceiba.inventario.utils.ConfigUtil;
import net.serenitybdd.core.di.SerenityInfrastructure;
import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import net.thucydides.model.util.EnvironmentVariables;

/** Resuelve URL base, credenciales y umbral de respuesta de API desde sistema, entorno o Serenity. */
public final class ApiConfig {

    private ApiConfig() {
    }

    private static String obtenerPropiedadSerenity(String propiedad) {
        EnvironmentVariables envVars = SerenityInfrastructure.getEnvironmentVariables();
        return EnvironmentSpecificConfiguration
                .from(envVars)
                .getProperty(propiedad);
    }

    public static String obtenerBaseUrl() {
        String target = obtenerPropiedad(
                "api.target",
                "API_TARGET",
                "restfulBooker"
        );

        String propBaseUrl = "api." + target + ".baseUrl";
        String envVarBaseUrl = "API_" + target.toUpperCase() + "_BASE_URL";

        String baseUrl = obtenerPropiedad(
                propBaseUrl,
                envVarBaseUrl,
                "https://restful-booker.herokuapp.com"
        );

        if (baseUrl.isBlank()) {
            throw new IllegalStateException(
                    "No se encontró la URL base para la API '" + target + "' (" + propBaseUrl + ")"
            );
        }

        return baseUrl.trim();
    }

    public static String usuario() {
        return obtenerPropiedad(
                "api.restfulBooker.auth.username",
                "RESTFUL_BOOKER_USER",
                "admin"
        );
    }

    public static String password() {
        return obtenerPropiedad(
                "api.restfulBooker.auth.password",
                "RESTFUL_BOOKER_PASS",
                "password123"
        );
    }

    public static long umbralRespuestaMs() {
        String valor = obtenerPropiedad(
                "api.restfulBooker.response.threshold.ms",
                "API_RESPONSE_THRESHOLD_MS",
                "3000"
        );
        return Long.parseLong(valor.trim());
    }

    public static String obtenerPropiedad(String clave, String envVar, String porDefecto) {
        String desdeConfigUtil = ConfigUtil.get(clave, envVar);
        if (desdeConfigUtil != null && !desdeConfigUtil.isBlank()) {
            return desdeConfigUtil.trim();
        }

        String desdeSerenity = obtenerPropiedadSerenity(clave);
        if (desdeSerenity != null && !desdeSerenity.isBlank()) {
            return desdeSerenity.trim();
        }

        return porDefecto;
    }
}