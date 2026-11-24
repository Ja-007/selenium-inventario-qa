package com.ceiba.inventario.questions.products;

import com.ceiba.inventario.ui.product.ProductPage;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.math.BigDecimal;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/** Verifica que los productos en catálogo cumplan el orden alfabético o de precio indicado. */
public class ProductosOrdenados implements Question<Boolean> {

    private enum TipoOrden {
        NOMBRE_ASC("alfabético A a Z"),
        NOMBRE_DESC("alfabético Z a A"),
        PRECIO_ASC("precio de menor a mayor"),
        PRECIO_DESC("precio de mayor a menor");

        private final String descripcion;

        TipoOrden(String descripcion) {
            this.descripcion = descripcion;
        }

        @Override
        public String toString() {
            return descripcion;
        }
    }

    private final TipoOrden tipoOrden;

    private ProductosOrdenados(TipoOrden tipoOrden) {
        this.tipoOrden = tipoOrden;
    }

    public static ProductosOrdenados deMenorAMayorAlfabeticamente() {
        return new ProductosOrdenados(TipoOrden.NOMBRE_ASC);
    }

    public static ProductosOrdenados deMayorAMenorAlfabeticamente() {
        return new ProductosOrdenados(TipoOrden.NOMBRE_DESC);
    }

    public static ProductosOrdenados deMenorAMayorPrecio() {
        return new ProductosOrdenados(TipoOrden.PRECIO_ASC);
    }

    public static ProductosOrdenados deMayorAMenorPrecio() {
        return new ProductosOrdenados(TipoOrden.PRECIO_DESC);
    }

    @Override
    @Step("{0} verifica que los productos estén ordenados por #tipoOrden")
    public Boolean answeredBy(Actor actor) {
        actor.attemptsTo(
                WaitUntil.the(ProductPage.ITEMS_PRODUCTO, WebElementStateMatchers.isVisible())
                        .forNoMoreThan(10).seconds()
        );

        Collator collator = Collator.getInstance(Locale.ROOT);
        collator.setStrength(Collator.SECONDARY);

        return switch (tipoOrden) {
            case NOMBRE_ASC -> {
                List<String> actuales = obtenerNombres(actor);
                List<String> esperados = new ArrayList<>(actuales);
                esperados.sort(collator);
                yield actuales.equals(esperados);
            }
            case NOMBRE_DESC -> {
                List<String> actuales = obtenerNombres(actor);
                List<String> esperados = new ArrayList<>(actuales);
                esperados.sort(collator.reversed());
                yield actuales.equals(esperados);
            }
            case PRECIO_ASC -> {
                List<BigDecimal> actuales = obtenerPrecios(actor);
                List<BigDecimal> esperados = new ArrayList<>(actuales);
                esperados.sort(Comparator.naturalOrder());
                yield actuales.equals(esperados);
            }
            case PRECIO_DESC -> {
                List<BigDecimal> actuales = obtenerPrecios(actor);
                List<BigDecimal> esperados = new ArrayList<>(actuales);
                esperados.sort(Comparator.reverseOrder());
                yield actuales.equals(esperados);
            }
        };
    }

    private List<String> obtenerNombres(Actor actor) {
        return ProductPage.NOMBRES_PRODUCTO.resolveAllFor(actor).stream()
                .map(WebElementFacade::getText)
                .map(texto -> texto == null ? "" : texto.trim().replaceAll("\\s+", " "))
                .toList();
    }

    private List<BigDecimal> obtenerPrecios(Actor actor) {
        return ProductPage.PRECIOS_PRODUCTO.resolveAllFor(actor).stream()
                .map(WebElementFacade::getText)
                .map(this::parsearPrecio)
                .toList();
    }

    private BigDecimal parsearPrecio(String textoPrecio) {
        if (textoPrecio == null || textoPrecio.isBlank()) {
            return BigDecimal.ZERO;
        }
        String limpio = textoPrecio.replaceAll("[^0-9.,-]", "").trim();
        if (limpio.isEmpty()) {
            return BigDecimal.ZERO;
        }
        if (limpio.contains(",") && limpio.contains(".")) {
            limpio = limpio.replace(",", "");
        } else if (limpio.contains(",") && !limpio.contains(".")) {
            limpio = limpio.replace(",", ".");
        }
        return new BigDecimal(limpio);
    }
}