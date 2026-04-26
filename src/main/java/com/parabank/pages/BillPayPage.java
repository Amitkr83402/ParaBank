package com.parabank.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * BillPayPage - Page Object for Bill Payment page.
 */
public class BillPayPage extends BasePage {

    @FindBy(name = "payee.name")
    private WebElement payeeNameField;

    @FindBy(name = "payee.address.street")
    private WebElement payeeAddressField;

    @FindBy(name = "payee.address.city")
    private WebElement payeeCityField;

    @FindBy(name = "payee.address.state")
    private WebElement payeeStateField;

    @FindBy(name = "payee.address.zipCode")
    private WebElement payeeZipField;

    @FindBy(name = "payee.phoneNumber")
    private WebElement payeePhoneField;

    @FindBy(name = "payee.accountNumber")
    private WebElement payeeAccountField;

    @FindBy(name = "verifyAccount")
    private WebElement verifyAccountField;

    @FindBy(name = "amount")
    private WebElement amountField;

    @FindBy(id = "fromAccountId")
    private WebElement fromAccountDropdown;

    @FindBy(xpath = "//input[@value='Send Payment']")
    private WebElement sendPaymentButton;

    @FindBy(xpath = "//h1[@class='title']")
    private WebElement pageHeading;

    @FindBy(xpath = "//h1[text()='Bill Payment Complete']")
    private WebElement successHeading;

    @FindBy(xpath = "//p[@class='error']")
    private WebElement errorMessage;

    // ── Actions ───────────────────────────────────────────────
    public void enterPayeeName(String name)         { type(payeeNameField, name); }
    public void enterAddress(String address)         { type(payeeAddressField, address); }
    public void enterCity(String city)               { type(payeeCityField, city); }
    public void enterState(String state)             { type(payeeStateField, state); }
    public void enterZipCode(String zip)             { type(payeeZipField, zip); }
    public void enterPhone(String phone)             { type(payeePhoneField, phone); }
    public void enterAccountNumber(String account)   { type(payeeAccountField, account); }
    public void enterVerifyAccount(String account)   { type(verifyAccountField, account); }
    public void enterAmount(String amount)           { type(amountField, amount); }

    public void selectFromAccount(String accountId) {
        selectByVisibleText(fromAccountDropdown, accountId);
    }

    public void clickSendPayment() {
        click(sendPaymentButton);
    }

    public void fillBillPayForm(String name, String address, String city, String state,
                                 String zip, String phone, String account, String amount) {
        enterPayeeName(name);
        enterAddress(address);
        enterCity(city);
        enterState(state);
        enterZipCode(zip);
        enterPhone(phone);
        enterAccountNumber(account);
        enterVerifyAccount(account);
        enterAmount(amount);
    }

    // ── Verifications ─────────────────────────────────────────
    public boolean isPageDisplayed() {
        return getText(pageHeading).contains("Bill Payment Service");
    }

    public boolean isPaymentSuccessful() {
        return isDisplayed(successHeading);
    }

    public boolean isErrorDisplayed() {
        return isDisplayed(errorMessage);
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }
}
