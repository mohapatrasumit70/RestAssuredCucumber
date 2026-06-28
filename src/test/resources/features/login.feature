@Login
Feature: Authentication API

  Scenario Outline: Verify user login
    Given user enters email "<email>" and password "<password>"
    When user sends login request
    Then login should be successful

    Examples:
      | email               | password  |
      | sumitkumarmohapatra21@gmail.com | sumit123 |