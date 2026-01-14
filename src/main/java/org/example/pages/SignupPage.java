package org.example.pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class SignupPage extends BasePage {

    public SignupPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(css = "div.login-form h2")
    private WebElement enterAccountInfoText;

    @FindBy(id = "id_gender1")
    private WebElement titleMrRadio;

    @FindBy(id = "id_gender2")
    private WebElement titleMrsRadio;

    @FindBy(id = "name")
    private WebElement nameInput;

    @FindBy(id = "email")
    private WebElement emailInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(id = "days")
    private WebElement daysDropdown;

    @FindBy(id = "months")
    private WebElement monthsDropdown;

    @FindBy(id = "years")
    private WebElement yearsDropdown;

    @FindBy(id = "newsletter")
    private WebElement newsletterCheckbox;

    @FindBy(id = "optin")
    private WebElement specialOffersCheckbox;

    @FindBy(id = "first_name")
    private WebElement firstNameInput;

    @FindBy(id = "last_name")
    private WebElement lastNameInput;

    @FindBy(id = "company")
    private WebElement companyInput;

    @FindBy(id = "address1")
    private WebElement address1Input;

    @FindBy(id = "address2")
    private WebElement address2Input;

    @FindBy(id = "country")
    private WebElement countryDropdown;

    @FindBy(id = "state")
    private WebElement stateInput;

    @FindBy(id = "city")
    private WebElement cityInput;

    @FindBy(id = "zipcode")
    private WebElement zipcodeInput;

    @FindBy(id = "mobile_number")
    private WebElement mobileNumberInput;

    @FindBy(css = "button[data-qa='create-account']")
    private WebElement createAccountButton;

    @FindBy(css = "p[style='color: red;']")
    private WebElement emailExistError;

    // Action Methods
    public void selectTitle(String title) {
        if (title.equalsIgnoreCase("Mr")) {
            click(titleMrRadio);
        } else {
            click(titleMrsRadio);
        }
    }

    public void enterName(String name) {
        sendKeys(nameInput, name);
    }

    public void enterEmail(String email) {
        sendKeys(emailInput, email);
    }

    public void enterPassword(String password) {
        sendKeys(passwordInput, password);
    }

    public void selectDateOfBirth(String day, String month, String year) {
        Select daySelect = new Select(daysDropdown);
        daySelect.selectByValue(day);

        Select monthSelect = new Select(monthsDropdown);
        monthSelect.selectByValue(month);

        Select yearSelect = new Select(yearsDropdown);
        yearSelect.selectByValue(year);
    }

    public void checkNewsletter() {
        if (!newsletterCheckbox.isSelected()) {
            click(newsletterCheckbox);
        }
    }

    public void checkSpecialOffers() {
        if (!specialOffersCheckbox.isSelected()) {
            click(specialOffersCheckbox);
        }
    }

    public void enterFirstName(String firstName) {
        sendKeys(firstNameInput, firstName);
    }

    public void enterLastName(String lastName) {
        sendKeys(lastNameInput, lastName);
    }

    public void enterCompany(String company) {
        sendKeys(companyInput, company);
    }

    public void enterAddress(String address) {
        sendKeys(address1Input, address);
    }

    public void enterState(String state) {
        sendKeys(stateInput, state);
    }

    public void enterCity(String city) {
        sendKeys(cityInput, city);
    }

    public void enterZipcode(String zipcode) {
        sendKeys(zipcodeInput, zipcode);
    }

    public void enterMobileNumber(String mobileNumber) {
        sendKeys(mobileNumberInput, mobileNumber);
    }

    public void clickCreateAccount() {
        click(createAccountButton);
    }

    public void fillAccountInformation(
            String title, String password, String day,
            String month, String year, String firstName,
            String lastName, String company, String address,
            String state, String city, String zipcode,
            String mobileNumber) {

        selectTitle(title);
        enterPassword(password);
        selectDateOfBirth(day, month, year);
        enterFirstName(firstName);
        enterLastName(lastName);
        enterCompany(company);
        enterAddress(address);
        enterState(state);
        enterCity(city);
        enterZipcode(zipcode);
        enterMobileNumber(mobileNumber);
    }

    // Verification Methods
    public boolean isAccountInfoPageDisplayed() {
        return getText(enterAccountInfoText).contains("ENTER ACCOUNT INFORMATION");
    }

    public String getEmailExistError() {
        return getText(emailExistError);
    }
}