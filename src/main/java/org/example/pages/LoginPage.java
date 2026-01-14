package org.example.pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(css = "input[data-qa='login-email']")
    private WebElement loginEmailInput;

    @FindBy(css = "input[data-qa='login-password']")
    private WebElement loginPasswordInput;

    @FindBy(css = "button[data-qa='login-button']")
    private WebElement loginButton;

    @FindBy(css = "input[data-qa='signup-name']")
    private WebElement signupNameInput;

    @FindBy(css = "input[data-qa='signup-email']")
    private WebElement signupEmailInput;

    @FindBy(css = "button[data-qa='signup-button']")
    private WebElement signupButton;

    @FindBy(css = "p[style='color: red;']")
    private WebElement errorMessage;

    @FindBy(css = "div.signup-form h2")
    private WebElement newUserSignupText;

    // Login Actions
    public void enterLoginEmail(String email) {
        sendKeys(loginEmailInput, email);
    }

    public void enterLoginPassword(String password) {
        sendKeys(loginPasswordInput, password);
    }

    public void clickLoginButton() {
        click(loginButton);
    }

    public void login(String email, String password) {
        enterLoginEmail(email);
        enterLoginPassword(password);
        clickLoginButton();
    }

    // Signup Actions
    public void enterSignupName(String name) {
        sendKeys(signupNameInput, name);
    }

    public void enterSignupEmail(String email) {
        sendKeys(signupEmailInput, email);
    }

    public void clickSignupButton() {
        click(signupButton);
    }

    public void signup(String name, String email) {
        enterSignupName(name);
        enterSignupEmail(email);
        clickSignupButton();
    }

    // Verification Methods
    public String getErrorMessage() {
        return getText(errorMessage);
    }

    public boolean isNewUserSignupVisible() {
        return isElementDisplayed(newUserSignupText);
    }
}