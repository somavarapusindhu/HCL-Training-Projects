Feature: Login functionality

  Scenario: Successful login with valid credentials
    Given user is on the SauceDemo login page
    When user enters valid username
    And user enters valid password
    And user clicks the login button
    Then user should navigate to the products page
