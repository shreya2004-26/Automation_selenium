package Stepdefinitions;

import Pages.*;
import Utilities.*;
import io.cucumber.java.en.*;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import BaseClass.LibraryClass;   
import java.util.Properties;      

public class HotelBookingInputFormatSteps {

	private WebDriver driver= LibraryClass.driver;
    // Shared WebDriver and Properties instance from TestRunner
    private Properties prop = LibraryClass.prop;

    // Page Object Model and Reusable Functions instance initialization
    HotelBookingPage hotel = new HotelBookingPage(driver);
    ReusableFunctions rf = new ReusableFunctions(driver);

    // Logger instance for logging test steps
    private static final Logger logger = LogManager.getLogger(LibraryClass.class);
    
    /**
     * Step Definition: Navigates to the Hotel Booking form URL specified in the properties file.
     * Also verifies the page title matches the expected title.
     */
    @Given("the user navigates to the Hotel Booking form")
    public void user_navigates_to_booking_form() {
        String hotelBookingUrl = prop.getProperty("hotelBookingURL");
        driver.get(hotelBookingUrl);
        logger.info("Application launched");
        rf.verifyTitle("HotelBooking");
    }

    /**
     * Step Definition: Enters first name and last name in their respective fields.
     * If the name is marked as "invalid", checks whether the appropriate error message is displayed.
     * @param firstName User's first name input
     * @param lastName User's last name input
     * @param validation Indicates whether the name is valid or invalid
     */
    @When("the user enters first name {string} and last name {string} are {string}")
    public void user_enters_first_name_and_last_name(String firstName, String lastName,String validation) {
        rf.enterText(hotel.firstName, firstName, "First Name");
        rf.enterText(hotel.lastName, lastName, "Last Name");
        if(validation.equalsIgnoreCase("invalid")) {
            logger.error("BUG: Invalid name accepted");
            boolean found = hotel.nameErrorMessage.isDisplayed();
            Assert.assertTrue(found,"BUG: Invalid name accepted");
        }
        logger.info("entered first name and last name executed");
    }

    /**
     * Step Definition: Enters the phone number into the Phone Number field.
     * @param phoneNumber Phone number input
     */
    @When("the user enters {string} in the Phone Number field")
    public void user_enters_phone(String phoneNumber) {
        rf.enterText(hotel.phone, phoneNumber, "Phone Number");
        logger.info("phone number entered method executed");
    }

    /**
     * Step Definition: Submits the hotel booking form.
     */
    @When("submits the form")
    public void submits_the_form() {
        rf.clickElement(hotel.submitButton, "Submit");
        logger.info("submits the form executed");
    }

    /**
     * Step Definition: Validates that an error message appears when an invalid name is entered.
     */
    @Then("an error message should be displayed for an invalid name")
    public void verify_invalid_name_error() {
        String message = hotel.firstName.getAttribute("validationMessage");
        logger.info("verify invalid name error executed");
        Assert.assertNotNull(message, "Validation message was not found."); 
    }

    /**
     * Step Definition: Validates whether an error message appears or not based on phone number validity.
     * If invalid, checks for error display. If valid, ensures no error is shown.
     * @param outcome Expected validation result: "valid" or "invalid"
     */
    @Then("the phone number validation should be {string}")
    public void the_phone_number_validation_should_be(String outcome) {
        if (outcome.equalsIgnoreCase("invalid")) {
            try {
                Thread.sleep(500);
                logger.error("BUG FOUND: No validation message appeared for an invalid phone number.");
                Assert.assertTrue(hotel.phoneErrorMessage.isDisplayed(),
                        "BUG FOUND: No validation message appeared for an invalid phone number.");
            } catch (Exception e) {
                Assert.fail("BUG FOUND: The phone number error message element could not be found. The form likely submitted incorrectly.");
                logger.error("BUG FOUND: The phone number error message element could not be found. The form likely submitted incorrectly.");
            }
        } else if (outcome.equalsIgnoreCase("valid")) {
            boolean isErrorVisible;
            try {
                isErrorVisible = hotel.phoneErrorMessage.isDisplayed();
            } catch (org.openqa.selenium.NoSuchElementException e) {
                isErrorVisible = false;
                logger.info("The error is not present");
            }
            logger.error("BUG: An error message was displayed for a VALID phone number.");
            Assert.assertFalse(isErrorVisible, 
                "BUG: An error message was displayed for a VALID phone number.");
        }
    }
}
