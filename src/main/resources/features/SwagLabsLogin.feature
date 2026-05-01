Feature: Swag Labs Login

  @regression
  Scenario: Successful login with valid credentials
    Given I navigate to the SwagLabs page "https://www.saucedemo.com/"
    When I fill in "standard_user" in the "Username" field
    And I fill in "secret_sauce" in the "Password" field
    And I click on "login" button
    Then I navigate to the SwagLabs page "https://www.saucedemo.com/inventory.html"

  @regression
  Scenario: Incorrect username and incorrect password
    Given I navigate to the SwagLabs page "https://www.saucedemo.com/"
    When I fill in "test" in the "Username" field
    And I fill in "test" in the "Password" field
    And I click on "login" button
    Then I verify the message "Epic sadface: Username and password do not match any user in this service" is displayed

  @regression
  Scenario: Login with locked user
    Given I navigate to the SwagLabs page "https://www.saucedemo.com/"
    When I fill in "locked_out_user" in the "Username" field
    And I fill in "secret_sauce" in the "Password" field
    And I click on "login" button
    Then I verify the message "Epic sadface: Sorry, this user has been locked out." is displayed

