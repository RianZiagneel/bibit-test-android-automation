package pages;

import org.openqa.selenium.By;

import io.appium.java_client.AppiumBy;

public class CatalogPage extends BasePage {

    public void selectProduct(String productName) {
        scrollToProduct(productName);
        click(AppiumBy.accessibilityId(productName));
    }

    public boolean isCatalogDisplayed() {
        return isDisplayed(
            By.id("com.saucelabs.mydemoapp.android:id/productTV")
        );
    }
}
