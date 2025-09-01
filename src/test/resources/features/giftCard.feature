Feature: Gift Card Module

  Scenario: Validate Check Gift Card Balance icon
    Given User is on BookMyShow website
    When User navigates to Gift Card section
    Then Check Gift Card Balance icon should be visible

  Scenario: Validate error message for invalid voucher
    Given User is on BookMyShow website
    When User navigates to Gift Card section
    And User clicks on Check Gift Card Balance icon
    And User enters invalid voucher code "12345"
    Then Error message "Please verify input" should be displayed for invalid voucher
    