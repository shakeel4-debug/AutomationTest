package org.example.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class CheckoutPage extends BasePage {

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(css = "div.modal-body ul li")
    private WebElement addressDetails;

    @FindBy(id = "address_delivery")
    private WebElement deliveryAddressSection;

    @FindBy(id = "address_invoice")
    private WebElement billingAddressSection;

    @FindBy(css = "textarea[name='message']")
    private WebElement commentTextArea;

    @FindBy(css = "a[href='/payment']")
    private WebElement placeOrderButton;

    @FindBy(css = "button[data-qa='purchase-button']")
    private WebElement purchaseButton;

    @FindBy(name = "name_on_card")
    private WebElement nameOnCardInput;

    @FindBy(name = "card_number")
    private WebElement cardNumberInput;

    @FindBy(name = "cvc")
    private WebElement cvcInput;

    @FindBy(name = "expiry_month")
    private WebElement expiryMonthInput;

    @FindBy(name = "expiry_year")
    private WebElement expiryYearInput;

    public void enterComment(String comment) {
        sendKeys(commentTextArea, comment);
    }

    public void clickPlaceOrder() {
        click(placeOrderButton);
    }

    public void enterPaymentDetails(String nameOnCard, String cardNumber,
                                    String cvc, String expiryMonth, String expiryYear) {
        sendKeys(nameOnCardInput, nameOnCard);
        sendKeys(cardNumberInput, cardNumber);
        sendKeys(cvcInput, cvc);
        sendKeys(expiryMonthInput, expiryMonth);
        sendKeys(expiryYearInput, expiryYear);
    }

    public void clickPayAndConfirmOrder() {
        click(purchaseButton);
    }

    public String getDeliveryAddress() {
        return getText(deliveryAddressSection);
    }

    public String getBillingAddress() {
        return getText(billingAddressSection);
    }
}