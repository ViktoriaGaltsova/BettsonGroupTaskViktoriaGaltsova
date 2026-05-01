Feature: Swag Labs Checkout

  @regression
  Scenario: Successful checkout
    Given I am logged into SwagLabs as a "standard_user"
    When I click on "add to cart" button for product number 1
    And I click on "add to cart" button for product number 2
    And  I click on "add to cart" button for product number 3
    And I click on "shopping cart" button
    And I verify that 3 products are added to the shopping cart
    And I click on "checkout" button
    And I fill in "test" in the "First name" field
    And I fill in "test test" in the "Last name" field
    And I fill in "12345" in the "Zip/Postal Code" field
    And I click on "continue" button
    And I click on "finish" button
    Then I verify the message "Thank you for your order!" is displayed

  @regression
  Scenario: Checkout fails when required fields are empty
    Given I am logged into SwagLabs as a "standard_user"
    When I click on "add to cart" button for product number 1
    And I click on "add to cart" button for product number 2
    And  I click on "add to cart" button for product number 3
    And I click on "shopping cart" button
    And I verify that 3 products are added to the shopping cart
    And I click on "checkout" button
    And I click on "continue" button
    Then I verify the message "Error: First Name is required" is displayed

  @regression
  Scenario: Remove product from cart before checkout
    Given I am logged into SwagLabs as a "standard_user"
    When I click on "add to cart" button for product number 1
    And I click on "add to cart" button for product number 2
    And  I click on "add to cart" button for product number 3
    And I click on "shopping cart" button
    And I click on "remove" button
    And I verify that 2 products are added to the shopping cart