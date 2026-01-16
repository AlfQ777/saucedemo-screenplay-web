package com.saucedemo.automation.stepdefinitions;

import com.saucedemo.automation.questions.DashboardTitle;
import com.saucedemo.automation.tasks.Login;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.actions.Open;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class LoginStepDefinitions {

    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    @After
    public void cleanUp() {
        OnStage.drawTheCurtain();
    }

    @Given("que el usuario está en la página de login")
    public void userOnLoginPage() {
        OnStage.theActorCalled("User").attemptsTo(
                Open.url("https://www.saucedemo.com/")
        );
    }

    @When("ingresa credenciales {string} y {string}")
    public void loginWithCredentials(String username, String password) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Login.withCredentials(username, password)
        );
    }

    @Then("valida que se muestra el dashboard con título {string}")
    public void validateDashboard(String title) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(DashboardTitle.value(), equalTo(title))
        );
    }
}
