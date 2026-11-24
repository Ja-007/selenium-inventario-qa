package restfulbooker.config;

import io.gatling.javaapi.http.HttpProtocolBuilder;

import static io.gatling.javaapi.http.HttpDsl.http;

/**
 * Configuración HTTP compartida para las pruebas de rendimiento de Restful Booker.
 */
public final class BookingHttpConfig {

    private static final String DEFAULT_BASE_URL = "https://restful-booker.herokuapp.com";

    private BookingHttpConfig() {
    }

    public static String baseUrl() {
        return System.getProperty("api.baseUrl", DEFAULT_BASE_URL);
    }

    public static HttpProtocolBuilder protocol() {
        return http
                .baseUrl(baseUrl())
                .acceptHeader("application/json")
                .contentTypeHeader("application/json");
    }
}