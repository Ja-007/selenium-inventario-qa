package com.ceiba.inventario.api.services;

import com.ceiba.inventario.api.utils.ApiConfig;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import net.serenitybdd.core.Serenity;
import net.serenitybdd.rest.SerenityRest;

import java.util.Map;

public class RestfulBookerClient {

    public Response autenticar() {
        Map<String, Object> bodyAuth = Map.of(
                "username", ApiConfig.usuario(),
                "password", ApiConfig.password()
        );

        Response response = SerenityRest.given()
                .baseUri(ApiConfig.obtenerBaseUrl())
                .contentType(ContentType.JSON)
                .body(bodyAuth)
                .when()
                .post("/auth");

        trazar("POST " + ApiConfig.obtenerBaseUrl() + "/auth", bodyAuth, response);
        return response;
    }

    public Response crearReserva(Map<String, Object> payload) {
        Response response = SerenityRest.given()
                .baseUri(ApiConfig.obtenerBaseUrl())
                .contentType("application/json; charset=UTF-8")
                .accept("application/json")
                .body(payload)
                .when()
                .post("/booking");

        trazar("POST " + ApiConfig.obtenerBaseUrl() + "/booking", payload, response);
        return response;
    }

    public Response obtenerReserva(int bookingId) {
        Response response = SerenityRest.given()
                .baseUri(ApiConfig.obtenerBaseUrl())
                .header("Accept", "application/json")
                .when()
                .get("/booking/{id}", bookingId);

        trazar("GET " + ApiConfig.obtenerBaseUrl() + "/booking/" + bookingId, null, response);
        return response;
    }

    public Response actualizarReserva(int bookingId, String token, Map<String, Object> payload) {
        Response response = SerenityRest.given()
                .baseUri(ApiConfig.obtenerBaseUrl())
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("Cookie", "token=" + token)
                .body(payload)
                .when()
                .put("/booking/{id}", bookingId);

        trazar("PUT " + ApiConfig.obtenerBaseUrl() + "/booking/" + bookingId, payload, response);
        return response;
    }

    public Response eliminarReserva(int bookingId, String token) {
        Response response = SerenityRest.given()
                .baseUri(ApiConfig.obtenerBaseUrl())
                .contentType(ContentType.JSON)
                .header("Cookie", "token=" + token)
                .when()
                .delete("/booking/{id}", bookingId);

        trazar("DELETE " + ApiConfig.obtenerBaseUrl() + "/booking/" + bookingId, null, response);
        return response;
    }

    private void trazar(String endpoint, Object requestBody, Response response) {
        String detalle = String.format(
                "[API RESTFUL-BOOKER]%nEndpoint: %s%nRequest Body: %s%nStatus: %d%nTiempo: %d ms%nContent-Type: %s%nResponse Body: %s",
                endpoint,
                requestBody != null ? requestBody.toString() : "(sin body)",
                response.getStatusCode(),
                response.getTime(),
                response.getHeader("Content-Type"),
                response.asString()
        );
        System.out.println(detalle);
        Serenity.recordReportData()
                .withTitle("Solicitud y Respuesta - " + endpoint)
                .andContents(detalle);
    }
}