package Stepdefinitions;

import Pages.HotelBookingPage;
import Utilities.ReusableFunctions;
import io.cucumber.java.en.*;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import BaseClass.LibraryClass;

public class HotelBookingMandatoryFieldSteps {

    // Shared WebDriver and Properties object obtained from TestRunner
    private WebDriver driver = LibraryClass.driver;
    private Properties prop = LibraryClass.prop;

    // Page object and utility class instance
    HotelBookingPage hotel = new HotelBookingPage(driver);
    ReusableFunctions rf = new ReusableFunctions(driver);

    // Logger instance for logging execution details
    private static final Logger logger = LogManager.getLogger(LibraryClass.class);

    /**
     * Step Definition: Launches the hotel booking page using the URL from the properties file.
     * Verifies the title to ensure the correct page is loaded.
     */
    @Given("the user is on the Hotel Booking page")
    public void user_is_on_hotel_booking_page() {
        String hotelBookingUrl = prop.getProperty("hotelBookingURL");
        driver.get(hotelBookingUrl);
        logger.info("Application launched");
        rf.verifyTitle("HotelBooking");
    }

    /**
     * Step Definition: Verifies that a specified field on the hotel booking form is visible.
     * This method uses a switch statement to map the field name to the correct WebElement on the page.
     *
     * @param fieldName Name of the field to check (e.g., First Name, Email)
     * @param elementType Type of the form element (e.g., input, dropdown); currently not used in logic
     */
    @Then("the {string} field of type {string} on hotel form should be visible")
    public void field_should_be_visible_on_hotel_form(String fieldName, String elementType) {
        WebElement elementToCheck = null;

        switch (fieldName.toLowerCase().trim()) {
            case "first name":
                elementToCheck = hotel.firstName;
                break;
            case "last name":
                elementToCheck = hotel.lastName;
                break;
            case "email":
                elementToCheck = hotel.email;
                break;
            case "phone":
                elementToCheck = hotel.phone;
                break;
            case "room type":
                elementToCheck = hotel.roomTypeDropdown;
                break;
            case "number of guests":
                elementToCheck = hotel.guestCount;
                break;
            case "check-in date":
                elementToCheck = hotel.checkinDate;
                break;
            case "check-out date":
                elementToCheck = hotel.checkoutDate;
                break;
            case "price/night":
                elementToCheck = hotel.priceSlider;
                break;
            case "free pickup":
                elementToCheck = hotel.pickupYes;
                break;
            default:
                logger.error("❌ Field not mapped in StepDefinition: " + fieldName);
                throw new RuntimeException("❌ Field not mapped in StepDefinition: " + fieldName);
        }

        rf.verifyElementDisplayed(elementToCheck, fieldName);
    }
}
