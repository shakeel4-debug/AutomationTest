package org.example.tests;


import org.example.base.BaseTest;
import org.example.utils.ConfigReader;
import org.junit.Test;
import static org.junit.Assert.*;

public class LoginTests extends BaseTest {

    @Test
    public void testSuccessfulLogin() {
        // Navigate to login page
        homePage.clickSignupLogin();

        // Perform login
        loginPage.login(
                ConfigReader.getProperty("valid.email"),
                ConfigReader.getProperty("valid.password")
        );

        // Verify login success
        assertTrue("User should be logged in", homePage.isUserLoggedIn());
        assertTrue("Logged in text should contain username",
                homePage.getLoggedInText().contains("Logged in"));
    }

    @Test
    public void testLoginWithInvalidCredentials() {
        // Navigate to login page
        homePage.clickSignupLogin();

        // Attempt login with invalid credentials
        loginPage.login("invalid@example.com", "wrongpassword");

        // Verify error message
        assertEquals("Error message should match",
                "Your email or password is incorrect!",
                loginPage.getErrorMessage());
    }

    @Test
    public void testLogout() {
        // Login first
        homePage.clickSignupLogin();
        loginPage.login(
                ConfigReader.getProperty("valid.email"),
                ConfigReader.getProperty("valid.password")
        );

        // Logout
        homePage.logout();

        // Verify logout successful
        homePage.clickSignupLogin();
        assertTrue("Should show login form", loginPage.isNewUserSignupVisible());
    }
}