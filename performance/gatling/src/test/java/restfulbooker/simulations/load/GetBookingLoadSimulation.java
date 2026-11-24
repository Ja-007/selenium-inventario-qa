package restfulbooker.simulations.load;

import io.gatling.javaapi.core.PopulationBuilder;
import io.gatling.javaapi.core.Simulation;
import restfulbooker.config.BookingHttpConfig;
import restfulbooker.scenarios.BookingScenarios;

import java.time.Duration;

import static io.gatling.javaapi.core.CoreDsl.*;

/**
 * Simulación de carga sobre GET /booking:
 * warm-up previo, 10 VUs, ramp-up de 30s y duración de 2 minutos.
 */
public class GetBookingLoadSimulation extends Simulation {

    private final PopulationBuilder cargaPrincipal = BookingScenarios
            .consultaContinua(Duration.ofMinutes(2), Duration.ofSeconds(1))
            .injectOpen(rampUsers(10).during(Duration.ofSeconds(30)));

    {
        setUp(
                BookingScenarios.warmUp()
                        .injectOpen(atOnceUsers(1))
                        .andThen(cargaPrincipal)
        ).protocols(BookingHttpConfig.protocol());
    }
}