Feature: To validate login functionality in TheFeatureWall application

  Scenario: Validate the login by using valid credentials
    Given User have to open browser
    When User have to enter the url for TheFutureWall login
    And User have to enter the valid username and password
    And User have to click the login button
    Then User close the browser

  Scenario Outline: Validate the login by using multiple credentials
    Given User have to open browser
    When User have to enter the url for TheFutureWall login
    And User have to enter the valid "<UsersData>" and "<UsersPassword>"
    And User have to click the login button
    Then User close the browser

    Examples:
      | UsersData               | UsersPassword |
      | manikandan@test.com     | Kaay*123      |
      | mani@test.com           | Kaay*123      |
      | manikandan@kaaylabs.com | Kaay*123      |
