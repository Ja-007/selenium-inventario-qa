package com.ceiba.inventario.api.questions;

import com.ceiba.inventario.api.tasks.CrearReservaApi;
import com.ceiba.inventario.api.utils.ApiConfig;
import io.restassured.response.Response;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

/** Verifica que el tiempo de respuesta HTTP no supere el umbral configurado en milisegundos. */
public class TiempoRespuestaApi implements Question<Boolean> {

    private final long umbralMs;

    public TiempoRespuestaApi(long umbralMs) {
        this.umbralMs = umbralMs;
    }

    public static TiempoRespuestaApi dentroDelUmbralConfigurado() {
        return new TiempoRespuestaApi(ApiConfig.umbralRespuestaMs());
    }

    @Override
    @Step("{0} valida que el tiempo de respuesta sea menor a #umbralMs ms")
    public Boolean answeredBy(Actor actor) {
        Response response = actor.recall(CrearReservaApi.CLAVE_ULTIMA_RESPUESTA);
        return response.getTime() < umbralMs;
    }
}