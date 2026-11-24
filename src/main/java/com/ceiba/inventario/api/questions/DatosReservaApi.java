package com.ceiba.inventario.api.questions;

import com.ceiba.inventario.api.tasks.CrearReservaApi;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import java.util.Map;
import java.util.Objects;

/** Compara los campos y fechas de la respuesta API contra el payload enviado. */
public class DatosReservaApi implements Question<Boolean> {

    public static DatosReservaApi coincidenConEnviados() {
        return new DatosReservaApi();
    }

    @Override
    @Step("{0} valida que los datos recibidos coincidan con los enviados")
    @SuppressWarnings("unchecked")
    public Boolean answeredBy(Actor actor) {
        Map<String, Object> esperado = actor.recall(CrearReservaApi.CLAVE_PAYLOAD_ACTIVO);
        Response response = actor.recall(CrearReservaApi.CLAVE_ULTIMA_RESPUESTA);
        JsonPath json = response.jsonPath();
        String base = json.get("booking") != null ? "booking." : "";

        Map<String, String> fechasEsperadas = (Map<String, String>) esperado.get("bookingdates");

        return Objects.equals(esperado.get("firstname"), json.getString(base + "firstname"))
                && Objects.equals(esperado.get("lastname"), json.getString(base + "lastname"))
                && Objects.equals(esperado.get("totalprice"), json.getInt(base + "totalprice"))
                && Objects.equals(esperado.get("depositpaid"), json.getBoolean(base + "depositpaid"))
                && Objects.equals(fechasEsperadas.get("checkin"), json.getString(base + "bookingdates.checkin"))
                && Objects.equals(fechasEsperadas.get("checkout"), json.getString(base + "bookingdates.checkout"))
                && Objects.equals(esperado.get("additionalneeds"), json.getString(base + "additionalneeds"));
    }
}