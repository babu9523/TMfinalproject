Feature: Accessing Product page

  Scenario Outline: User click on the product page and add an item to the cart

    Given  user on the product page

    When user add an item with item name "<item>" to the cart

     Then item "<item>" should be added to the cart

    Examples:
      | item                 |
      | Onion                |
#      | Tomato               |
#      | Apple                |
#      | Nokia 150 TA-1235 DS |
#      | Iphone 13 Mini       |
#      | Puma shoe            |
#      | Nike T shirt         |
#      | Nike shoes           |
#      | Fashions             |


