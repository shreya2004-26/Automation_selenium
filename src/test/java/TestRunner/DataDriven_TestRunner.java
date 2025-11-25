package TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;



@CucumberOptions(
	    features = "src/test/resources/DataDriven_Features/", // Path to feature files
	    glue = {"Stepdefinitions", "Hooks"},      // Step definition and hook packages
	    plugin = {"pretty", "html:target/DataDrivenReports/cucumber-reports.html"}, // Report generation
	    monochrome = true                         // Makes console output more readable
	)
public class DataDriven_TestRunner extends AbstractTestNGCucumberTests {

}
