package base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.WebElement;
import java.time.Duration;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        acceptCookiesIfVisible();
    }

    protected void click(By locator) {
        waitForElement(locator);
        driver.findElement(locator).click();
    }

    protected void type(By locator, String text) {
        waitForElement(locator);
        driver.findElement(locator).sendKeys(text);
    }

    protected String getText(By locator) {
        waitForElement(locator);
        return driver.findElement(locator).getText();
    }

    protected boolean isDisplayed(By locator) {
        waitForElement(locator);
        return driver.findElement(locator).isDisplayed();
    }

    protected void waitForElement(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void acceptCookiesIfVisible() {
        By acceptButton = By.xpath("//button[contains(., 'Zgadzam się') or contains(., 'Agree')]");
        try {
            driver.findElement(acceptButton).click();
        } catch (Exception e) {
        }
    }

}
