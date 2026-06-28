@Public
Feature: Registration

  Scenario: Verify user can register successfully
    Given user has valid registration details
    When user sends registration request
    Then registration should be successful