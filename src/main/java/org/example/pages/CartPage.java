package org.example.pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;

public class CartPage extends BasePage {

    public CartPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(css = "table#cart_info_table tbody tr")
    private List<WebElement> cartItems;

    @FindBy(css = "a.check_out")
    private WebElement proceedToCheckoutButton;

    @FindBy(css = "a[href='/login'] u")
    private WebElement registerLoginButton;

    @FindBy(css = ".cart_quantity_delete")
    private List<WebElement> deleteButtons;

    @FindBy(css = "td.cart_total")
    private List<WebElement> itemTotals;

    @FindBy(id = "empty_cart")
    private WebElement emptyCartMessage;

    public void clickProceedToCheckout() {
        click(proceedToCheckoutButton);
    }

    public void clickRegisterLogin() {
        click(registerLoginButton);
    }

    public void removeItem(int index) {
        if (index < deleteButtons.size()) {
            click(deleteButtons.get(index));
        }
    }

    public int getCartItemCount() {
        return cartItems.size();
    }

    public double getTotalAmount() {
        double total = 0.0;
        for (WebElement itemTotal : itemTotals) {
            String text = getText(itemTotal).replace("Rs. ", "").trim();
            total += Double.parseDouble(text);
        }
        return total;
    }

    public boolean isCartEmpty() {
        return isElementDisplayed(emptyCartMessage);
    }
}