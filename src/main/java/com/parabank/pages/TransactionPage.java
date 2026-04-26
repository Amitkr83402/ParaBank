package com.parabank.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

/**
 * TransactionPage - Page Object for Find Transactions page.
 */
public class TransactionPage extends BasePage {

    @FindBy(id = "accountId")
    private WebElement accountDropdown;

    // Search by ID
    @FindBy(id = "transactionId")
    private WebElement transactionIdField;

    @FindBy(xpath = "//button[@ng-click='criteria.searchType=\"id\"']")
    private WebElement findByIdButton;

    // Search by Date
    @FindBy(id = "fromDate")
    private WebElement fromDateField;

    @FindBy(id = "toDate")
    private WebElement toDateField;

    @FindBy(xpath = "//button[@ng-click='criteria.searchType=\"date\"']")
    private WebElement findByDateButton;

    // Search by Amount
    @FindBy(id = "amount")
    private WebElement amountField;

    @FindBy(xpath = "//button[@ng-click='criteria.searchType=\"amount\"']")
    private WebElement findByAmountButton;

    @FindBy(xpath = "//h1[@class='title']")
    private WebElement pageHeading;

    @FindBy(xpath = "//table[@id='transactionTable']//tbody//tr")
    private List<WebElement> transactionRows;

    @FindBy(xpath = "//p[@class='error']")
    private WebElement errorMessage;

    @FindBy(xpath = "//table[@id='transactionTable']")
    private WebElement transactionTable;

    // ── Actions ───────────────────────────────────────────────
    public void selectAccount(String accountId) {
        selectByVisibleText(accountDropdown, accountId);
    }

    public void searchByAmount(String amount) {
        type(amountField, amount);
        click(findByAmountButton);
    }

    public void searchByDateRange(String fromDate, String toDate) {
        type(fromDateField, fromDate);
        type(toDateField, toDate);
        click(findByDateButton);
    }

    public void searchByTransactionId(String transactionId) {
        type(transactionIdField, transactionId);
        click(findByIdButton);
    }

    // ── Verifications ─────────────────────────────────────────
    public boolean isPageDisplayed() {
        return getText(pageHeading).contains("Find Transactions");
    }

    public boolean isTransactionTableDisplayed() {
        return isDisplayed(transactionTable);
    }

    public int getTransactionCount() {
        return transactionRows.size();
    }

    public boolean hasTransactions() {
        return !transactionRows.isEmpty();
    }

    public boolean isErrorDisplayed() {
        return isDisplayed(errorMessage);
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }
}
