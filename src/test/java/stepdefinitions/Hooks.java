package stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import utils.DriverManager;

public class Hooks {

    @Before
    public void setUp() throws Exception {
        DriverManager.initDriver();
    }

    @After
public void afterScenario() {
    try {
        DriverManager.driver.navigate().back();
    } catch (Exception e) {
        // ignore if already at root
    }
}
}
