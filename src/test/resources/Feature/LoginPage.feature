Feature: Login Functionality

Scenario Outline: Login with different credentials

Given User is on login page
When User enters username "<username>"
And User enters password "<password>"
And User clicks on login button
Then User should navigate to Products page

Examples:
| username      | password     |
| standard_user | secret_sauce |
| problem_user  | secret_sauce |