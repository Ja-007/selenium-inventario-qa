package com.ceiba.inventario.api.questions;

import com.ceiba.inventario.api.tasks.CrearReservaApi;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

/** Valida que el JSON de respuesta de reserva contenga la estructura y fechas requeridas. */
public class EstructuraReservaApi implements Question<Boolean> {

    private final boolean esperarEnvolturaPost;

    public EstructuraReservaApi(boolean esperarEnvolturaPost) {
        this.esperarEnvolturaPost = esperarEnvolturaPost;
    }

    public static EstructuraReservaApi deCreacion() {
        return new EstructuraReservaApi(true);
    }

    @Override
    @Step("{0} valida la estructura JSON de la reserva")
    public Boolean answeredBy(Actor actor) {
        Response response = actor.recall(CrearReservaApi.CLAVE_ULTIMA_RESPUESTA);
        JsonPath json = response.jsonPath();
        String base = esperarEnvolturaPost ? "booking." : "";

        return (!esperarEnvolturaPost || (json.get("bookingid") != null && json.get("booking") != null))
                && json.get(base + "bookingdates") != null
                && json.get(base + "bookingdates.checkin") != null
                && json.get(base + "bookingdates.checkout") != null;
    }
}