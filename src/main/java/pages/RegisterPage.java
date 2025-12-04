package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends BasePage {

    private By nameField = By.cssSelector("input[data-qa='signup-name']");
    private By emailRegisterField = By.cssSelector("input[data-qa='signup-email']");
    private By signupButton = By.cssSelector("button[data-qa='signup-button']");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public void typeName(String name) {
        type(nameField, name);
    }

    public void typeEmail(String email) {
        type(emailRegisterField, email);
    }

    public void clickSignup() {
        click(signupButton);
    }
}
