package Pages;

import Utilities.ReusableFunctions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * This class represents the Page Object Model for the Ticket Booking Form.
 * It encapsulates all the elements and operations related to the booking form
 * such as entering booking and personal details, submitting the form, and retrieving
 * submitted information for validation.
 */
public class TicketBookingPage {

    WebDriver driver;
    ReusableFunctions rf;
    
    
    // --- Constructor ---
    /**
     * Initializes the TicketBookingPage with the provided WebDriver instance.
     * @param driver WebDriver instance to interact with browser elements
     */
    public TicketBookingPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        rf = new ReusableFunctions(driver);
    }

    // --- Booking Details Section ---
    // Web elements representing fields for ticket booking details
    @FindBy(xpath="//input[@id='from']") public WebElement fromField;
    @FindBy(xpath="//input[@id='to']") public WebElement toField;
    @FindBy(xpath="//input[@id='boarding']") public WebElement boardingPointField;
    @FindBy(xpath="//input[@id='dropping']") public WebElement droppingPointField;
    @FindBy(xpath="//input[@id='date']") public WebElement dateField;
    @FindBy(xpath="//select[@id='Time']") public WebElement timeDropdown;
    @FindBy(xpath="//select[@id='bus']") public WebElement busTypeDropdown;

    // --- Personal Details Section ---
    // Web elements representing fields for user’s personal details
    @FindBy(xpath="//input[@id='name']") public WebElement nameField;
    @FindBy(xpath="//input[@id='phone']") public WebElement phoneField;
    @FindBy(xpath="//input[@id='male']") public WebElement genderMale;
    @FindBy(xpath="//input[@id='female']") public WebElement genderFemale;
    @FindBy(xpath="//input[@id='other']") public WebElement genderOther;
    @FindBy(xpath="//select[@id='country']") public WebElement countryDropdown;
    @FindBy(xpath="//textarea[@id='address']") public WebElement addressField;

    // --- Submit Button ---
    // Web element for the form's submit button
    @FindBy(xpath = "//button[text()='Submit']") public WebElement submitButton;

    // --- Result Fields after Submission ---
    // Web elements to capture submitted results displayed after form submission
    @FindBy(xpath = "//td[text()='From']/following-sibling::td") public WebElement resultFrom;
    @FindBy(xpath = "//td[text()='TO']/following-sibling::td") public WebElement resultTo;
    @FindBy(xpath = "//td[text()='Boarding']/following-sibling::td") public WebElement resultBoarding;
    @FindBy(xpath = "//td[text()='Dropping']/following-sibling::td") public WebElement resultDropping;
    @FindBy(xpath = "//td[text()='Date']/following-sibling::td") public WebElement resultDate;
    @FindBy(xpath = "//td[text()='Time']/following-sibling::td") public WebElement resultTime;
    @FindBy(xpath = "//td[text()='BusType']/following-sibling::td") public WebElement resultBusType;
    @FindBy(xpath = "//td[text()='Name']/following-sibling::td") public WebElement resultName;
    @FindBy(xpath = "//td[text()='Phone']/following-sibling::td") public WebElement resultPhone;
    @FindBy(xpath = "//td[text()='Gender']/following-sibling::td") public WebElement resultGender;
    @FindBy(xpath = "//td[text()='Country']/following-sibling::td") public WebElement resultCountry;
    @FindBy(xpath = "//td[text()='Address']/following-sibling::td") public WebElement resultAddress;

    // --- Form Filling Actions ---

    /**
     * Fills out the ticket booking section of the form.
     * @param from Origin location
     * @param to Destination location
     * @param board Boarding point
     * @param drop Dropping point
     * @param date Travel date
     * @param time Travel time
     * @param type Bus type
     */
    public void fillBookingDetails(String from, String to, String board, String drop, String date, String time, String type) {
        rf.enterText(fromField, from, "From");
        rf.enterText(toField, to, "To");
        rf.enterText(boardingPointField, board, "Boarding Point");
        rf.enterText(droppingPointField, drop, "Dropping Point");
        rf.enterText(dateField, date, "Date");
        rf.selectDropDownOption(timeDropdown, time);
        rf.selectDropDownOption(busTypeDropdown, type);
    }

    /**
     * Fills out the personal information section of the form.
     * @param name Passenger name
     * @param phone Contact number
     * @param gender Passenger gender
     * @param country Country of residence
     * @param address Address details
     */
    public void fillPersonalDetails(String name, String phone, String gender, String country, String address) {
        rf.enterText(nameField, name, "Name");
        rf.enterText(phoneField, phone, "Phone");

        if (gender.equalsIgnoreCase("male")) {
            rf.clickElement(genderMale, "Gender Male");
        } else if (gender.equalsIgnoreCase("female")) {
            rf.clickElement(genderFemale, "Gender Female");
        } else {
            rf.clickElement(genderOther, "Gender Other");
        }

        rf.selectDropDownOption(countryDropdown, country);
        rf.enterText(addressField, address, "Address");
    }

    /**
     * Clicks on the submit button to submit the form.
     */
    public void submitForm() {
        rf.clickElement(submitButton, "Submit Button");
    }

    // --- Result Getters Using Reusable Functions ---

    /**
     * Retrieves submitted 'From' value.
     * @return From location
     */
    public String getSubmittedFrom() {
        return rf.getElementText(resultFrom, "Result From");
    }

    /**
     * Retrieves submitted 'To' value.
     * @return To location
     */
    public String getSubmittedTo() {
        return rf.getElementText(resultTo, "Result To");
    }

    /**
     * Retrieves submitted boarding point.
     * @return Boarding location
     */
    public String getSubmittedBoarding() {
        return rf.getElementText(resultBoarding, "Result Boarding");
    }

    /**
     * Retrieves submitted dropping point.
     * @return Dropping location
     */
    public String getSubmittedDropping() {
        return rf.getElementText(resultDropping, "Result Dropping");
    }

    /**
     * Retrieves submitted travel date.
     * @return Travel date
     */
    public String getSubmittedDate() {
        return rf.getElementText(resultDate, "Result Date");
    }

    /**
     * Retrieves submitted time.
     * @return Travel time
     */
    public String getSubmittedTime() {
        return rf.getElementText(resultTime, "Result Time");
    }

    /**
     * Retrieves submitted bus type.
     * @return Bus type
     */
    public String getSubmittedBusType() {
        return rf.getElementText(resultBusType, "Result Bus Type");
    }

    /**
     * Retrieves submitted passenger name.
     * @return Name
     */
    public String getSubmittedName() {
        return rf.getElementText(resultName, "Result Name");
    }

    /**
     * Retrieves submitted phone number.
     * @return Phone number
     */
    public String getSubmittedPhone() {
        return rf.getElementText(resultPhone, "Result Phone");
    }

    /**
     * Retrieves submitted gender.
     * @return Gender
     */
    public String getSubmittedGender() {
        return rf.getElementText(resultGender, "Result Gender");
    }

    /**
     * Retrieves submitted country.
     * @return Country
     */
    public String getSubmittedCountry() {
        return rf.getElementText(resultCountry, "Result Country");
    }

    /**
     * Retrieves submitted address.
     * @return Address
     */
    public String getSubmittedAddress() {
        return rf.getElementText(resultAddress, "Result Address");
    }
}
