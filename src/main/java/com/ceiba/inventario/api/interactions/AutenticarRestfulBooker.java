package com.ceiba.inventario.api.interactions;

import com.ceiba.inventario.api.services.RestfulBookerClient;
import io.restassured.response.Response;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class AutenticarRestfulBooker implements Interaction {

    public static final String CLAVE_TOKEN = "API_TOKEN_RESTFUL_BOOKER";

    private final RestfulBookerClient client = new RestfulBookerClient();

    public static AutenticarRestfulBooker siEsNecesario() {
        return instrumented(AutenticarRestfulBooker.class);
    }

    @Override
    @Step("{0} obtiene el token de autenticación en Restful Booker")
    public <T extends Actor> void performAs(T actor) {
        String tokenActual = actor.recall(CLAVE_TOKEN);
        if (tokenActual != null && !tokenActual.isBlank()) {
            return;
        }

        Response response = client.autenticar();
        if (response.getStatusCode() != 200) {
            throw new IllegalStateException("Falló POST /auth con status: " + response.getStatusCode());
        }

        String token = response.jsonPath().getString("token");
        actor.remember(CLAVE_TOKEN, token);
    }
}