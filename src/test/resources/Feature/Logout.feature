Feature: Logout Functionality

Scenario: Logout successfully

Given User is logged in
When User clicks on menu button
And User clicks on Logout
Then User should navigate to Login page