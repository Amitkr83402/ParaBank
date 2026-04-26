package com.parabank.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * LoginPage - Page Object for Parabank Login Page.
 */
public class LoginPage extends BasePage {

    // ── Locators ─────────────────────────────────────────────
    @FindBy(name = "username")
    private WebElement usernameField;

    @FindBy(name = "password")
    private WebElement passwordField;

    @FindBy(xpath = "//input[@value='Log In']")
    private WebElement loginButton;

    @FindBy(xpath = "//p[@class='error']")
    private WebElement errorMessage;

    @FindBy(linkText = "Forgot login info?")
    private WebElement forgotLoginLink;

    @FindBy(linkText = "Register")
    private WebElement registerLink;

    @FindBy(xpath = "//h2[text()='Customer Login']")
    private WebElement loginPageHeading;

    // ── Actions ───────────────────────────────────────────────
    public void navigateToLoginPage() {
        navigateToBaseUrl();
    }

    public void enterUsername(String username) {
        type(usernameField, username);
    }

    public void enterPassword(String password) {
        type(passwordField, password);
    }

    public void clickLoginButton() {
        click(loginButton);
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }

    public void clickForgotLoginLink() {
        click(forgotLoginLink);
    }

    public void clickRegisterLink() {
        click(registerLink);
    }

    // ── Verifications ─────────────────────────────────────────
    public boolean isLoginPageDisplayed() {
        return isDisplayed(loginPageHeading);
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }

    public boolean isErrorMessageDisplayed() {
        return isDisplayed(errorMessage);
    }
}
