@Authenticated
Feature: Events API

  Scenario Outline: Search events

    When user searches events with category "<category>" city "<city>" search "<search>" page <page> limit <limit>
    Then conference events should be returned successfully

    Examples:
      | category   | city      | search | page | limit |
      | Conference | Bangalore | summit | 1    | 10    |
     