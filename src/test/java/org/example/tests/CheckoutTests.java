package org.example.tests;
import org.example.base.BaseTest;
import org.example.utils.ConfigReader;
import org.junit.Test;
import static org.junit.Assert.*;

public class CheckoutTests extends BaseTest {

    @Test
    public void testCompleteGuestCheckout() {
        // Add product to cart
        homePage.addFirstProductToCart();
        homePage.clickViewCart();

        // Proceed to checkout
        cartPage.clickProceedToCheckout();

        // As guest, register/login
        cartPage.clickRegisterLogin();

        // Login (or could create new account)
        loginPage.login(
                ConfigReader.getProperty("valid.email"),
                ConfigReader.getProperty("valid.password")
        );

        // Navigate back to cart
        homePage.navigateToCart();
        cartPage.clickProceedToCheckout();

        // Verify addresses
        assertTrue("Delivery address should be displayed",
                checkoutPage.getDeliveryAddress().contains("Address"));

        // Add comment and place order
        checkoutPage.enterComment("Please deliver before 5 PM");
        checkoutPage.clickPlaceOrder();

        // Enter payment details
        checkoutPage.enterPaymentDetails(
                "John Doe", "4111111111111111", "123", "12", "2025"
        );
        checkoutPage.clickPayAndConfirmOrder();

        // Verify order placed
        assertTrue("Order should be placed successfully",
                paymentPage.isOrderPlacedSuccessfully());
    }

    @Test
    public void testCheckoutAsLoggedInUser() {
        // Login first
        homePage.clickSignupLogin();
        loginPage.login(
                ConfigReader.getProperty("valid.email"),
                ConfigReader.getProperty("valid.password")
        );

        // Add product
        homePage.addFirstProductToCart();
        homePage.clickContinueShopping();

        // Add another product
        homePage.navigateToProducts();
        productsPage.addProductToCart(1);
        homePage.clickViewCart();

        // Verify cart has 2 items
        assertEquals("Cart should have 2 items", 2, cartPage.getCartItemCount());

        // Complete checkout
        cartPage.clickProceedToCheckout();
        checkoutPage.enterComment("Test order");
        checkoutPage.clickPlaceOrder();

        // Payment would be completed here
    }

    @Test
    public void testCartPersistenceAfterLogin() {
        // Add items as guest
        homePage.addFirstProductToCart();
        homePage.clickViewCart();
        int guestCartCount = cartPage.getCartItemCount();

        // Login
        homePage.clickSignupLogin();
        loginPage.login(
                ConfigReader.getProperty("valid.email"),
                ConfigReader.getProperty("valid.password")
        );

        // Navigate to cart
        homePage.navigateToCart();

        // Verify cart still has items
        assertEquals("Cart should persist items after login",
                guestCartCount, cartPage.getCartItemCount());
    }
}