package com.ceiba.inventario.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.restassured.RestAssured;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

public class AutomationHooks {

    @Before(order = 0)
    public void configurarEscenario(Scenario scenario) {

        System.out.println(
                "INICIO ESCENARIO ---> " + scenario.getName()
        );


        OnStage.setTheStage(new OnlineCast());

        OnStage.theActorCalled("Usuario");

        RestAssured.useRelaxedHTTPSValidation();


    }

    @After(order = 100)
    public void cerrarEscenario(Scenario scenario) {

        System.out.println(
                "FIN ESCENARIO ---> " + scenario.getName()
        );
    }
}