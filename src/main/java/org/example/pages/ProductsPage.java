package org.example.pages;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;

public class ProductsPage extends BasePage {

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(css = ".features_items .col-sm-4")
    private List<WebElement> productItems;

    @FindBy(css = ".features_items .col-sm-4:first-child .add-to-cart")
    private WebElement firstProductAddToCart;

    @FindBy(css = "a[href='/product_details/1']")
    private WebElement viewProductButton;

    @FindBy(id = "search_product")
    private WebElement searchInput;

    @FindBy(id = "submit_search")
    private WebElement searchButton;

    @FindBy(css = ".productinfo p")
    private List<WebElement> productNames;

    public void addProductToCart(int productIndex) {
        if (productIndex < productItems.size()) {
            WebElement addToCartButton = productItems.get(productIndex)
                    .findElement(By.cssSelector(".add-to-cart"));
            click(addToCartButton);
        }
    }

    public void addProductByName(String productName) {
        for (int i = 0; i < productNames.size(); i++) {
            if (productNames.get(i).getText().equalsIgnoreCase(productName)) {
                addProductToCart(i);
                break;
            }
        }
    }

    public void searchProduct(String productName) {
        sendKeys(searchInput, productName);
        click(searchButton);
    }

    public int getProductCount() {
        return productItems.size();
    }

    public void clickViewProduct() {
        click(viewProductButton);
    }
}