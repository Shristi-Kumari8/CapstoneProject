Feature: City Search on BookMyShow

  Scenario: Search with a valid city name
    Given User is on BookMyShow city page
    When User searches for city "Bengaluru"
    Then The search results should display city "Bengaluru"

  Scenario: Search with an invalid city name
    Given User is on BookMyShow city page
    When User searches for invalid city "abcdcity"
    Then User should see error message for invalid city search "No results found"

  Scenario: Select city by clicking city icon
    Given User is on BookMyShow city page
    When User selects city "Mumbai" from city icons
    Then The selected city should be "Mumbai"

  Scenario: View all cities and validate few non-popular cities
    Given User is on BookMyShow city page
    When User clicks on city dropdown and selects "View All Cities"
    Then non popular cities should be available in the list
