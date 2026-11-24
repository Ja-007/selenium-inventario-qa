package com.ceiba.inventario.api.questions;

import com.ceiba.inventario.api.tasks.CrearReservaApi;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

/** Valida que los campos y fechas obligatorios de una reserva estén presentes en la respuesta. */
public class CamposObligatoriosApi implements Question<Boolean> {

    public static CamposObligatoriosApi presentes() {
        return new CamposObligatoriosApi();
    }

    @Override
    @Step("{0} valida que los campos obligatorios de la reserva estén presentes")
    public Boolean answeredBy(Actor actor) {
        Response response = actor.recall(CrearReservaApi.CLAVE_ULTIMA_RESPUESTA);
        JsonPath json = response.jsonPath();
        String base = json.get("booking") != null ? "booking." : "";

        String firstname = json.getString(base + "firstname");
        String lastname = json.getString(base + "lastname");
        Object totalprice = json.get(base + "totalprice");
        Object depositpaid = json.get(base + "depositpaid");
        String checkin = json.getString(base + "bookingdates.checkin");
        String checkout = json.getString(base + "bookingdates.checkout");

        return firstname != null && !firstname.isBlank()
                && lastname != null && !lastname.isBlank()
                && totalprice != null
                && depositpaid != null
                && checkin != null && !checkin.isBlank()
                && checkout != null && !checkout.isBlank();
    }
}