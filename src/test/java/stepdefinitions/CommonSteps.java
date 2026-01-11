package stepdefinitions;

import io.cucumber.java.en.Given;
import utils.DriverManager;

public class CommonSteps {

    @Given("application is launched")
    public void application_is_launched() {
        try {
            DriverManager.initDriver();
        } catch (Exception e) {
            throw new RuntimeException("Failed to start Appium driver", e);
        }
    }
}
