Feature: Login functionality

  Scenario Outline: Login test
    Given user is on login page
    When user enters email "<email>" and password "<password>"
    And user clicks login button
    Then user should see "<result>"

  Examples:
    | email               | password   | result   |
    | vicky10@gmail.com      | Vicky@123     | success  |
    | wrong@gmail.com     | wrong123   | failure  |