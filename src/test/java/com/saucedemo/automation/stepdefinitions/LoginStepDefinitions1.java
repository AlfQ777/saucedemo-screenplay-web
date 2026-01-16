package com.saucedemo.automation.stepdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.After;

public class LoginStepDefinitions1 {

    @Before
    public void setUp() {
        // Inicializa el escenario
        System.out.println("Iniciando escenario...");
    }

    @After
    public void tearDown() {
        // Limpieza básica
        System.out.println("Finalizando escenario...");
    }
}
