package Stepdefinitions;

import Pages.TicketBookingPage;
// No longer need LibraryClass for getting the driver
import Utilities.ReusableFunctions;
import io.cucumber.java.en.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver; // Import WebDriver

import BaseClass.LibraryClass;
import java.util.Properties;      // Import Properties

public class TicketBookingSteps {

    // Shared WebDriver and Properties from TestRunner class
    private WebDriver driver = LibraryClass.driver;
    private Properties prop = LibraryClass.prop;

    // Page Object and utility class instances
    TicketBookingPage ticket = new TicketBookingPage(driver);
    ReusableFunctions rf = new ReusableFunctions(driver);

    // Logger for logging events and debug information
    private static final Logger logger = LogManager.getLogger(LibraryClass.class);

    /**
     * Step Definition: Navigates to the Ticket Booking page using the URL from the properties file.
     * Also verifies the page title to confirm successful navigation.
     */
    @Given("the user is on the Ticket Booking page")
    public void user_on_ticket_booking_page() {
        String ticketBookingUrl = prop.getProperty("ticketBookingURL");
        logger.info("ticket url extracted");
        driver.get(ticketBookingUrl);
        System.out.println("Navigated to: " + ticketBookingUrl);
        logger.info("Application launched");
        String expectedTitle = "TicketBooking";
        rf.verifyTitle(expectedTitle);
    }

    /**
     * Step Definition: Verifies the visibility of a given form field on the Ticket Booking page.
     * Handles both input fields and dropdowns, including gender radio buttons.
     *
     * @param fieldName Name of the field to verify (e.g., From, To, Gender)
     * @param elementType Type of the form element (e.g., input, dropdown, radio); currently not used in logic
     */
    @Then("the {string} of type {string} should be visible")
    public void field_should_be_visible(String fieldName, String elementType) {
        switch (fieldName) {
            case "From":
                rf.verifyElementDisplayed(ticket.fromField, fieldName);
                break;
            case "To":
                rf.verifyElementDisplayed(ticket.toField, fieldName);
                break;
            case "Boarding Point":
                rf.verifyElementDisplayed(ticket.boardingPointField, fieldName);
                break;
            case "Dropping Point":
                rf.verifyElementDisplayed(ticket.droppingPointField, fieldName);
                break;
            case "Date":
                rf.verifyElementDisplayed(ticket.dateField, fieldName);
                break;
            case "Time":
                rf.verifyElementDisplayed(ticket.timeDropdown, fieldName);
                break;
            case "Bus Type":
                rf.verifyElementDisplayed(ticket.busTypeDropdown, fieldName);
                break;
            case "Name":
                rf.verifyElementDisplayed(ticket.nameField, fieldName);
                break;
            case "Phone":
                rf.verifyElementDisplayed(ticket.phoneField, fieldName);
                break;
            case "Gender":
                rf.verifyElementDisplayed(ticket.genderMale, "Gender - Male");
                rf.verifyElementDisplayed(ticket.genderFemale, "Gender - Female");
                rf.verifyElementDisplayed(ticket.genderOther, "Gender - Other");
                break;
            case "Country":
                rf.verifyElementDisplayed(ticket.countryDropdown, fieldName);
                break;
            case "Address":
                rf.verifyElementDisplayed(ticket.addressField, fieldName);
                break;
            case "Submit":
                rf.verifyElementDisplayed(ticket.submitButton, fieldName);
                break;
            default:
                logger.error("Field not recognized: " + fieldName);
                System.out.println("Field not recognized: " + fieldName);
        }
    }

    /**
     * Step Definition: Enters values into multiple ticket form fields.
     * This is used for both valid and invalid or blank test cases.
     *
     * @param from Value for the 'From' field
     * @param to Value for the 'To' field
     * @param board Value for the 'Boarding Point' field
     * @param drop Value for the 'Dropping Point' field
     * @param date Value for the 'Date' field
     */
    @When("the user enters {string}, {string}, {string}, {string}, {string} in respective fields")
    public void user_enters_invalid_or_blank_data(String from, String to, String board, String drop, String date) {
        rf.sendText(ticket.fromField, from);
        rf.sendText(ticket.toField, to);
        rf.sendText(ticket.boardingPointField, board);
        rf.sendText(ticket.droppingPointField, drop);
        rf.sendText(ticket.dateField, date);
        logger.info("invalid data aand blank data method executed");
    }

    /**
     * Step Definition: Clicks the submit button to attempt booking the ticket.
     */
    @And("submits the ticket booking form")
    public void submit_ticket_booking_form() {
        rf.clickElement(ticket.submitButton, "Submit Button");
        logger.info("submit ticket booking form executed");
    }

    /**
     * Step Definition: Placeholder method to validate that error messages are shown for required fields.
     * Actual validation logic should be implemented here.
     */
    @Then("validation error should appear for required fields")
    public void validation_error_should_appear() {
        logger.info("validation error should method executed from ticketbookingsteps");
    }
}
