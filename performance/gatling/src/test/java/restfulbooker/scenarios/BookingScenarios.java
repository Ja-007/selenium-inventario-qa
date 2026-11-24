package restfulbooker.scenarios;

import io.gatling.javaapi.core.ScenarioBuilder;
import restfulbooker.feeders.BookingFeeder;
import restfulbooker.requests.BookingRequests;

import java.time.Duration;

import static io.gatling.javaapi.core.CoreDsl.exec;
import static io.gatling.javaapi.core.CoreDsl.scenario;

public final class BookingScenarios {

    private BookingScenarios() {
    }

    public static ScenarioBuilder warmUp() {
        return scenario("Warm-up GET /booking")
                .exec(BookingRequests.warmUpGetBookings());
    }

    public static ScenarioBuilder consultaContinua(Duration duracion, Duration pausa) {
        return scenario("Carga GET /booking (10 VUs / 30s ramp-up / 2m)")
                .feed(BookingFeeder.circular())
                .during(duracion).on(
                        exec(BookingRequests.getBookings())
                                .pause(pausa)
                );
    }
}