# Android Automation – Bibit Technical Test

This project is an Android UI automation framework built using **Appium**, **Cucumber (BDD)**, **JUnit**, and **Maven**.  
It automates the **Sauce Labs Demo App** and covers product browsing and checkout flows.

---

## 🛠 Tech Stack

- Java 17  
- Appium  
- Selenium 4  
- Cucumber (BDD)  
- JUnit 4  
- Maven  

---

## 📱 Application Under Test

**Sauce Labs Demo App (Android)**  
Package: com.saucelabs.mydemoapp.android


---

## 📂 Project Structure

```
android-automation/
├── pom.xml
├── README.md
└── src
    └── test
        ├── java
        │   ├── pages
        │   │   ├── BasePage.java
        │   │   ├── CatalogPage.java
        │   │   ├── ProductDetailPage.java
        │   │   ├── CartPage.java
        │   │   └── CheckoutPage.java
        │   │
        │   ├── stepdefinitions
        │   │   ├── CommonSteps.java
        │   │   ├── CatalogSteps.java
        │   │   ├── ProductDetailSteps.java
        │   │   ├── CartSteps.java
        │   │   ├── CheckoutSteps.java
        │   │   └── Hooks.java
        │   │
        │   ├── runners
        │   │   └── TestRunner.java
        │   │
        │   └── utils
        │       └── DriverManager.java
        │
        └── resources
            └── features
                ├── catalog.feature
                └── checkout.feature

```
---

## 🧪 Test Scenarios

### Catalog
- Open product list
- Open product detail

### Checkout
- Select product
- Add to cart
- Open cart
- Proceed to checkout

---

## 🏃 How to Run Tests

### 1. Start Appium Server
Make sure Appium is running:


appium

Or start it via Appium Desktop.

2. Connect Android Device or Emulator

Make sure your device is detected:

adb devices

3. Run the Tests

From the project root:

mvn clean test



Sample Test Execution Output
@catalog
Scenario Outline: Open product detail
  Given application is launched
  When user selects product "Sauce Lab Bolt T-Shirt"
  Then product detail page for "Sauce Lab Bolt T-Shirt" is displayed

@catalog
Scenario Outline: Open product detail
  Given application is launched
  When user selects product "Sauce Lab Back Packs"
  Then product detail page for "Sauce Lab Back Packs" is displayed


### Author
Ghazian Milzam Syazili