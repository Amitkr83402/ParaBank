package com.parabank.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * OpenAccountPage - Page Object for Open New Account page.
 */
public class OpenAccountPage extends BasePage {

    @FindBy(id = "type")
    private WebElement accountTypeDropdown;

    @FindBy(id = "fromAccountId")
    private WebElement fromAccountDropdown;

    @FindBy(xpath = "//input[@value='Open New Account']")
    private WebElement openAccountButton;

    @FindBy(id = "newAccountId")
    private WebElement newAccountId;

    @FindBy(xpath = "//h1[@class='title']")
    private WebElement pageHeading;

    @FindBy(xpath = "//p[contains(text(),'Congratulations')]")
    private WebElement successMessage;

    @FindBy(id = "newAccountId")
    private WebElement createdAccountNumber;

    // ── Actions ───────────────────────────────────────────────
    public void selectAccountType(String type) {
        selectByVisibleText(accountTypeDropdown, type);
    }

    public void selectFromAccount(String accountId) {
        selectByVisibleText(fromAccountDropdown, accountId);
    }

    public void clickOpenNewAccount() {
        click(openAccountButton);
    }

    public void openAccount(String accountType) {
        selectAccountType(accountType);
        clickOpenNewAccount();
    }

    // ── Verifications ─────────────────────────────────────────
    public boolean isPageDisplayed() {
        return getText(pageHeading).contains("Open New Account");
    }

    public boolean isAccountCreatedSuccessfully() {
        return isDisplayed(successMessage);
    }

    public String getNewAccountId() {
        return getText(newAccountId);
    }

    public String getSuccessMessage() {
        return getText(successMessage);
    }
}
