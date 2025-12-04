package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DeleteAccountPage extends BasePage {

    private By accountDeletedText = By.cssSelector("h2[data-qa='account-deleted']");
    private By continueButton = By.cssSelector("a[data-qa='continue-button']");

    public DeleteAccountPage(WebDriver driver) {
        super(driver);
    }

    public boolean isAccountDeleted() {
        return isDisplayed(accountDeletedText);
    }

    public void clickContinueButton() {
        click(continueButton);
    }
}
