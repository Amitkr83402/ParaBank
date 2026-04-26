package com.parabank.stepdefs;

import com.parabank.pages.HomePage;
import com.parabank.pages.LoginPage;
import io.cucumber.java.en.*;
import org.testng.Assert;

/**
 * LoginSteps - Step Definitions for Login feature.
 */
public class LoginSteps {

    private final LoginPage loginPage = new LoginPage();
    private final HomePage homePage   = new HomePage();

    @Given("User navigates to the Parabank login page")
    public void userNavigatesToLoginPage() {
        loginPage.navigateToLoginPage();
    }

    @When("User enters username {string} and password {string}")
    public void userEntersCredentials(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
    }

    @When("User leaves username and password fields empty")
    public void userLeavesFieldsEmpty() {
        // Fields are left empty intentionally
    }

    @When("User clicks the Login button")
    public void userClicksLoginButton() {
        loginPage.clickLoginButton();
    }

    @Then("User should be redirected to the Accounts Overview page")
    public void userIsRedirectedToHomePage() {
        Assert.assertTrue(homePage.isHomePageDisplayed(),
            "User was not redirected to the Accounts Overview page after login.");
    }

    @Then("Logout link should be visible")
    public void logoutLinkShouldBeVisible() {
        Assert.assertTrue(homePage.isLogoutLinkDisplayed(),
            "Logout link is not visible on the home page.");
    }

    @Then("An error message {string} should be displayed")
    public void anErrorMessageShouldBeDisplayed(String expectedError) {
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
            "Error message is not displayed on login page.");
        Assert.assertTrue(loginPage.getErrorMessage().contains(expectedError),
            "Expected error: '" + expectedError + "' but got: '" + loginPage.getErrorMessage() + "'");
    }

    @When("User clicks the Logout link")
    public void userClicksLogoutLink() {
        homePage.clickLogout();
    }

    @Then("User should be redirected to the Login page")
    public void userShouldBeRedirectedToLoginPage() {
        Assert.assertTrue(loginPage.isLoginPageDisplayed(),
            "User was not redirected to Login page after logout.");
    }
}
