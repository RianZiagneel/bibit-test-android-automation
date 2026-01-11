package stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.CartPage;
import pages.CheckoutPage;
import utils.DriverManager; // ADD THIS IMPORT

public class CheckoutSteps {

    CheckoutPage checkoutPage = new CheckoutPage(DriverManager.driver);
    CartPage cartPage = new CartPage(DriverManager.driver); // ADD THIS

    @When("user proceeds to checkout")
    public void user_proceeds_to_checkout() {
        cartPage.proceedToCheckout(); // Changed from checkoutPage
    }

    @Then("checkout page should be displayed")
    public void checkout_page_should_be_displayed() {
        checkoutPage.verifyCheckoutPage();
    }
}