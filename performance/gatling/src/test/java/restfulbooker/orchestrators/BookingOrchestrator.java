package restfulbooker.orchestrators;

import io.gatling.javaapi.core.ChainBuilder;
import restfulbooker.requests.BookingRequests;

import static io.gatling.javaapi.core.CoreDsl.exec;
//EJEMPLO PARA NO TENER LA CARPETA VACIA
/**
 * Orquesta cadenas de negocio reutilizables sobre /booking.
 */
public final class BookingOrchestrator {

    private BookingOrchestrator() {
    }

    public static ChainBuilder ejecutarWarmUp() {
        return exec(BookingRequests.warmUpGetBookings());
    }

    public static ChainBuilder consultarReservas() {
        return exec(BookingRequests.getBookings());
    }
}