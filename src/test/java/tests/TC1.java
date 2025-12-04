package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import utils.FakerUtils;

public class TC1 extends BaseTest {

    @Test
    public void registerNewUser() {

        //Signup Page
        String randomName = FakerUtils.randomFirstName();
        String randomSurname = FakerUtils.randomLastName();
        String randomEmail = FakerUtils.randomEmail();
        String randomPassword = FakerUtils.randomPassword();
        String randomMobile = FakerUtils.randomPhone();



        HomePage home = new HomePage(driver);
        home.clickSignupLogin();

        RegisterPage register = new RegisterPage(driver);
        register.typeName(randomName);
        register.typeEmail(randomEmail);
        register.clickSignup();

        //Account Information Page
        AccountInformationPage account = new AccountInformationPage(driver);
        account.selectTitleMr();
        account.typePassword(randomPassword);
        account.selectBirthDate(6, 10, 1999);
        account.subscribeNewsletter();
        account.subscribeOffers();
        account.fillAddressInfo(
                randomName,
                randomSurname,
                "ul. Testowa 5",
                "Canada",
                "Ontario",
                "Toronto",
                "12345",
                randomMobile
        );
        account.clickCreateAccount();

        //Account Created Page
        AccountCreatedPage created = new AccountCreatedPage(driver);
        Assert.assertTrue(created.isAccountCreatedVisible(),
                "Account Created message is NOT visible!");
        created.clickContinue();

        //Logged In Page
        LoggedInPage logged = new LoggedInPage(driver);
        Assert.assertTrue(logged.isLoggedIn(),
                "User is NOT logged in!");
        logged.clickDeleteAccount();

        //Delete Account
        DeleteAccountPage deleted = new DeleteAccountPage(driver);
        Assert.assertTrue(deleted.isAccountDeleted(),
                "Account Deleted message is NOT visible!");
        deleted.clickContinueButton();
    }
}
