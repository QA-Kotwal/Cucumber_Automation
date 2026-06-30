Feature: Amazon Search

  Scenario Outline: Verify Search Functionality
    Given user is on login page
    When user enters username as "kirankotwal360@gmail.com"
    And user click on continue button
    And user enters password as "Kiran8155@surat"
    And user clicks on signin button
    And user enters "<product>" on search box
    And user click submit button
    Then user should navigated to product page "<product>"

    Examples:
      | product  |
      | speaker  |
      | mobile   |
      | laptop   |
      | earphone |
