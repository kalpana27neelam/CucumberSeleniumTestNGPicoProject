#language:en
@login
Feature: nopCommerce Admin Login

  Background:
    Given the user is on the nopCommerce admin login page

  @smoke
  Scenario Outline: Login with multiple credential sets
    When the user enters email "<email>" and password "<password>"
    And the user clicks the login button
    Then the result should be "<result>"

    Examples:
      | email                | password  | result  |
      | admin@yourstore.com  | admin     | success |
      | wrong@email.com      | wrongpass | failure |
      | admin@yourstore.com  | wrong     | failure |