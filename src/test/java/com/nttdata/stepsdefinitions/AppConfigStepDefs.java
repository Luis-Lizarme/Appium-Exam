package com.nttdata.stepsdefinitions;

import com.nttdata.steps.AppConfigSteps;
import io.cucumber.java.en.Given;

public class AppConfigStepDefs {

    private final AppConfigSteps appConfigSteps =
            new AppConfigSteps();

    @Given("estoy en la aplicación de SauceLabs")
    public void estoy_en_la_aplicacion_de_sauce_labs() {

        System.out.println(
                "[AppConfigStepDefs] Iniciando aplicación de SauceLabs..."
        );

        appConfigSteps.iniciarAplicacion("mda.properties");
    }
}