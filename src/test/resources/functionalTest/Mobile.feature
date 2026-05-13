Feature: End to End Functional Test
  Product search and purchase from amazon.com
  User wants to search for Product and purchase from amazon.com
  Validation criteria : User should be logged in to check out the product

  @test12
  Scenario Outline: Mobile testing
    Given user is on Mobile Home Page
    When he search for "<product>"
#    And choose to buy the first item
#    And Add product to shopping cart
#    And User clicks on shopping cart
#    And Clicks on proceed to check out
#    Then User should be asked to login before checkout
    Examples:
      | product   |
      | Head first java |
