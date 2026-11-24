package com.ceiba.inventario.api.tasks;

import com.ceiba.inventario.api.interactions.AutenticarRestfulBooker;
import com.ceiba.inventario.api.services.RestfulBookerClient;
import com.ceiba.inventario.api.utils.DatosReservaBuilder;
import io.restassured.response.Response;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import java.util.Map;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/** Autentica si es necesario, actualiza la reserva guardada y registra payload y respuesta. */
public class ActualizarReservaApi implements Task {

    private final RestfulBookerClient client = new RestfulBookerClient();

    public static ActualizarReservaApi conNuevosDatos() {
        return instrumented(ActualizarReservaApi.class);
    }

    @Override
    @Step("{0} actualiza la reserva mediante PUT /booking/{id}")
    public <T extends Actor> void performAs(T actor) {
        Integer bookingId = actor.recall(CrearReservaApi.CLAVE_BOOKING_ID);
        if (bookingId == null) {
            throw new IllegalStateException("No hay bookingid disponible para actualizar.");
        }

        actor.attemptsTo(AutenticarRestfulBooker.siEsNecesario());
        String token = actor.recall(AutenticarRestfulBooker.CLAVE_TOKEN);

        Map<String, Object> payloadActualizado = DatosReservaBuilder.reservaActualizada();
        Response response = client.actualizarReserva(bookingId, token, payloadActualizado);

        actor.remember(CrearReservaApi.CLAVE_PAYLOAD_ACTIVO, payloadActualizado);
        actor.remember(CrearReservaApi.CLAVE_ULTIMA_RESPUESTA, response);
    }
}