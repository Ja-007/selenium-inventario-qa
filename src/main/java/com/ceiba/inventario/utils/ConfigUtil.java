package com.ceiba.inventario.utils;

/** Resuelve propiedades de configuración desde sistema, variables de entorno o valores por defecto. */
public final class ConfigUtil {

    private ConfigUtil() {
    }

    public static String get(String propertyName, String environmentVariable) {
        String value = System.getProperty(propertyName);
        if (value == null || value.isBlank()) {
            value = System.getenv(environmentVariable);
        }
        return value;
    }

    public static String getOrDefault(
            String propertyName,
            String environmentVariable,
            String defaultValue) {
        String value = get(propertyName, environmentVariable);
        return value == null || value.isBlank()
                ? defaultValue
                : value;
    }

    public static String getRequired(
            String propertyName,
            String environmentVariable) {
        String value = get(propertyName, environmentVariable);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException(
                    "No se encontró configuración para: "
                            + propertyName
                            + " / "
                            + environmentVariable
            );
        }
        return value;
    }
}