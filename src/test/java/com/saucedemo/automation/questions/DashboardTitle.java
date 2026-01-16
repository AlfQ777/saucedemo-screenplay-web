package com.saucedemo.automation.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

// Question que valida el título del dashboard
public class DashboardTitle {
    private static final Target TITLE = Target.the("título del dashboard")
            .located(By.className("title"));

    public static Question<String> value() {
        return actor -> TITLE.resolveFor(actor).getText();
    }
}

