Feature: Login to BookMyShow

  Scenario: Login with valid mobile number and OTP
    Given User is on BookMyShow login page
    When User enters valid mobile number "9999999999"
    Then User should be logged in successfully

  Scenario: Attempt login with an invalid mobile number
    Given User is on BookMyShow login page
    When User enters invalid mobile number "12345"
    Then User should see error message "Invalid mobile number"

  Scenario: Verify login UI elements are functional
    Given User is on BookMyShow login page
    Then Login page elements should be visible
