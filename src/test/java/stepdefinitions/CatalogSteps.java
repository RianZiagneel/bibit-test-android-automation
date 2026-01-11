package stepdefinitions;

import io.cucumber.java.en.When;
import pages.CatalogPage;

public class CatalogSteps {

    CatalogPage catalogPage = new CatalogPage();

    @When("user selects product {string}")
    public void user_selects_product(String productName) {
        catalogPage.selectProduct(productName);
    }
}