@Authenticated
Feature: User Profile

  Scenario: Verify logged in user profile

    When user requests profile details
    Then profile should be returned successfully