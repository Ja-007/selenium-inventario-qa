package com.ceiba.inventario.tasks.products;

import com.ceiba.inventario.ui.product.ProductPage;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.Locale;
import java.util.Optional;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/** Selecciona el criterio de ordenamiento del catálogo por valor o índice de respaldo. */
public class OrdenarProductos implements Task {

    private final CriterioOrdenamiento criterio;

    public OrdenarProductos(CriterioOrdenamiento criterio) {
        this.criterio = criterio;
    }

    public static OrdenarProductos deMenorAMayorAlfabeticamente() {
        return instrumented(OrdenarProductos.class, CriterioOrdenamiento.ALFABETICO_ASC);
    }

    public static OrdenarProductos deMayorAMenorAlfabeticamente() {
        return instrumented(OrdenarProductos.class, CriterioOrdenamiento.ALFABETICO_DESC);
    }

    public static OrdenarProductos deMenorAMayorPrecio() {
        return instrumented(OrdenarProductos.class, CriterioOrdenamiento.PRECIO_ASC);
    }

    public static OrdenarProductos deMayorAMenorPrecio() {
        return instrumented(OrdenarProductos.class, CriterioOrdenamiento.PRECIO_DESC);
    }

    @Override
    @Step("{0} ordena los productos por #criterio.descripcion")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(ProductPage.CMB_ORDENAMIENTO, WebElementStateMatchers.isVisible())
                        .forNoMoreThan(10).seconds(),
                Click.on(ProductPage.CMB_ORDENAMIENTO)
        );

        WebElementFacade selector = ProductPage.CMB_ORDENAMIENTO.resolveFor(actor);
        List<WebElement> opciones = selector.findElements(By.tagName("option"));

        if (opciones.isEmpty()) {
            throw new IllegalStateException("El selector de ordenamiento no tiene opciones disponibles.");
        }

        Optional<String> valorOpcion = resolverValorOpcion(opciones, criterio);

        if (valorOpcion.isPresent()) {
            actor.attemptsTo(
                    SelectFromOptions.byValue(valorOpcion.get()).from(ProductPage.CMB_ORDENAMIENTO)
            );
        } else {
            int indiceSeguro = Math.min(criterio.getIndiceEsperadoEnSelect(), opciones.size() - 1);
            actor.attemptsTo(
                    SelectFromOptions.byIndex(indiceSeguro).from(ProductPage.CMB_ORDENAMIENTO)
            );
        }
    }

    private Optional<String> resolverValorOpcion(List<WebElement> opciones, CriterioOrdenamiento objetivo) {
        for (WebElement opcion : opciones) {
            String valor = normalizar(opcion.getAttribute("value"));
            String texto = normalizar(opcion.getText());
            String pista = (valor + " " + texto).trim();

            boolean coincide = switch (objetivo) {
                case ALFABETICO_ASC ->
                        contieneAlguno(pista, "a to z", "a-z", "a a z", "name (a", "nombre (a");
                case ALFABETICO_DESC ->
                        contieneAlguno(pista, "z to a", "z-a", "z a a", "name (z", "nombre (z");
                case PRECIO_ASC ->
                        contieneAlguno(pista, "low to high", "low-high", "menor a mayor", "price (low", "precio (bajo");
                case PRECIO_DESC ->
                        contieneAlguno(pista, "high to low", "high-low", "mayor a menor", "price (high", "precio (alto");
            };

            String valorOriginal = opcion.getAttribute("value");
            if (coincide && valorOriginal != null && !valorOriginal.isBlank()) {
                return Optional.of(valorOriginal.trim());
            }
        }
        return Optional.empty();
    }

    private boolean contieneAlguno(String texto, String... patrones) {
        for (String patron : patrones) {
            if (texto.contains(patron)) {
                return true;
            }
        }
        return false;
    }

    private String normalizar(String valor) {
        return valor == null ? "" : valor.toLowerCase(Locale.ROOT).replaceAll("\\s+", " ").trim();
    }
}