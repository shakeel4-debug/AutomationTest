package org.example.pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    // Web Elements using Page Factory
    @FindBy(css = "a[href='/login']")
    private WebElement signupLoginLink;

    @FindBy(css = "a[href='/products']")
    private WebElement productsLink;

    @FindBy(css = "a[href='/view_cart']")
    private WebElement cartLink;

    @FindBy(css = "a[href='/logout']")
    private WebElement logoutLink;

    @FindBy(css = "li:nth-child(10) a")
    private WebElement loggedInAsText;

    @FindBy(css = ".features_items .col-sm-4:first-child .add-to-cart")
    private WebElement firstProductAddToCart;

    @FindBy(css = "button[data-dismiss='modal']")
    private WebElement continueShoppingButton;

    @FindBy(css = "a[href='/view_cart'] u")
    private WebElement viewCartButton;

    // Action Methods
    public void clickSignupLogin() {
        click(signupLoginLink);
    }

    public void navigateToProducts() {
        click(productsLink);
    }

    public void navigateToCart() {
        click(cartLink);
    }

    public void logout() {
        click(logoutLink);
    }

    public String getLoggedInText() {
        return getText(loggedInAsText);
    }

    public void addFirstProductToCart() {
        click(firstProductAddToCart);
    }

    public void clickContinueShopping() {
        click(continueShoppingButton);
    }

    public void clickViewCart() {
        click(viewCartButton);
    }

    public boolean isUserLoggedIn() {
        return isElementDisplayed(logoutLink);
    }
}