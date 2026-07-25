#language:en
@datatableCheck
Feature: Data Table Example

  @twofielddatatable
  Scenario: Admin fills login page using the data table
    Given the user is on the nopCommerce admin login page
    When the user enters the following login details:
        | field    |        value        |
        | email    | admin@yourstore.com |
        | password |         admin       |
    And the user clicks the login button
    Then the result should be "success"