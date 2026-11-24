package com.ceiba.inventario.steps.api;

import com.ceiba.inventario.api.interactions.EliminarReservaApi;
import com.ceiba.inventario.api.questions.CamposObligatoriosApi;
import com.ceiba.inventario.api.questions.CodigoEstadoApi;
import com.ceiba.inventario.api.questions.DatosReservaApi;
import com.ceiba.inventario.api.questions.EstructuraReservaApi;
import com.ceiba.inventario.api.questions.HeadersApi;
import com.ceiba.inventario.api.questions.TiempoRespuestaApi;
import com.ceiba.inventario.api.services.RestfulBookerClient;
import com.ceiba.inventario.api.tasks.ActualizarReservaApi;
import com.ceiba.inventario.api.tasks.ConsultarReservaApi;
import com.ceiba.inventario.api.tasks.CrearReservaApi;
import io.cucumber.java.After;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import io.restassured.response.Response;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.is;

public class CicloReservaApiSteps {

    @Cuando("crea una reserva en Restful Booker")
    public void creaUnaReservaEnRestfulBooker() {
        actorActual().attemptsTo(CrearReservaApi.conDatosIniciales());
    }

    @Cuando("consulta la reserva creada por su bookingid")
    public void consultaLaReservaCreadaPorSuBookingid() {
        actorActual().attemptsTo(ConsultarReservaApi.porIdGuardado());
    }

    @Cuando("actualiza la reserva creada")
    public void actualizaLaReservaCreada() {
        actorActual().attemptsTo(ActualizarReservaApi.conNuevosDatos());
    }

    @Cuando("elimina la reserva creada")
    public void eliminaLaReservaCreada() {
        actorActual().attemptsTo(EliminarReservaApi.creada());
    }

    @Cuando("consulta una reserva inexistente con id {int}")
    public void consultaUnaReservaInexistenteConId(int id) {
        actorActual().attemptsTo(ConsultarReservaApi.conId(id));
    }

    @Entonces("el código de estado de la API debe ser {int}")
    public void elCodigoDeEstadoDeLaApiDebeSer(int codigoEsperado) {
        actorActual().should(seeThat(CodigoEstadoApi.deUltimaRespuesta(), is(codigoEsperado)));
    }

    @Entonces("la estructura de creación de reserva debe ser válida")
    public void laEstructuraDeCreacionDeReservaDebeSerValida() {
        actorActual().should(seeThat(EstructuraReservaApi.deCreacion(), is(true)));
    }

    @Entonces("los campos obligatorios de la reserva deben estar presentes")
    public void losCamposObligatoriosDeLaReservaDebenEstarPresentes() {
        actorActual().should(seeThat(CamposObligatoriosApi.presentes(), is(true)));
    }

    @Entonces("los datos recibidos deben coincidir con los enviados")
    public void losDatosRecibidosDebenCoincidirConLosEnviados() {
        actorActual().should(seeThat(DatosReservaApi.coincidenConEnviados(), is(true)));
    }

    @Entonces("los datos recibidos deben coincidir con los datos actualizados")
    public void losDatosRecibidosDebenCoincidirConLosDatosActualizados() {
        actorActual().should(seeThat(DatosReservaApi.coincidenConEnviados(), is(true)));
    }

    @Entonces("los headers de la API deben contener {string}")
    public void losHeadersDeLaApiDebenContener(String esperado) {
        actorActual().should(seeThat(HeadersApi.contentTypeContiene(esperado), is(true)));
    }

    @Entonces("el tiempo de respuesta de la API debe estar dentro del umbral configurado")
    public void elTiempoDeRespuestaDeLaApiDebeEstarDentroDelUmbralConfigurado() {
        actorActual().should(
                seeThat(TiempoRespuestaApi.dentroDelUmbralConfigurado(), is(true))
        );
    }

    @After("@restful_booker")
    public void teardownReserva() {
        Actor actor = actorActual();
        Integer bookingId = actor.recall(CrearReservaApi.CLAVE_BOOKING_ID);
        if (bookingId != null && bookingId > 0) {
            try {
                RestfulBookerClient client = new RestfulBookerClient();
                Response consulta = client.obtenerReserva(bookingId);
                if (consulta.getStatusCode() == 200) {
                    actor.attemptsTo(EliminarReservaApi.creada());
                }
            } catch (Exception ignored) {
                // Evita que un error de limpieza opaque el resultado del escenario
            } finally {
                actor.forget(CrearReservaApi.CLAVE_BOOKING_ID);
            }
        }
    }

    private Actor actorActual() {
        return OnStage.theActorInTheSpotlight();
    }
}