package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.HomePage;

public class SampleTest extends BaseTest {

    @Test
    public void openHomePage() {
        System.out.println("Tytuł strony: " + driver.getTitle());
    }

    public void openSignupPage() {
        HomePage homePage = new HomePage(driver);
        homePage.clickSignupLogin();
    }
}