
Feature: Ticket Booking – Field Validation and Data Format

  Scenario Outline: Check if all fields are present on the Ticket Booking form
    Given the user is on the Ticket Booking page
    Then the "<FieldName>" of type "<ElementType>" should be visible

    Examples:
      | FieldName         | ElementType |
      | From              | input       |
      | To                | input       |
      | Boarding Point    | input       |
      | Dropping Point    | input       |
      | Date              | input       |
      | Time              | dropdown    |
      | Bus Type          | dropdown    |
      | Name              | input       |
      | Phone             | input       |
      | Gender            | radio       |
      | Country           | dropdown    |
      | Address           | textarea    |
      | Submit            | button      |

  Scenario Outline: Validate required Booking Fields with invalid or blank data
    Given the user is on the Ticket Booking page
    When the user enters "<From>", "<To>", "<Boarding>", "<Dropping>", "<Date>" in respective fields
    And submits the ticket booking form
    Then validation error should appear for required fields

    Examples:
      | From  | To    | Boarding | Dropping | Date       |
      |       | Bhopal | BusStop1 | Stop2    | 2024-01-01 |
      | Indore|       | BusStop1 | Stop2    | 2024-01-01 |
      | Ujjain| Dewas |          | Stop2    | 2024-01-01 |
      | Ujjain| Dewas | BusStop1 |          | 2024-01-01 |
      | Ujjain| Dewas | BusStop1 | Stop2    |            |
    