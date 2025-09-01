Feature: Movie Search Module

  Scenario: Search for a currently running movie
    Given User is on BookMyShow home page
    When user searches for one of the currently running movies
	Then results for the same movie are shown

  Scenario: Validate Movie Search UI elements
    Given User is on BookMyShow home page
    Then Movie Search page UI elements should be visible

  Scenario: Explore upcoming movies
    Given User is on BookMyShow home page
    When User clicks on Movies tab
    And User clicks on Explore Upcoming Movies link
    Then "In Cinemas Near You" link should be visible