package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    private By mainBanner = By.xpath("//img[@alt='Website for automation practice']");
    private By signupLoginButton = By.xpath("//a[normalize-space()='Signup / Login']");
    private By websiteLogo = By.xpath("//img[contains(@alt, 'Website')]");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public boolean isHomePageVisible() {
        return isDisplayed(mainBanner);
    }

    public void clickSignupLogin() {
        click(signupLoginButton);
    }

}

