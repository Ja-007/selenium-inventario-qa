package com.ceiba.inventario.questions.api;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

/** Valida que el JSON de respuesta de reserva contenga los campos y fechas esperados. */
public class EstructuraReserva implements Question<Boolean> {

    private final Response response;
    private final boolean esperarEnvolturaCreacion;

    public EstructuraReserva(Response response, boolean esperarEnvolturaCreacion) {
        this.response = response;
        this.esperarEnvolturaCreacion = esperarEnvolturaCreacion;
    }

    public static EstructuraReserva deCreacion(Response response) {
        return new EstructuraReserva(response, true);
    }

    public static EstructuraReserva deReserva(Response response) {
        return new EstructuraReserva(response, false);
    }

    @Override
    @Step("{0} valida la estructura JSON de la respuesta de reserva")
    public Boolean answeredBy(Actor actor) {
        JsonPath json = response.jsonPath();
        String prefijo = esperarEnvolturaCreacion ? "booking." : "";

        boolean tieneBookingId = !esperarEnvolturaCreacion || json.get("bookingid") != null;
        boolean tieneObjetoBooking = !esperarEnvolturaCreacion || json.get("booking") != null;
        boolean tieneFechas = json.get(prefijo + "bookingdates") != null
                && json.get(prefijo + "bookingdates.checkin") != null
                && json.get(prefijo + "bookingdates.checkout") != null;

        return tieneBookingId && tieneObjetoBooking && tieneFechas;
    }
}