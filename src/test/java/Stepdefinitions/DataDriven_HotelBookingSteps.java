package Stepdefinitions;

import java.util.List;
import java.util.Map;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.asserts.SoftAssert;

import BaseClass.LibraryClass;
import Pages.HotelBookingPage;
import Utilities.ExcelReader;
import Utilities.ReusableFunctions;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class DataDriven_HotelBookingSteps {
	
	private WebDriver driver= LibraryClass.driver;
    // Shared WebDriver and Properties instance from TestRunner
    private Properties prop = LibraryClass.prop;
 // Page Object Model and Reusable Functions instance initialization
    HotelBookingPage hotel = new HotelBookingPage(driver);
    ReusableFunctions rf = new ReusableFunctions(driver);

    // Logger instance for logging test steps
    private static final Logger logger = LogManager.getLogger(LibraryClass.class);
    public List<Map<String, String>> data ;

	SoftAssert sa;
	@Given("Navigate to the Hotel Booking Page")
	public void navigate_to_the_hotel_booking_page() {
		sa = new SoftAssert();
		String hotelBookingUrl = prop.getProperty("hotelBookingURL");
        driver.get(hotelBookingUrl);
        logger.info("Application launched");
        rf.verifyTitle("HotelBooking");
	}
	@When("Fill the data to Hotel Booking Form")
	public void fill_the_data_to_hotel_booking_form() {

	    // Read hotel booking data from Excel
	    data = ExcelReader.getHotelBookingData("Sheet1"); // You already have this in Utilities

	    for (Map<String, String> row : data) {
	        logger.info("Filling form for: " + row);
	    
	        rf.enterText(hotel.firstName, row.get("FirstName"), "First Name");
	        rf.enterText(hotel.lastName, row.get("LastName"), "Last Name");
	        rf.enterText(hotel.email, row.get("Email"), "Email");
	        rf.enterText(hotel.phone, row.get("PhoneNumber"), "Phone");
	        rf.selectDropDownOption(hotel.roomTypeDropdown, row.get("Room Type"));
	        rf.enterText(hotel.guestCount, row.get("Number of Guests"), "Number of Guests");
	        rf.enterText(hotel.checkinDate, row.get("Check in Date"), "Check-In Date");
	        rf.enterText(hotel.checkoutDate, row.get("Check Out Date"), "Check-Out Date");
	        rf.chooseFromSlider(hotel.priceSlider, row.get("Price/night"), "Price",driver);
	        
	        if ("Yes".equalsIgnoreCase(row.get("Free Pickup"))) {
	            rf.clickElement(hotel.pickupYes, "Pickup Yes");
	        }
	        
	        rf.selectDropDownOption(hotel.ratingDropdown, row.get("Guest Rating"));
	        rf.selectDropDownOption(hotel.locationDropdown, row.get("Location"));
	        rf.enterText(hotel.message, row.get("Your Message"), "Message");

	        // Submit form
	        hotel.submitForm();

	       
        	sa.assertEquals(hotel.getSubmittedName(), row.get("FirstName") + " " + row.get("LastName"), "Name Mismatch");
	        sa.assertEquals(hotel.getSubmittedEmail(), row.get("Email"), "Email Mismatch");
	        sa.assertEquals(hotel.getSubmittedPhone(), row.get("PhoneNumber"), "Phone Mismatch");
	        sa.assertEquals(hotel.getSubmittedGuestCount(), row.get("Number of Guests"), "Guests Mismatch");
	        sa.assertEquals(hotel.getSubmittedCheckInDate(), row.get("Check in Date"), "Check-In Date Mismatch");
	        sa.assertEquals(hotel.getSubmittedCheckOutDate(), row.get("Check Out Date"), "Check-Out Date Mismatch");
	        sa.assertEquals(hotel.getSubmittedPrice(), row.get("Price/night"), "Price Mismatch");
	        sa.assertEquals(hotel.getSubmittedRating(), row.get("Guest Rating"), "Rating Mismatch");
	        sa.assertEquals(hotel.getSubmittedLocation(), row.get("Location"), "Location Mismatch");
	        sa.assertEquals(hotel.getSubmittedMessage(), row.get("Your Message"), "Message Mismatch");
	        
	        
	    }

	}
	
	
	@When("Fill the invalid data to Hotel Booking Form")
	public void fill_the_invalid_data_to_hotel_booking_form() {

	    // Read hotel booking data from Excel
	    data = ExcelReader.getHotelBookingData("Invalid"); // You already have this in Utilities

	    for (Map<String, String> row : data) {
	        logger.info("Filling form for: " + row);
	    
	        rf.enterText(hotel.firstName, row.get("FirstName"), "First Name");
	        rf.enterText(hotel.lastName, row.get("LastName"), "Last Name");
	        rf.enterText(hotel.email, row.get("Email"), "Email");
	        rf.enterText(hotel.phone, row.get("PhoneNumber"), "Phone");
	        rf.selectDropDownOption(hotel.roomTypeDropdown, row.get("Room Type"));
	        rf.enterText(hotel.guestCount, row.get("Number of Guests"), "Number of Guests");
	        rf.enterText(hotel.checkinDate, row.get("Check in Date"), "Check-In Date");
	        rf.enterText(hotel.checkoutDate, row.get("Check Out Date"), "Check-Out Date");
	        rf.chooseFromSlider(hotel.priceSlider, row.get("Price/night"), "Price",driver);
	        
	        if ("Yes".equalsIgnoreCase(row.get("Free Pickup"))) {
	            rf.clickElement(hotel.pickupYes, "Pickup Yes");
	        }
	        
	        rf.selectDropDownOption(hotel.ratingDropdown, row.get("Guest Rating"));
	        rf.selectDropDownOption(hotel.locationDropdown, row.get("Location"));
	        rf.enterText(hotel.message, row.get("Your Message"), "Message");

	        // Submit form
	        hotel.submitForm();

            boolean found = hotel.getSubmittedName().equalsIgnoreCase( row.get("FirstName") + " " + row.get("LastName"));
            sa.assertTrue(found,"BUG: Invalid name accepted");
            found = hotel.getSubmittedEmail().equalsIgnoreCase(row.get("Email"));
            sa.assertFalse(found, "BUG: Invalid email accepted");
            found = hotel.getSubmittedPhone().equals(row.get("PhoneNumber"));
            sa.assertTrue(found, "BUG: Phone number mismatch");
            found = hotel.getSubmittedGuestCount().equals(row.get("Number of Guests"));
            sa.assertTrue(found, "BUG: Guest count mismatch");
            found = hotel.getSubmittedCheckInDate().equals(row.get("Check in Date"));
            sa.assertTrue(found, "BUG: Check-in date mismatch");
            found = hotel.getSubmittedCheckOutDate().equals(row.get("Check Out Date"));
            sa.assertTrue(found, "BUG: Check-out date mismatch");
            found = hotel.getSubmittedPrice().equals(row.get("Price/night"));
            sa.assertTrue(found, "BUG: Price mismatch");
            found = hotel.getSubmittedRating().equals(row.get("Guest Rating"));
            sa.assertTrue(found, "BUG: Guest rating mismatch");
            found = hotel.getSubmittedLocation().equals(row.get("Location"));
            sa.assertTrue(found, "BUG: Location mismatch");
            found = hotel.getSubmittedMessage().equals(row.get("Your Message"));
            sa.assertTrue(found, "BUG: Message mismatch");
	        
	        
	    }

	}
	
	
	@Then("Validate the Hotel result table")
	public void validate_the_hotel_result_table() {

	    if (data == null || data.isEmpty()) {
	        logger.error("No test data found for validation");
	        sa.fail("Test data is empty");
	        sa.assertAll();
	        return;
	    }

	    Map<String, String> lastRow = data.get(data.size() - 1);
	    logger.info("Validating result table for: " + lastRow);
	    sa.assertAll();
	}
 


}
