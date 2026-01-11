package stepdefinitions;

import static org.junit.Assert.assertTrue;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.CartPage;
import pages.ProductDetailPage; // ADD THIS IMPORT
import utils.DriverManager;

public class CartSteps {

    CartPage cartPage = new CartPage(DriverManager.driver);
    ProductDetailPage productDetailPage = new ProductDetailPage(DriverManager.driver); // ADD THIS

    @When("user opens cart")
    public void user_opens_cart() {
        productDetailPage.openCart(); // Changed from cartPage.openCart()
    }

    @Then("cart should contain product {string}")
    public void cart_should_contain_product(String productName) {
        assertTrue(cartPage.isProductInCart(productName));
    }
}