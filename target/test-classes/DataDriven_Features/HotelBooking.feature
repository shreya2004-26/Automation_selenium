Feature: Data Driven Testing for Hotel Booking Form

  Scenario: Testing Hotel Booking Form for Valid Data
    Given Navigate to the Hotel Booking Page
    When Fill the data to Hotel Booking Form
    Then Validate the Hotel result table
  
  Scenario: Testing Hotel Booking Form for Invalid Data
    Given Navigate to the Hotel Booking Page
    When Fill the invalid data to Hotel Booking Form
    Then Validate the Hotel result table
