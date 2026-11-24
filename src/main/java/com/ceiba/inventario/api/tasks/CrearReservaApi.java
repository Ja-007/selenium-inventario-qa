package com.ceiba.inventario.api.tasks;

import com.ceiba.inventario.api.services.RestfulBookerClient;
import com.ceiba.inventario.api.utils.DatosReservaBuilder;
import io.restassured.response.Response;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import java.util.Map;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/** Crea una reserva inicial en Restful Booker y guarda el id, payload y respuesta en el actor. */
public class CrearReservaApi implements Task {

    public static final String CLAVE_BOOKING_ID = "API_BOOKING_ID";
    public static final String CLAVE_PAYLOAD_ACTIVO = "API_PAYLOAD_ACTIVO";
    public static final String CLAVE_ULTIMA_RESPUESTA = "API_ULTIMA_RESPUESTA";

    private final RestfulBookerClient client = new RestfulBookerClient();

    public static CrearReservaApi conDatosIniciales() {
        return instrumented(CrearReservaApi.class);
    }

    @Override
    @Step("{0} crea una reserva en Restful Booker mediante POST /booking")
    public <T extends Actor> void performAs(T actor) {
        Map<String, Object> payload = DatosReservaBuilder.reservaInicial();
        Response response = client.crearReserva(payload);

        actor.remember(CLAVE_PAYLOAD_ACTIVO, payload);
        actor.remember(CLAVE_ULTIMA_RESPUESTA, response);

        String contentType = response.getHeader("Content-Type");
        boolean esJson = contentType != null && contentType.toLowerCase().contains("application/json");

        if (response.getStatusCode() == 200 && esJson) {
            Integer bookingId = response.jsonPath().getInt("bookingid");
            if (bookingId != null && bookingId > 0) {
                actor.remember(CLAVE_BOOKING_ID, bookingId);
            }
        }
    }
}