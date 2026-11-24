package restfulbooker.models;


/**
 * Modelo de datos para criterios de consulta sobre /booking.
 */
//EJEMPLO PARA NO TENER LA CARPETA VACIA

public class BookingCriteria {

    private final String checkin;
    private final String checkout;

    public BookingCriteria(String checkin, String checkout) {
        this.checkin = checkin;
        this.checkout = checkout;
    }

    public String getCheckin() {
        return checkin;
    }

    public String getCheckout() {        return checkout;
    }
}