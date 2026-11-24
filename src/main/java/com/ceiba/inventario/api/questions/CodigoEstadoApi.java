package com.ceiba.inventario.api.questions;

import com.ceiba.inventario.api.tasks.CrearReservaApi;
import io.restassured.response.Response;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

/** Obtiene el código de estado HTTP de la última respuesta API almacenada en memoria. */
public class CodigoEstadoApi implements Question<Integer> {

    public static CodigoEstadoApi deUltimaRespuesta() {
        return new CodigoEstadoApi();
    }

    @Override
    @Step("{0} obtiene el código HTTP de la última respuesta API")
    public Integer answeredBy(Actor actor) {
        Response response = actor.recall(CrearReservaApi.CLAVE_ULTIMA_RESPUESTA);
        return response.getStatusCode();
    }
}