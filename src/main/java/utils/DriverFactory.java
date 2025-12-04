package utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class DriverFactory {

    private static WebDriver driver;

    public static WebDriver getDriver() {

        if (driver == null) {
            driver = initDriver();
        }

        return driver;
    }

    private static WebDriver initDriver() {

        String browser = ConfigReader.get("browser").toLowerCase();

        switch (browser) {
            case "chrome":
                return initChromeDriver();

            case "firefox":
                return initFirefoxDriver();

            case "edge":
                return initEdgeDriver();

            default:
                throw new RuntimeException("❌ Unsupported browser: " + browser);
        }
    }

    // CHROME
    private static WebDriver initChromeDriver() {

        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();

        options.setPageLoadStrategy(PageLoadStrategy.NORMAL);

        // HEADLESS
        if (ConfigReader.get("headless").equalsIgnoreCase("true")) {
            options.addArguments("--headless=new");
        }

        // INCOGNITO
        if (ConfigReader.get("incognito").equalsIgnoreCase("true")) {
            options.addArguments("--incognito");
        }

        // WINDOW SIZE
        String size = ConfigReader.get("windowSize");
        if (size != null && !size.isEmpty()) {
            options.addArguments("--window-size=" + size);
        }

        options.addArguments("--disable-infobars");
        options.addArguments("--disable-notifications");
        options.addArguments("--remote-allow-origins=*");

        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        return driver;
    }

    // FIREFOX
    private static WebDriver initFirefoxDriver() {

        WebDriverManager.firefoxdriver().setup();
        FirefoxOptions options = new FirefoxOptions();

        if (ConfigReader.get("headless").equalsIgnoreCase("true")) {
            options.addArguments("-headless");
        }

        return new FirefoxDriver(options);
    }

    // EDGE
    private static WebDriver initEdgeDriver() {

        WebDriverManager.edgedriver().setup();
        EdgeOptions options = new EdgeOptions();

        if (ConfigReader.get("headless").equalsIgnoreCase("true")) {
            options.addArguments("--headless=new");
        }

        return new EdgeDriver(options);
    }

    // QUIT DRIVER
    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
