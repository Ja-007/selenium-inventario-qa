package com.ceiba.inventario.api.interactions;


import com.ceiba.inventario.api.services.RestfulBookerClient;
import com.ceiba.inventario.api.tasks.CrearReservaApi;
import io.restassured.response.Response;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class EliminarReservaApi implements Interaction {

    private final RestfulBookerClient client = new RestfulBookerClient();

    public static EliminarReservaApi creada() {
        return instrumented(EliminarReservaApi.class);
    }

    @Override
    @Step("{0} elimina la reserva creada mediante DELETE /booking/{id}")
    public <T extends Actor> void performAs(T actor) {
        Integer bookingId = actor.recall(CrearReservaApi.CLAVE_BOOKING_ID);
        if (bookingId == null) {
            throw new IllegalStateException("No existe bookingid en memoria para eliminar.");
        }

        actor.attemptsTo(AutenticarRestfulBooker.siEsNecesario());
        String token = actor.recall(AutenticarRestfulBooker.CLAVE_TOKEN);

        Response response = client.eliminarReserva(bookingId, token);
        actor.remember(CrearReservaApi.CLAVE_ULTIMA_RESPUESTA, response);
    }
}