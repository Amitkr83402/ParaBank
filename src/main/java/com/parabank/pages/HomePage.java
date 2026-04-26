package com.parabank.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * HomePage - Page Object for Parabank Home/Dashboard page after login.
 */
public class HomePage extends BasePage {

    // ── Locators ─────────────────────────────────────────────
    @FindBy(xpath = "//h1[@class='title' and contains(text(),'Accounts Overview')]")
    private WebElement accountsOverviewHeading;

    @FindBy(xpath = "//a[text()='Log Out']")
    private WebElement logoutLink;

    @FindBy(linkText = "Open New Account")
    private WebElement openNewAccountLink;

    @FindBy(linkText = "Accounts Overview")
    private WebElement accountsOverviewLink;

    @FindBy(linkText = "Transfer Funds")
    private WebElement transferFundsLink;

    @FindBy(linkText = "Bill Pay")
    private WebElement billPayLink;

    @FindBy(linkText = "Find Transactions")
    private WebElement findTransactionsLink;

    @FindBy(linkText = "Update Contact Info")
    private WebElement updateContactInfoLink;

    @FindBy(linkText = "Request Loan")
    private WebElement requestLoanLink;

    @FindBy(xpath = "//p[@class='smallText' and contains(.,'Welcome')]")
    private WebElement welcomeMessage;

    @FindBy(xpath = "//div[@id='rightPanel']//h2")
    private WebElement rightPanelHeading;

    // ── Actions ───────────────────────────────────────────────
    public void clickLogout() {
        click(logoutLink);
    }

    public void clickOpenNewAccount() {
        click(openNewAccountLink);
    }

    public void clickAccountsOverview() {
        click(accountsOverviewLink);
    }

    public void clickTransferFunds() {
        click(transferFundsLink);
    }

    public void clickBillPay() {
        click(billPayLink);
    }

    public void clickFindTransactions() {
        click(findTransactionsLink);
    }

    public void clickRequestLoan() {
        click(requestLoanLink);
    }

    // ── Verifications ─────────────────────────────────────────
    public boolean isHomePageDisplayed() {
        return isDisplayed(accountsOverviewHeading) || isDisplayed(rightPanelHeading);
    }

    public boolean isLogoutLinkDisplayed() {
        return isDisplayed(logoutLink);
    }

    public String getWelcomeMessage() {
        return getText(welcomeMessage);
    }

    public String getRightPanelHeading() {
        return getText(rightPanelHeading);
    }
}
