package com.ceiba.inventario.api.utils;

import java.util.LinkedHashMap;
import java.util.Map;

/** Construye cuerpos de prueba para crear y actualizar reservas en Restful Booker. */
public final class DatosReservaBuilder {

    private DatosReservaBuilder() {
    }

    public static Map<String, Object> reservaInicial() {
        Map<String, String> fechas = new LinkedHashMap<>();
        fechas.put("checkin", "2026-12-01");
        fechas.put("checkout", "2026-12-06");

        Map<String, Object> payload = new LinkedHashMap<>();
        payload.put("firstname", "Javinson");
        payload.put("lastname", "Ceiba");
        payload.put("totalprice", 180);
        payload.put("depositpaid", true);
        payload.put("bookingdates", fechas);
        payload.put("additionalneeds", "Breakfast");
        return payload;
    }

    public static Map<String, Object> reservaActualizada() {
        Map<String, String> fechas = new LinkedHashMap<>();
        fechas.put("checkin", "2026-12-02");
        fechas.put("checkout", "2026-12-08");

        Map<String, Object> payload = new LinkedHashMap<>();
        payload.put("firstname", "Javinson");
        payload.put("lastname", "Actualizado");
        payload.put("totalprice", 250);
        payload.put("depositpaid", false);
        payload.put("bookingdates", fechas);
        payload.put("additionalneeds", "Late Checkout");
        return payload;
    }
}