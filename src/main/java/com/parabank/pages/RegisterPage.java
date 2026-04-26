package com.parabank.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * RegisterPage - Page Object for Parabank User Registration page.
 */
public class RegisterPage extends BasePage {

    // ── Locators ─────────────────────────────────────────────
    @FindBy(id = "customer.firstName")
    private WebElement firstNameField;

    @FindBy(id = "customer.lastName")
    private WebElement lastNameField;

    @FindBy(id = "customer.address.street")
    private WebElement addressField;

    @FindBy(id = "customer.address.city")
    private WebElement cityField;

    @FindBy(id = "customer.address.state")
    private WebElement stateField;

    @FindBy(id = "customer.address.zipCode")
    private WebElement zipCodeField;

    @FindBy(id = "customer.phoneNumber")
    private WebElement phoneField;

    @FindBy(id = "customer.ssn")
    private WebElement ssnField;

    @FindBy(id = "customer.username")
    private WebElement usernameField;

    @FindBy(id = "customer.password")
    private WebElement passwordField;

    @FindBy(id = "repeatedPassword")
    private WebElement confirmPasswordField;

    @FindBy(xpath = "//input[@value='Register']")
    private WebElement registerButton;

    @FindBy(xpath = "//h1[@class='title']")
    private WebElement pageHeading;

    @FindBy(xpath = "//p[contains(text(),'Your account was created successfully')]")
    private WebElement successMessage;

    @FindBy(id = "customer.firstName.errors")
    private WebElement firstNameError;

    @FindBy(id = "customer.lastName.errors")
    private WebElement lastNameError;

    @FindBy(id = "customer.address.street.errors")
    private WebElement addressError;

    @FindBy(id = "customer.username.errors")
    private WebElement usernameError;

    @FindBy(id = "customer.password.errors")
    private WebElement passwordError;

    @FindBy(id = "repeatedPassword.errors")
    private WebElement confirmPasswordError;

    @FindBy(id = "customer.ssn.errors")
    private WebElement ssnError;

    // ── Actions ───────────────────────────────────────────────
    public void navigateToRegisterPage() {
        navigateToBaseUrl();
        waitForUrl("index");
        // Click Register link on login panel
        driver.findElement(org.openqa.selenium.By.linkText("Register")).click();
    }

    public void enterFirstName(String firstName)         { type(firstNameField, firstName); }
    public void enterLastName(String lastName)           { type(lastNameField, lastName); }
    public void enterAddress(String address)             { type(addressField, address); }
    public void enterCity(String city)                   { type(cityField, city); }
    public void enterState(String state)                 { type(stateField, state); }
    public void enterZipCode(String zipCode)             { type(zipCodeField, zipCode); }
    public void enterPhone(String phone)                 { type(phoneField, phone); }
    public void enterSSN(String ssn)                     { type(ssnField, ssn); }
    public void enterUsername(String username)           { type(usernameField, username); }
    public void enterPassword(String password)           { type(passwordField, password); }
    public void enterConfirmPassword(String password)    { type(confirmPasswordField, password); }

    public void clickRegister() {
        click(registerButton);
    }

    public void fillRegistrationForm(String firstName, String lastName, String address,
                                      String city, String state, String zip,
                                      String phone, String ssn,
                                      String username, String password) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterAddress(address);
        enterCity(city);
        enterState(state);
        enterZipCode(zip);
        enterPhone(phone);
        enterSSN(ssn);
        enterUsername(username);
        enterPassword(password);
        enterConfirmPassword(password);
    }

    // ── Verifications ─────────────────────────────────────────
    public boolean isRegistrationPageDisplayed() {
        return getText(pageHeading).contains("Signing up is easy");
    }

    public boolean isRegistrationSuccessful() {
        return isDisplayed(successMessage);
    }

    public String getSuccessMessage() {
        return getText(successMessage);
    }

    public String getFirstNameError()       { return getText(firstNameError); }
    public String getLastNameError()        { return getText(lastNameError); }
    public String getAddressError()         { return getText(addressError); }
    public String getUsernameError()        { return getText(usernameError); }
    public String getPasswordError()        { return getText(passwordError); }
    public String getConfirmPasswordError() { return getText(confirmPasswordError); }
    public String getSSNError()             { return getText(ssnError); }

    public boolean isFirstNameErrorDisplayed()       { return isDisplayed(firstNameError); }
    public boolean isLastNameErrorDisplayed()        { return isDisplayed(lastNameError); }
    public boolean isUsernameErrorDisplayed()        { return isDisplayed(usernameError); }
    public boolean isPasswordErrorDisplayed()        { return isDisplayed(passwordError); }
}
