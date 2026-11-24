package restfulbooker.feeders;


import io.gatling.javaapi.core.FeederBuilder;

import static io.gatling.javaapi.core.CoreDsl.csv;

/**
 * Proveedor de feeders CSV para datos de consulta de reservas.
 */
public final class BookingFeeder {

    private static final String CSV_PATH = "data/csv/bookings/booking-filters.csv";

    private BookingFeeder() {
    }

    public static FeederBuilder.FileBased<String> queue() {
        return csv(CSV_PATH).queue();
    }

    public static FeederBuilder.FileBased<String> random() {
        return csv(CSV_PATH).random();
    }

    public static FeederBuilder.FileBased<String> circular() {
        return csv(CSV_PATH).circular();
    }
}