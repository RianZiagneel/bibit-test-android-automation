package pages;

import org.openqa.selenium.By;

import io.appium.java_client.AppiumDriver;

public class CartPage extends BasePage {

    private AppiumDriver driver;

    private By cartItemName = By.id("com.saucelabs.mydemoapp.android:id/titleTV");
    private By checkoutButton = By.id("com.saucelabs.mydemoapp.android:id/cartBt");
    private By cartIcon = By.id("com.saucelabs.mydemoapp.android:id/cartIV"); // ADD THIS

    public CartPage(AppiumDriver driver) {
        this.driver = driver;
    }

    public boolean isProductInCart(String expectedProduct) {
        return driver.findElement(cartItemName)
                     .getText()
                     .equalsIgnoreCase(expectedProduct);
    }

    // ADD THIS METHOD
    public void openCart() {
        driver.findElement(cartIcon).click();
    }

    // ADD THIS METHOD
    public void proceedToCheckout() {
        driver.findElement(checkoutButton).click();
    }
}