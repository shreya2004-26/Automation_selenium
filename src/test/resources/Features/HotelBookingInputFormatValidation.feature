Feature: Hotel Booking – Input Format Validation

  Scenario Outline: Validate Personal Information Fields with invalid data
    Given the user navigates to the Hotel Booking form
    When the user enters first name "<FirstName>" and last name "<LastName>" are "<validation>"
    And submits the form
    Then an error message should be displayed for an invalid name

    Examples: 
      | FirstName | LastName | validation |
      | John      | Doe      | valid      |
      |       123 |      456 | invalid    |

  Scenario Outline: Check for valid and invalid phone number format
    Given the user navigates to the Hotel Booking form
    When the user enters "<Phone>" in the Phone Number field
    And submits the form
    Then the phone number validation should be "<Outcome>"
		
    Examples: 
      | Phone      | Outcome |
      | 9876543210 | valid   |
      | abce123    | invalid |