@catalog
Feature: Catalog

  Scenario Outline: Open product detail
    Given application is launched
    When user selects product "<product>"
    Then product detail page for "<product>" is displayed

    Examples:
      | product                   |
      | Sauce Lab Bolt T-Shirt     |
      | Sauce Lab Back Packs       |

