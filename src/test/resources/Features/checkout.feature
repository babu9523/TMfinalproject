Feature: Checkout product functionality

  Scenario Outline: User enters shipping details and places an order

    Given user is on  checkout page with item "<item>"

    When user enters checkout details "<fullname>" "<email>" "<phone>" "<state>" "<city>" "<address>" "<zipcode>" "<shipping>" "<payment>" "<notes>"

    Then order should be placed successfully

    Examples:
      | item  | fullname |  | email                  | phone      | state  | city  | address       | zipcode | shipping     | payment                | notes             |
      | Onion | Babu     |  | babu17a123@yopmail.com | 9876543210 | Kerala | Kochi | Kakkanad Road | 682030  | Local Pickup | Cash on delivery (COD) | Deliver carefully |
