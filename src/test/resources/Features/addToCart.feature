@sanity
Feature: Booking application Demo
  @smoke,@reg
  Scenario Outline: Add the item to the cart
    Given User should launch the url
    And user shoukd login with valid credentials "<username>" and "<password>"
    And user should navigate to the items/products page
    When User searches for "<product>"
    And User adds the first item to the cart
    Then The item should be added to the cart successfully

    Examples:
      |username|password|product|
      |ganeshbs.dev@gmail.com|@2Success|MacBook|
