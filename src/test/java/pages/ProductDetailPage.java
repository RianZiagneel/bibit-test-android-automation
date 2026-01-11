package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

import io.appium.java_client.AppiumDriver;

public class ProductDetailPage extends BasePage {

    private AppiumDriver driver;

    private By productTitle =
            By.id("com.saucelabs.mydemoapp.android:id/productTV");

    private By addToCartButton =
            By.id("com.saucelabs.mydemoapp.android:id/cartBt");

    private By cartIcon =
            By.id("com.saucelabs.mydemoapp.android:id/cartIV");

    public ProductDetailPage(AppiumDriver driver) {
        this.driver = driver;
    }

    public boolean isProductTitleDisplayed(String expectedName) {

        // Wait until the Product Detail screen is fully loaded
        wait.until(ExpectedConditions.visibilityOfElementLocated(productTitle));

        // Always find element fresh (prevents stale element)
        String actualText = driver.findElement(productTitle).getText();

        return actualText.equalsIgnoreCase(expectedName);
    }

    public void addToCart() {
        driver.findElement(addToCartButton).click();
    }

    public void openCart() {
        driver.findElement(cartIcon).click();
    }

    public void goBackToCatalog() {
        driver.navigate().back();
    }
}