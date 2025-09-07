@Login
Feature: Login functionality

  Scenario: Valid login
    Given I am on the SauceDemo login page
    When I login with username "standard_user" and password "secret_sauce"
    Then I should be redirected to the inventory page

  Scenario: Invalid login
    Given I am on the SauceDemo login page
    When I login with username "wrong_user" and password "wrong_pass"
    Then I should see an error message "Username and password do not match"
