Feature: Cart Functionality

Scenario: Add Backpack to cart

Given User is logged in
When User clicks on Add to Cart button for Sauce Labs Backpack
Then Cart count should become 1
