package com.parabank.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * TransferFundsPage - Page Object for Transfer Funds page.
 */
public class TransferFundsPage extends BasePage {

    @FindBy(id = "amount")
    private WebElement amountField;

    @FindBy(id = "fromAccountId")
    private WebElement fromAccountDropdown;

    @FindBy(id = "toAccountId")
    private WebElement toAccountDropdown;

    @FindBy(xpath = "//input[@value='Transfer']")
    private WebElement transferButton;

    @FindBy(xpath = "//h1[@class='title']")
    private WebElement pageHeading;

    @FindBy(id = "showResult")
    private WebElement resultDiv;

    @FindBy(xpath = "//h1[text()='Transfer Complete!']")
    private WebElement successHeading;

    @FindBy(xpath = "//p[@class='error']")
    private WebElement errorMessage;

    @FindBy(id = "amountError")
    private WebElement amountError;

    // ── Actions ───────────────────────────────────────────────
    public void enterAmount(String amount) {
        type(amountField, amount);
    }

    public void selectFromAccount(String accountId) {
        selectByVisibleText(fromAccountDropdown, accountId);
    }

    public void selectToAccount(String accountId) {
        selectByVisibleText(toAccountDropdown, accountId);
    }

    public void clickTransfer() {
        click(transferButton);
    }

    public void transferFunds(String amount) {
        enterAmount(amount);
        clickTransfer();
    }

    // ── Verifications ─────────────────────────────────────────
    public boolean isPageDisplayed() {
        return getText(pageHeading).contains("Transfer Funds");
    }

    public boolean isTransferSuccessful() {
        return isDisplayed(successHeading);
    }

    public String getResultText() {
        return getText(resultDiv);
    }

    public boolean isErrorDisplayed() {
        return isDisplayed(errorMessage);
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }
}
