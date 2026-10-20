
Feature: Login functionality

  Scenario: Login with valid credentials
    Given the user opens the SauceDemo login page
    When the user logs in with valid credentials
    Then the products page should be displayed
