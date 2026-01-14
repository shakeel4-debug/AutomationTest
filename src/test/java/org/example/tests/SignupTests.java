package org.example.tests;


import org.example.base.BaseTest;
import org.example.utils.ConfigReader;
import org.junit.Test;
import java.util.Random;
import static org.junit.Assert.*;

public class SignupTests extends BaseTest {

    private String generateRandomEmail() {
        Random rand = new Random();
        return "testuser" + rand.nextInt(10000) + "@example.com";
    }

    @Test
    public void testNewUserRegistration() {
        // Navigate to signup page
        homePage.clickSignupLogin();


        // Enter signup details
        String randomEmail = generateRandomEmail();
        loginPage.signup("John Doe", randomEmail);

        // Verify account information page
        assertTrue("Should be on account info page",
                signupPage.isAccountInfoPageDisplayed());

        // Fill account details
        signupPage.fillAccountInformation(
                "Mr", "Password@123", "10", "March", "1990",
                "John", "Doe", "ABC Company", "123 Main St",
                "California", "Los Angeles", "90001", "1234567890"
        );

        // Check newsletter
        signupPage.checkNewsletter();
        signupPage.checkSpecialOffers();

        // Create account
        signupPage.clickCreateAccount();

        // Verify account created (you would navigate to success page)
        // This depends on the actual website flow
    }

    @Test
    public void testRegistrationWithExistingEmail() {
        // Navigate to signup page
        homePage.clickSignupLogin();

        // Try to signup with existing email
        loginPage.signup("Jane Doe", ConfigReader.getProperty("valid.email"));

        // Verify error message
        assertEquals("Should show email already exists error",
                "Email Address already exist!",
                signupPage.getEmailExistError());
    }
}