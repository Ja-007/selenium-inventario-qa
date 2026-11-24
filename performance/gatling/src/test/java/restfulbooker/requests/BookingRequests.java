package restfulbooker.requests;

import io.gatling.javaapi.http.HttpRequestActionBuilder;

import static io.gatling.javaapi.http.HttpDsl.http;
import static io.gatling.javaapi.http.HttpDsl.status;

/**
 * Definiciones reutilizables de endpoints para Restful Booker.
 */
public final class BookingRequests {

    private BookingRequests() {
    }

    public static HttpRequestActionBuilder warmUpGetBookings() {
        return http("Warm-up - GET /booking")
                .get("/booking")
                .check(status().is(200));
    }

    public static HttpRequestActionBuilder getBookings() {
        return http("GET /booking")
                .get("/booking")
                .check(status().is(200));
    }
}