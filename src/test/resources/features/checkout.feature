@checkout
Feature: Purchase product

  Scenario: User purchases a product successfully
    Given application is launched
    When user selects product "Sauce Lab Bolt T-Shirt"
    And user adds product to cart
    And user opens cart
    Then cart should contain product "Sauce Lab Bolt T-Shirt"
    When user proceeds to checkout
    Then checkout page should be displayed
