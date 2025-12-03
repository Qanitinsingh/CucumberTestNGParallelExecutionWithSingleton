package page.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import manage.driver.DriverFactory;
import org.openqa.selenium.WebDriver;
import page.methods.ParallelExecutionMethods;

public class ParallelExecutionSteps {
    public WebDriver driver;

    public ParallelExecutionSteps() {
        // Fetch ThreadLocal WebDriver for this scenario
        driver = DriverFactory.getDriver();
    }

    @Given("I open website {string}")
    public void i_open_website(String url) {
        ParallelExecutionMethods.enterUrl(driver, url);
    }

    @Then("Title contains {string}")
    public void title_contains(String expectedTitle) {
        ParallelExecutionMethods.verifyTitle(driver, expectedTitle);
    }
    @Then("I click on logo")
    public void title_contains() {
        ParallelExecutionMethods.clickNovoice(driver);
    }

}
