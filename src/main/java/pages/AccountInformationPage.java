package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class AccountInformationPage extends BasePage {

    // Title (radio buttons)
    private By titleMr = By.id("id_gender1");
    private By titleMrs = By.id("id_gender2");

    // Account Info
    private By passwordField = By.cssSelector("input[data-qa='password']");
    private By daysSelect = By.cssSelector("select[data-qa='days']");
    private By monthsSelect = By.cssSelector("select[data-qa='months']");
    private By yearsSelect = By.cssSelector("select[data-qa='years']");

    // Checkboxy
    private By newsletterCheckbox = By.cssSelector("#newsletter");
    private By offersCheckbox = By.cssSelector("#optin");

    // Address Info
    private By firstNameField = By.cssSelector("input[data-qa='first_name']");
    private By lastNameField = By.cssSelector("input[data-qa='last_name']");
    private By companyField = By.cssSelector("input[data-qa='company']");
    private By mainAddressField = By.cssSelector("input[data-qa='address']");
    private By secondAddressField = By.cssSelector("input[data-qa='address2']");
    private By countrySelect = By.cssSelector("select[data-qa='country']");
    private By stateField = By.cssSelector("input[data-qa='state']");
    private By cityField = By.cssSelector("input[data-qa='city']");
    private By zipcodeField = By.cssSelector("input[data-qa='zipcode']");
    private By mobileField = By.cssSelector("input[data-qa='mobile_number']");

    // Button
    private By createAccountButton = By.cssSelector("button[data-qa='create-account']");

    public AccountInformationPage(WebDriver driver) {
        super(driver);
    }

    public void selectTitleMr() {
        click(titleMr);
    }

    public void typePassword(String password) {
        type(passwordField, password);
    }

    public void selectBirthDate(int day, int month, int year) {

        new Select(driver.findElement(daysSelect))
                .selectByValue(String.valueOf(day));

        new Select(driver.findElement(monthsSelect))
                .selectByIndex(month - 1);

        new Select(driver.findElement(yearsSelect))
                .selectByValue(String.valueOf(year));
    }

    public void subscribeNewsletter() {
        click(newsletterCheckbox);
    }

    public void subscribeOffers() {
        click(offersCheckbox);
    }

    public void fillAddressInfo(String firstName, String lastName, String address, String country,
                                String state, String city, String zipcode, String mobile) {

        type(firstNameField, firstName);
        type(lastNameField, lastName);
        type(mainAddressField, address);
        type(stateField, state);
        type(cityField, city);
        type(zipcodeField, zipcode);
        type(mobileField, mobile);

        new Select(driver.findElement(countrySelect)).selectByVisibleText(country);
    }

    public void clickCreateAccount() {
        click(createAccountButton);
    }
}
