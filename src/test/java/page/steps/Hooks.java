package page.steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import manage.driver.DriverFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Hooks {

    private static final Logger logger = LoggerFactory.getLogger(Hooks.class);

    @Before
    public void setup(Scenario scenario) {

        // 1. Read browser from system property: -Dbrowser=firefox
        String browserFromProperty = System.getProperty("browser");

        // 2. Read browser from scenario tags: @chrome / @firefox / @edge / @safari
        String browserFromTag = scenario.getSourceTagNames().stream()
                .filter(tag -> tag.matches("@(chrome|firefox|edge|safari)"))
                .map(tag -> tag.replace("@", ""))
                .findFirst()
                .orElse(null);

        // 3. Decide browser
        String browser = browserFromProperty != null && !browserFromProperty.isEmpty()
                ? browserFromProperty
                : (browserFromTag != null ? browserFromTag : "chrome");

        logger.info("Thread {} → Launching Browser: {}",
                Thread.currentThread().getId(), browser);

        // 4. Set WebDriver instance for this thread
        DriverFactory.setDriver(browser);
    }

    @After
    public void tearDown(Scenario scenario) {
        WebDriver driver = DriverFactory.getDriver();
        String browser = DriverFactory.getBrowser();

        try {
            if (scenario.isFailed() && driver != null) {
                captureScreenshot(scenario, driver);
            } else {
                logger.info("Scenario '{}' PASSED", scenario.getName());
            }
        } catch (Exception e) {
            logger.error("Error during @After processing: {}", e.getMessage(), e);
        } finally {
            // IMPORTANT: Quit only thread-local driver
            DriverFactory.quitDriver();
            logger.info("Thread {} → Browser {} quit successfully",
                    Thread.currentThread().getId(), browser);
        }
    }

    private void captureScreenshot(Scenario scenario, WebDriver driver) throws IOException {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String screenshotName =
                scenario.getName().replaceAll("[^a-zA-Z0-9]", "_")
                        + "_" + timestamp + ".png";

        File screenshotDir = new File(System.getProperty("user.dir") + File.separator + "ScreenShots");
        if (!screenshotDir.exists()) screenshotDir.mkdirs();

        // Save screenshot file
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File dest = new File(screenshotDir, screenshotName);
        Files.copy(src.toPath(), dest.toPath());

        // Attach screenshot to Cucumber Report
        byte[] bytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        scenario.attach(bytes, "image/png", screenshotName);

        logger.error("Scenario '{}' FAILED → Screenshot saved at: {}",
                scenario.getName(), dest.getAbsolutePath());
    }
}
