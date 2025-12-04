package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoggedInPage extends BasePage {

    private By loggedInText = By.xpath("//a[contains(text(),'Logged in as')]");
    private By deleteAccountButton = By.cssSelector("a[href='/delete_account']");

    public LoggedInPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoggedIn() {
        return isDisplayed(loggedInText);
    }

    public void clickDeleteAccount() {
        click(deleteAccountButton);
    }
}
