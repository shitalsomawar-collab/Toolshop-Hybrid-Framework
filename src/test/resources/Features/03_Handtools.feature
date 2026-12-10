Feature: Product Categories Management

 
 # Background:
  #  When the user clicks on the Categories button
 
  @Smoke @Regression
  Scenario: Verify categories are displayed
  When  user navigates to Categories
  Then the available product categories should be displayed

  @Regression
  Scenario Outline: Verify user can select a category
  When  user navigates to Categories
   And the user selects "<category>" category
    Then the products belonging to that category should be displayed

    Examples:
      | category     |
      | Hand Tools   |
      | Power Tools  |
      | Other        |
      | Special Tools|
      | Rentals      |

#Feature: Hand Tools Product and Purchase Management


  @Smoke
  Scenario: Verify Hand Tools products
    When user navigates to Categories
    And user selects Hand Tools category
    Then Hand Tools products should be displayed

  @Regression
  Scenario: Add Hand Tools product to cart
    Given user is on the login page
    And User login with valid credentials
    When user navigates to Categories
    And user selects Hand Tools category
    And user selects a Hand Tools product
    And user adds the product to cart
    Then product should be added to cart

 # @Regression
  #Scenario: Checkout Hand Tools product
   # When user navigates to Categories
    #And user selects Hand Tools category
    #And user selects a Hand Tools product
    #And user adds the product to cart
    #And user clicks  on cart
    #Then product should be added to cart

  @Regression
  Scenario: Complete Hand Tools purchase
    Given user is on the login page
    And User login with valid credentials
    When user navigates to Categories
    And user selects Hand Tools category
    And user selects a Hand Tools product
    And user adds the product to cart
    And user proceeds to checkout
    And user selects an available payment method
    And user confirms the order
    Then order confirmation should be displayed