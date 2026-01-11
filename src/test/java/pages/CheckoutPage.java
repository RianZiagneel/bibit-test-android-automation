package pages;

import org.openqa.selenium.By;

import io.appium.java_client.AppiumDriver;

public class CheckoutPage extends BasePage{

    private AppiumDriver driver;

    private By checkoutTitle = By.id("com.saucelabs.mydemoapp.android:id/checkoutTitleTV");

    public CheckoutPage(AppiumDriver driver) {
        this.driver = driver;
    }

    public boolean isCheckoutPageDisplayed() {
        return driver.findElement(checkoutTitle).isDisplayed();
    }

    // ADD THIS METHOD
    public void verifyCheckoutPage() {
        if (!isCheckoutPageDisplayed()) {
            throw new AssertionError("Checkout page is not displayed");
        }
    }
}