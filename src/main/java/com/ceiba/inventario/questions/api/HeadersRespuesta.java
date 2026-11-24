package com.ceiba.inventario.questions.api;

import io.restassured.response.Response;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

/** Valida que el encabezado Content-Type de la respuesta HTTP coincida con el tipo esperado. */
public class HeadersRespuesta implements Question<Boolean> {

    private final Response response;
    private final String tipoEsperado;

    public HeadersRespuesta(Response response, String tipoEsperado) {
        this.response = response;
        this.tipoEsperado = tipoEsperado.toLowerCase();
    }

    public static HeadersRespuesta json(Response response) {
        return new HeadersRespuesta(response, "application/json");
    }

    public static HeadersRespuesta textoPlano(Response response) {
        return new HeadersRespuesta(response, "text/plain");
    }

    @Override
    @Step("{0} valida que el Content-Type de la respuesta sea válido")
    public Boolean answeredBy(Actor actor) {
        String contentType = response.getHeader("Content-Type");
        return contentType != null && contentType.toLowerCase().contains(tipoEsperado);
    }
}