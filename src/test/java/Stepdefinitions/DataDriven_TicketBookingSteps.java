package Stepdefinitions;

import Pages.TicketBookingPage;
import Utilities.ExcelReader;
import Utilities.ReusableFunctions;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.asserts.SoftAssert;

import BaseClass.LibraryClass;

import java.util.List;
import java.util.Map;
import java.util.Properties;

public class DataDriven_TicketBookingSteps {

    private WebDriver driver = LibraryClass.driver;
    private Properties prop = LibraryClass.prop;

    TicketBookingPage ticket = new TicketBookingPage(driver);
    ReusableFunctions rf = new ReusableFunctions(driver);
    SoftAssert sa;
    private static final Logger logger = LogManager.getLogger(LibraryClass.class);
    public List<Map<String, String>> data;

    @Given("Navigate to the Ticket Booking Page")
    public void navigate_to_the_ticket_booking_page() {
        sa = new SoftAssert();
        String ticketBookingUrl = prop.getProperty("ticketBookingURL");
        logger.info("ticket url extracted");
        driver.get(ticketBookingUrl);
        System.out.println("Navigated to: " + ticketBookingUrl);
        logger.info("Application launched");
        String expectedTitle = "TicketBooking";
        rf.verifyTitle(expectedTitle);
    }

    @When("Fill the data to Ticket Booking Form")
    public void fill_the_data_to_ticket_booking_form() {
        data = ExcelReader.getTicketBookingData("Sheet1");

        for (Map<String, String> row : data) {
            // Fill Booking Details
            ticket.fillBookingDetails(
                    row.get("From"),
                    row.get("To"),
                    row.get("Boarding Point"),
                    row.get("Dropping Point"),
                    row.get("Date"),
                    row.get("Time"),
                    row.get("Bus Type")
            );

            // Fill Personal Details
            ticket.fillPersonalDetails(
                    row.get("Name"),
                    row.get("Phone Number"),
                    row.get("Gender"),
                    row.get("Country"),
                    row.get("Address")
            );

            // Submit the form
            ticket.submitForm();

            // --- Soft Assertions ---
            sa.assertEquals(ticket.getSubmittedFrom(), row.get("From"), "Mismatch in From field");
            sa.assertEquals(ticket.getSubmittedTo(), row.get("To"), "Mismatch in To field");
            sa.assertEquals(ticket.getSubmittedBoarding(), row.get("Boarding Point"), "Mismatch in Boarding Point");
            sa.assertEquals(ticket.getSubmittedDropping(), row.get("Dropping Point"), "Mismatch in Dropping Point");
            sa.assertEquals(ticket.getSubmittedDate(), row.get("Date"), "Mismatch in Date");
            sa.assertEquals(ticket.getSubmittedBusType(), row.get("Bus Type"), "Mismatch in Bus Type");
            sa.assertEquals(ticket.getSubmittedName(), row.get("Name"), "Mismatch in Name");
            sa.assertEquals(ticket.getSubmittedPhone(), row.get("Phone Number"), "Mismatch in Phone");
            sa.assertEquals(ticket.getSubmittedCountry(), row.get("Country"), "Mismatch in Country");
            sa.assertEquals(ticket.getSubmittedAddress(), row.get("Address"), "Mismatch in Address");
        }
    }

    @Then("Validate the result table")
    public void validate_the_result_table() {
        sa.assertAll();
    }
}