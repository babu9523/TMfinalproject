
Feature: Cart Page Functionality

  Scenario Outline: View cart items and navigate to checkout page

    Given user is on the cart page with item "<item>"
    When The item "<item>" should be displayed in the cart
      Then the user should be navigated to the checkout page
    Examples:
      | item  |
      | Onion |



