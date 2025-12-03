package page.methods;

import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import page.objects.ParallelExecutionObjects;

public class ParallelExecutionMethods {

    private static final Logger logger = LoggerFactory.getLogger(ParallelExecutionMethods.class);

    public static void enterUrl(WebDriver driver, String url) {
        try {
            driver.get(url);
            logger.info("Navigating to URL: {}", url);

        } catch (Exception e) {
            logger.error("Failed to navigate to URL: {}", url, e);
        }
    }
    public  static void verifyTitle(WebDriver driver, String expectedTitle) {
        try {
            String actualTitle= driver.getTitle();
            Assert.assertEquals(actualTitle, expectedTitle, "Title does not match!");
            logger.info("Verifying title contains: {}", expectedTitle);

        } catch (Exception e) {
            logger.error("Title verification failed for expected title: {}", expectedTitle, e);
        }
    }
    public  static void clickNovoice(WebDriver driver) {
        try {
            driver.findElement(ParallelExecutionObjects.NOVOICE).click();
            logger.info("Clicked on logo");

        } catch (Exception e) {
            logger.error("Clicking on logo", e);
        }
    }
}
