package com.saucedemo.automation.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com.saucedemo.automation.stepdefinitions",
        plugin = {"pretty"},
        tags = "@login1"
)
public class CucumberTestSuite {
    // Runner inicial para ejecutar escenarios con tag @smoke
}
