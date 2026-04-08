Feature: Flight Search Negative Validation

  Scenario: Validate flight search results for a guest user

    Given user opens the Cleartrip website
    And user dismisses login popup if present
    And user selects "One Way" option
    When user selects a city from From suggestions
    And user selects the different city from To suggestions
    And user selects a future departure date
    And user clicks on Search Flights


  Scenario: Verify error when From and To cities are same

    Given user opens the Cleartrip website
    And user dismisses login popup if present
    And user selects "One Way" option
    When user selects a city from From suggestions
    And user selects the same city from To suggestions
    And user selects a future departure date
    And user clicks on Search Flights
    Then error message should be displayed


  Scenario: error handling while user does not select the To city

    Given user navigate to the website
    And user dismisses login pop-up
    And user selects "One Way" option
    When user selects a city from From suggestions
    And user selects a future departure date
    And user clicks on Search Flights
    Then error message should be displayed


  Scenario: error handling while user does not select the From city

    Given user opens the Cleartrip website
    And user dismisses login popup if present
    And user selects "One Way" option
    When user selects a city from To suggestions
    And user selects a future departure date
    And user clicks on Search Flights
    Then error message should be displayed