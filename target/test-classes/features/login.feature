Feature: login functionality

  Scenario: check login with valid credential
    Given user is on login page
    When user enters valid username and password
    And clicks on login button
    Then user is navigated to the home page

  Scenario: check login with invalid credentials
    Given user is on login page
    When user enters invalid username and password
    And click on login button
    Then error message is displayed - invalid credentials
