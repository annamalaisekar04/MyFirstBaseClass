Feature: To validate the Login Functionality in TheFuturewall App

  Scenario: Validate the login by using valid credentials
    Given User have to lanuch browser
    When User have to enter the url from TheFutureWall login
    And User have been enter the valid username and password
      | bala@tfw.com | Kaay*123 | maniprod@gmail.com | Kaay*123 |
    And User have been to click the login button
    Then User will close the browser

  Scenario: Validate the login by using valid credentials
    Given User have to lanuch browser
    When User have to given the url from TheFutureWall login
    And User have been enter the invalid username and password
      | bala@tfw.com | Kaay*123 | maniprod@gmail.com | Kaay*123 |
      | hari@tfw.com | Kaay*123 | aashik@tfw.com     | Kaay*123 |
    And User have been to click the login buttons
    Then User will close the browser window
