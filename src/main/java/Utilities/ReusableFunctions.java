package Utilities;

import BaseClass.LibraryClass;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;


public class ReusableFunctions {

    Logger log;

    public ReusableFunctions() {
        this.log = LogManager.getLogger(ReusableFunctions.class);
    }

    public ReusableFunctions(org.openqa.selenium.WebDriver driver) {
        LibraryClass.driver = driver;
        this.log = LogManager.getLogger(ReusableFunctions.class);
    }

    public void sendText(WebElement element, String value) {
        try {
            element.clear();
            element.sendKeys(value);
            log.info(" sendText(): Entered '" + value + "' in field.");
        } catch (Exception e) {
            log.error(" sendText(): Failed to enter '" + value + "' - " + e.getMessage());
            Assert.fail("Failed to enter text using sendText()");
        }
    }
    
    public void selectDropDownOption(WebElement element, String value) {
        try {
        	Select sel = new Select(element);
        	sel.selectByVisibleText(value);
            log.info(" selectDropDownOption(): Entered '" + value + "' in field.");
        } catch (Exception e) {
            log.error(" selectDropDownOption(): Failed to enter '" + value + "' - " + e.getMessage());
            Assert.fail("Failed to enter text using sendText()");
        }
    }

    public void enterText(WebElement element, String value, String fieldName) {
        try {
            element.clear();
            element.sendKeys(value);
            log.info("enterText(): '" + value + "' entered in: " + fieldName);
        } catch (Exception e) {
            log.error(" enterText(): Failed in " + fieldName + " - " + e.getMessage());
            Assert.fail("Failed to enter text in " + fieldName);
        }
    }
    
    public void chooseFromSlider(WebElement element, String value, String fieldName, WebDriver driver) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('input'));", element, value);
            log.info("chooseFromSlider(): '" + value + "' set in: " + fieldName);
        } catch (Exception e) {
            log.error("chooseFromSlider(): Failed in " + fieldName + " - " + e.getMessage());
            Assert.fail("Failed to set value in " + fieldName);
        }
    }



    public void clickElement(WebElement element, String elementName) {
        try {
            element.click();
            log.info(" Clicked on: " + elementName);
        } catch (Exception e) {
            log.error(" Click failed on: " + elementName + " - " + e.getMessage());
            Assert.fail("Click failed on: " + elementName);
        }
    }

    public String getElementText(WebElement element, String fieldName) {
        try {
            String text = element.getText().trim();
            log.info(" Text retrieved from " + fieldName + ": " + text);
            return text;
        } catch (Exception e) {
            log.error(" Could not retrieve text from " + fieldName + ": " + e.getMessage());
            return "";
        }
    }

    public void verifyElementDisplayed(WebElement element, String elementName) {
        try {
            Assert.assertTrue(element.isDisplayed(), " Not visible: " + elementName);
            log.info(" Element visible: " + elementName);
        } catch (AssertionError e) {
            log.error(" Element visibility check failed: " + elementName);
            throw e;
        }
    }

    public void verifyTitle(String expectedTitle) {
        try {
            String actualTitle = LibraryClass.getDriver().getTitle();
            Assert.assertEquals(actualTitle, expectedTitle, "❌ Title mismatch");
            log.info("Title matched: " + actualTitle);
        } catch (AssertionError e) {
            log.error("Title mismatch. Expected: " + expectedTitle + ", Actual: " + LibraryClass.getDriver().getTitle());
            throw e;
        }
    }
    
    

    public String getValidationMessage(WebElement element, String fieldName) {
        try {
            String message = element.getAttribute("validationMessage");
            log.info(" Validation message for " + fieldName + ": " + message);
            return message;
        } catch (Exception e) {
            log.error(" Could not fetch validation message for " + fieldName + ": " + e.getMessage());
            return "";
        }
    }
}
