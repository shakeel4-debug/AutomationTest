package org.example.pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PaymentPage extends BasePage {

    public PaymentPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(css = "h2[data-qa='order-placed']")
    private WebElement orderPlacedMessage;

    @FindBy(css = "a[data-qa='continue-button']")
    private WebElement continueButton;

    @FindBy(css = "p[data-qa='order-placed-message']")
    private WebElement orderDetailsMessage;

    @FindBy(css = "a[href='/download_invoice']")
    private WebElement downloadInvoiceButton;

    public String getOrderConfirmationMessage() {
        return getText(orderPlacedMessage);
    }

    public void clickContinue() {
        click(continueButton);
    }

    public void downloadInvoice() {
        click(downloadInvoiceButton);
    }

    public boolean isOrderPlacedSuccessfully() {
        return getText(orderPlacedMessage).contains("ORDER PLACED!");
    }
}