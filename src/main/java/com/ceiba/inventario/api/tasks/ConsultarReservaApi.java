package com.ceiba.inventario.api.tasks;

import com.ceiba.inventario.api.services.RestfulBookerClient;
import io.restassured.response.Response;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/** Consulta una reserva por id guardado o explícito y almacena la respuesta en el actor. */
public class ConsultarReservaApi implements Task {

    private final RestfulBookerClient client = new RestfulBookerClient();
    private final Integer idEspecifico;

    public ConsultarReservaApi(Integer idEspecifico) {
        this.idEspecifico = idEspecifico;
    }

    public static ConsultarReservaApi porIdGuardado() {
        return instrumented(ConsultarReservaApi.class, (Integer) null);
    }

    public static ConsultarReservaApi conId(int id) {
        return instrumented(ConsultarReservaApi.class, id);
    }

    @Override
    @Step("{0} consulta una reserva mediante GET /booking/{id}")
    public <T extends Actor> void performAs(T actor) {
        Integer bookingId = idEspecifico != null
                ? idEspecifico
                : actor.recall(CrearReservaApi.CLAVE_BOOKING_ID);

        if (bookingId == null) {
            throw new IllegalStateException("No hay bookingid disponible para consultar.");
        }

        Response response = client.obtenerReserva(bookingId);
        actor.remember(CrearReservaApi.CLAVE_ULTIMA_RESPUESTA, response);
    }
}