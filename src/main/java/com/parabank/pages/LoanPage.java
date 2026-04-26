package com.parabank.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * LoanPage - Page Object for Request Loan page.
 */
public class LoanPage extends BasePage {

    @FindBy(id = "amount")
    private WebElement loanAmountField;

    @FindBy(id = "downPayment")
    private WebElement downPaymentField;

    @FindBy(id = "fromAccountId")
    private WebElement fromAccountDropdown;

    @FindBy(xpath = "//input[@value='Apply Now']")
    private WebElement applyNowButton;

    @FindBy(xpath = "//h1[@class='title']")
    private WebElement pageHeading;

    @FindBy(id = "loanStatus")
    private WebElement loanStatus;

    @FindBy(id = "newAccountId")
    private WebElement newLoanAccountId;

    @FindBy(xpath = "//p[@class='error']")
    private WebElement errorMessage;

    @FindBy(xpath = "//table[@id='loanRequestResults']")
    private WebElement loanResultsTable;

    // ── Actions ───────────────────────────────────────────────
    public void enterLoanAmount(String amount) {
        type(loanAmountField, amount);
    }

    public void enterDownPayment(String downPayment) {
        type(downPaymentField, downPayment);
    }

    public void selectFromAccount(String accountId) {
        selectByVisibleText(fromAccountDropdown, accountId);
    }

    public void clickApplyNow() {
        click(applyNowButton);
    }

    public void applyForLoan(String loanAmount, String downPayment) {
        enterLoanAmount(loanAmount);
        enterDownPayment(downPayment);
        clickApplyNow();
    }

    // ── Verifications ─────────────────────────────────────────
    public boolean isPageDisplayed() {
        return getText(pageHeading).contains("Apply for a Loan");
    }

    public String getLoanStatus() {
        return getText(loanStatus);
    }

    public boolean isLoanApproved() {
        return getLoanStatus().equalsIgnoreCase("Approved");
    }

    public boolean isLoanDenied() {
        return getLoanStatus().equalsIgnoreCase("Denied");
    }

    public String getNewLoanAccountId() {
        return getText(newLoanAccountId);
    }

    public boolean isResultTableDisplayed() {
        return isDisplayed(loanResultsTable);
    }

    public boolean isErrorDisplayed() {
        return isDisplayed(errorMessage);
    }
}
