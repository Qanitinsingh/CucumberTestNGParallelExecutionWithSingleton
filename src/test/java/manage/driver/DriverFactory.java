package manage.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class DriverFactory {
    // ThreadLocal holds one WebDriver per thread
    private static final ThreadLocal<WebDriver> threadLocalDriver = new ThreadLocal<>();
    private static final ThreadLocal<String> threadLocalBrowser = new ThreadLocal<>();

    public static WebDriver getDriver() {
        return threadLocalDriver.get();
    }

    public static String getBrowser() {
        return threadLocalBrowser.get();
    }

    public static void setDriver(String browserName) {
        if (browserName == null || browserName.trim().isEmpty()) {
            browserName = "chrome";
        }
        browserName = browserName.toLowerCase();
        threadLocalBrowser.set(browserName);

        WebDriver driver;
        switch (browserName) {
            case "firefox":

                driver = new FirefoxDriver();
                break;
            case "edge":

                driver = new EdgeDriver();
                break;
            case "safari":

                driver = new SafariDriver();
                break;
            case "chrome":
            default:
                driver = new ChromeDriver();
                // you can set headless when needed via ChromeOptions
                ChromeOptions options = new ChromeOptions();
                // options.addArguments("--headless=new"); // enable for CI if needed
                driver = new ChromeDriver(options);
                break;
        }

        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        threadLocalDriver.set(driver);
    }

    public static void quitDriver() {
        WebDriver driver = threadLocalDriver.get();
        if (driver != null) {
            try {
                driver.quit();
            } catch (Exception ignored) {
            }
        }
        threadLocalDriver.remove();
        threadLocalBrowser.remove();
    }
}
