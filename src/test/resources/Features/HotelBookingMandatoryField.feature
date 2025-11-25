Feature: Hotel Booking – Mandatory Field Validation

  Scenario Outline: Validate visibility of required fields on Hotel Booking page
    Given the user is on the Hotel Booking page
    Then the "<FieldName>" field of type "<ElementType>" on hotel form should be visible

    Examples:
      | FieldName          | ElementType |
      | First Name         | input       |
      | Last Name          | input       |
      | Email              | input       |
      | Phone              | input       |
      | Room Type          | dropdown    |
      | Number of Guests   | input       |
      | Check-in Date      | input       |
      | Check-out Date     | input       |
      | Price/Night        | slider      |
      | Free Pickup        | radio       |