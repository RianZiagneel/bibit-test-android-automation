package stepdefinitions;

import static org.junit.Assert.assertTrue;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.ProductDetailPage; // ADD THIS IMPORT
import utils.DriverManager;

public class ProductDetailSteps {

    ProductDetailPage productDetailPage = new ProductDetailPage(DriverManager.driver); // CHANGED

    @Then("product detail page for {string} is displayed")
    public void product_detail_page_for_product_is_displayed(String productName) {
        assertTrue(productDetailPage.isProductTitleDisplayed(productName));
    }

    @When("user adds product to cart")
    public void user_adds_product_to_cart() {
        productDetailPage.addToCart();
    }
}