package com.ceiba.inventario.api.questions;

import com.ceiba.inventario.api.tasks.CrearReservaApi;
import io.restassured.response.Response;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

/** Valida que el encabezado Content-Type de la última respuesta incluya el valor esperado. */
public class HeadersApi implements Question<Boolean> {

    private final String contenidoEsperado;

    public HeadersApi(String contenidoEsperado) {
        this.contenidoEsperado = contenidoEsperado;
    }

    public static HeadersApi contentTypeContiene(String esperado) {
        return new HeadersApi(esperado);
    }

    @Override
    @Step("{0} valida que el header Content-Type contenga '#contenidoEsperado'")
    public Boolean answeredBy(Actor actor) {
        Response response = actor.recall(CrearReservaApi.CLAVE_ULTIMA_RESPUESTA);
        String contentType = response.getHeader("Content-Type");
        return contentType != null && contentType.toLowerCase().contains(contenidoEsperado.toLowerCase());
    }
}