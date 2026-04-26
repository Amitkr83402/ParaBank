package com.parabank.stepdefs;

import com.parabank.pages.RegisterPage;
import io.cucumber.java.en.*;
import io.cucumber.datatable.DataTable;
import org.testng.Assert;

import java.util.List;
import java.util.Map;

/**
 * RegisterSteps - Step Definitions for Registration feature.
 */
public class RegisterSteps {

    private final RegisterPage registerPage = new RegisterPage();

    @Given("User navigates to the Parabank Registration page")
    public void userNavigatesToRegistrationPage() {
        registerPage.navigateToRegisterPage();
    }

    @When("User fills in the registration form with the following details:")
    public void userFillsRegistrationForm(DataTable dataTable) {
        List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);
        Map<String, String> data = rows.get(0);

        registerPage.fillRegistrationForm(
            data.get("firstName"),
            data.get("lastName"),
            data.get("address"),
            data.get("city"),
            data.get("state"),
            data.get("zip"),
            data.get("phone"),
            data.get("ssn"),
            data.get("username"),
            data.get("password")
        );
    }

    @When("User clicks the Register button")
    public void userClicksRegisterButton() {
        registerPage.clickRegister();
    }

    @When("User clicks the Register button without filling any field")
    public void userClicksRegisterWithoutFilling() {
        registerPage.clickRegister();
    }

    @When("User fills registration with mismatched passwords")
    public void userFillsWithMismatchedPasswords() {
        registerPage.enterFirstName("Test");
        registerPage.enterLastName("User");
        registerPage.enterAddress("123 Test St");
        registerPage.enterCity("TestCity");
        registerPage.enterState("CA");
        registerPage.enterZipCode("12345");
        registerPage.enterSSN("123-45-67");
        registerPage.enterUsername("mismatchuser" + System.currentTimeMillis());
        registerPage.enterPassword("Password1");
        registerPage.enterConfirmPassword("Password2");
        registerPage.clickRegister();
    }

    @Then("Registration should be successful")
    public void registrationShouldBeSuccessful() {
        Assert.assertTrue(registerPage.isRegistrationSuccessful(),
            "Registration was not successful.");
    }

    @Then("Success message should contain {string}")
    public void successMessageShouldContain(String expectedMessage) {
        Assert.assertTrue(registerPage.getSuccessMessage().contains(expectedMessage),
            "Success message mismatch. Got: " + registerPage.getSuccessMessage());
    }

    @Then("First name validation error {string} should be displayed")
    public void firstNameErrorShouldBeDisplayed(String error) {
        Assert.assertTrue(registerPage.isFirstNameErrorDisplayed(),
            "First name error not displayed.");
        Assert.assertEquals(registerPage.getFirstNameError(), error);
    }

    @Then("Last name validation error {string} should be displayed")
    public void lastNameErrorShouldBeDisplayed(String error) {
        Assert.assertTrue(registerPage.isLastNameErrorDisplayed(),
            "Last name error not displayed.");
        Assert.assertEquals(registerPage.getLastNameError(), error);
    }

    @Then("Address validation error {string} should be displayed")
    public void addressErrorShouldBeDisplayed(String error) {
        Assert.assertEquals(registerPage.getAddressError(), error);
    }

    @Then("SSN validation error {string} should be displayed")
    public void ssnErrorShouldBeDisplayed(String error) {
        Assert.assertEquals(registerPage.getSSNError(), error);
    }

    @Then("Username validation error {string} should be displayed")
    public void usernameErrorShouldBeDisplayed(String error) {
        Assert.assertTrue(registerPage.isUsernameErrorDisplayed());
        Assert.assertEquals(registerPage.getUsernameError(), error);
    }

    @Then("Password validation error {string} should be displayed")
    public void passwordErrorShouldBeDisplayed(String error) {
        Assert.assertTrue(registerPage.isPasswordErrorDisplayed());
        Assert.assertEquals(registerPage.getPasswordError(), error);
    }

    @Then("Confirm password validation error {string} should be displayed")
    public void confirmPasswordErrorShouldBeDisplayed(String error) {
        Assert.assertEquals(registerPage.getConfirmPasswordError(), error);
    }

    @Then("An error message indicating username already exists should be displayed")
    public void usernameAlreadyExistsErrorShouldBeDisplayed() {
        // Parabank shows an error on the page when username already exists
        Assert.assertFalse(registerPage.isRegistrationSuccessful(),
            "Registration should have failed for duplicate username.");
    }
}
