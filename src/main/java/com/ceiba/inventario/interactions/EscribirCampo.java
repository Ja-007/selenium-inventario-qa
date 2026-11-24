package com.ceiba.inventario.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class EscribirCampo implements Interaction {
    private final Target elemento;
    private final String valor ;

    public EscribirCampo(Target elemento, String valor) {
        this.elemento = elemento;
        this.valor = valor;
    }

public static EscribirCampo conEspera(Target elemento, String valor){
        return  instrumented(EscribirCampo.class,elemento,valor);
}
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(elemento, WebElementStateMatchers.isVisible()).forNoMoreThan(10).seconds(),
                Scroll.to(elemento),
                Enter.theValue(valor).into(elemento)
        );
    }

}
