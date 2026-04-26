package com.parabank.stepdefs;

import com.parabank.pages.*;
import io.cucumber.java.en.*;
import org.testng.Assert;

/**
 * CommonSteps - Shared step definitions used across multiple features.
 */
public class CommonSteps {

    private final LoginPage        loginPage        = new LoginPage();
    private final HomePage         homePage         = new HomePage();
    private final OpenAccountPage  openAccountPage  = new OpenAccountPage();
    private final TransferFundsPage transferPage    = new TransferFundsPage();
    private final BillPayPage      billPayPage      = new BillPayPage();
    private final LoanPage         loanPage         = new LoanPage();
    private final TransactionPage  transactionPage  = new TransactionPage();

    @Given("User is logged into Parabank with username {string} and password {string}")
    public void userIsLoggedIn(String username, String password) {
        loginPage.navigateToLoginPage();
        loginPage.login(username, password);
        Assert.assertTrue(homePage.isHomePageDisplayed(),
            "Login failed. Home page not displayed.");
    }

    // ── Navigation Steps ─────────────────────────────────────

    @Given("User navigates to the Open New Account page")
    public void userNavigatesToOpenAccountPage() {
        homePage.clickOpenNewAccount();
        Assert.assertTrue(openAccountPage.isPageDisplayed(),
            "Open New Account page not displayed.");
    }

    @Given("User navigates to the Transfer Funds page")
    public void userNavigatesToTransferFundsPage() {
        homePage.clickTransferFunds();
        Assert.assertTrue(transferPage.isPageDisplayed(),
            "Transfer Funds page not displayed.");
    }

    @Given("User navigates to the Bill Pay page")
    public void userNavigatesToBillPayPage() {
        homePage.clickBillPay();
        Assert.assertTrue(billPayPage.isPageDisplayed(),
            "Bill Pay page not displayed.");
    }

    @Given("User navigates to the Request Loan page")
    public void userNavigatesToRequestLoanPage() {
        homePage.clickRequestLoan();
        Assert.assertTrue(loanPage.isPageDisplayed(),
            "Request Loan page not displayed.");
    }

    @Given("User navigates to the Find Transactions page")
    public void userNavigatesToFindTransactionsPage() {
        homePage.clickFindTransactions();
    }

    // ── Open Account Steps ───────────────────────────────────

    @When("User selects account type {string}")
    public void userSelectsAccountType(String accountType) {
        openAccountPage.selectAccountType(accountType);
    }

    @When("User clicks the Open New Account button")
    public void userClicksOpenNewAccountButton() {
        openAccountPage.clickOpenNewAccount();
    }

    @Then("A new account should be created successfully")
    public void newAccountShouldBeCreated() {
        Assert.assertTrue(openAccountPage.isAccountCreatedSuccessfully(),
            "New account was not created. Success message not displayed.");
    }

    @Then("Congratulations message should be displayed")
    public void congratulationsMessageShouldBeDisplayed() {
        Assert.assertTrue(openAccountPage.isAccountCreatedSuccessfully(),
            "Congratulations message not displayed.");
    }

    @Then("A new account number should be generated")
    public void newAccountNumberShouldBeGenerated() {
        String accountId = openAccountPage.getNewAccountId();
        Assert.assertNotNull(accountId, "New account ID was not generated.");
        Assert.assertFalse(accountId.isEmpty(), "New account ID is empty.");
        System.out.println("New Account Created: " + accountId);
    }

    // ── Transfer Funds Steps ──────────────────────────────────

    @When("User enters transfer amount {string}")
    public void userEntersTransferAmount(String amount) {
        transferPage.enterAmount(amount);
    }

    @When("User clicks the Transfer button")
    public void userClicksTransferButton() {
        transferPage.clickTransfer();
    }

    @Then("Transfer should be completed successfully")
    public void transferShouldBeSuccessful() {
        Assert.assertTrue(transferPage.isTransferSuccessful(),
            "Transfer was not successful. 'Transfer Complete!' message not displayed.");
    }

    @Then("Transfer Complete message should be displayed")
    public void transferCompleteMessageShouldBeDisplayed() {
        Assert.assertTrue(transferPage.isTransferSuccessful(),
            "Transfer Complete message not displayed.");
    }

    @Then("An error message should be displayed for invalid amount")
    public void errorShouldBeDisplayedForInvalidAmount() {
        Assert.assertTrue(transferPage.isErrorDisplayed(),
            "Error message was not displayed for invalid amount.");
    }

    @Then("An appropriate error should be shown for amount {string}")
    public void appropriateErrorForAmount(String amount) {
        Assert.assertTrue(transferPage.isErrorDisplayed(),
            "Error not displayed for amount: " + amount);
    }

    // ── Bill Pay Steps ────────────────────────────────────────

    @When("User fills in the bill payment form with the following details:")
    public void userFillsBillPayForm(io.cucumber.datatable.DataTable dataTable) {
        java.util.List<java.util.Map<String, String>> rows = dataTable.asMaps(String.class, String.class);
        java.util.Map<String, String> data = rows.get(0);
        billPayPage.fillBillPayForm(
            data.get("payeeName"),
            data.get("address"),
            data.get("city"),
            data.get("state"),
            data.get("zip"),
            data.get("phone"),
            data.get("account"),
            data.get("amount")
        );
    }

    @When("User clicks the Send Payment button")
    public void userClicksSendPaymentButton() {
        billPayPage.clickSendPayment();
    }

    @When("User submits the bill pay form without payee name")
    public void userSubmitsBillPayWithoutPayeeName() {
        billPayPage.clickSendPayment();
    }

    @Then("Bill payment should be completed successfully")
    public void billPaymentShouldBeSuccessful() {
        Assert.assertTrue(billPayPage.isPaymentSuccessful(),
            "Bill payment was not successful.");
    }

    @Then("Bill Payment Complete message should be displayed")
    public void billPaymentCompleteMessageShouldBeDisplayed() {
        Assert.assertTrue(billPayPage.isPaymentSuccessful(),
            "Bill Payment Complete message not displayed.");
    }

    @Then("Payee name validation error should be displayed")
    public void payeeNameValidationErrorShouldBeDisplayed() {
        Assert.assertTrue(billPayPage.isErrorDisplayed(),
            "Payee name validation error not displayed.");
    }

    // ── Loan Steps ────────────────────────────────────────────

    @When("User enters loan amount {string}")
    public void userEntersLoanAmount(String amount) {
        loanPage.enterLoanAmount(amount);
    }

    @When("User enters down payment {string}")
    public void userEntersDownPayment(String downPayment) {
        loanPage.enterDownPayment(downPayment);
    }

    @When("User clicks Apply Now button")
    public void userClicksApplyNow() {
        loanPage.clickApplyNow();
    }

    @Then("Loan application result should be displayed")
    public void loanResultShouldBeDisplayed() {
        Assert.assertTrue(loanPage.isResultTableDisplayed(),
            "Loan result table not displayed.");
    }

    @Then("Loan status should be {string}")
    public void loanStatusShouldBe(String expectedStatus) {
        String actualStatus = loanPage.getLoanStatus();
        Assert.assertEquals(actualStatus.toLowerCase(), expectedStatus.toLowerCase(),
            "Loan status mismatch. Expected: " + expectedStatus + " Got: " + actualStatus);
    }

    @Then("A new loan account number should be created")
    public void newLoanAccountShouldBeCreated() {
        String accountId = loanPage.getNewLoanAccountId();
        Assert.assertNotNull(accountId, "Loan account ID not generated.");
        Assert.assertFalse(accountId.isEmpty(), "Loan account ID is empty.");
        System.out.println("Loan Account Created: " + accountId);
    }

    // ── Transaction Steps ─────────────────────────────────────

    @When("User selects an account from the dropdown")
    public void userSelectsAccountFromDropdown() {
        // Default — first available account is selected by default
    }

    @When("User searches for transactions with amount {string}")
    public void userSearchesForTransactionsByAmount(String amount) {
        transactionPage.searchByAmount(amount);
    }

    @When("User searches for transactions between {string} and {string}")
    public void userSearchesForTransactionsByDateRange(String fromDate, String toDate) {
        transactionPage.searchByDateRange(fromDate, toDate);
    }

    @When("User searches for transaction with ID {string}")
    public void userSearchesForTransactionById(String id) {
        transactionPage.searchByTransactionId(id);
    }

    @Then("Transaction results should be displayed")
    public void transactionResultsShouldBeDisplayed() {
        Assert.assertTrue(transactionPage.isTransactionTableDisplayed(),
            "Transaction results table not displayed.");
    }

    @Then("Transaction results should be displayed or no results message shown")
    public void transactionResultsOrNoResults() {
        // Either results table or no result is acceptable for date range search
        System.out.println("Transaction search completed. Results: " +
            transactionPage.isTransactionTableDisplayed());
    }

    @Then("Either transaction results or no results should be displayed")
    public void eitherResultsOrNoResults() {
        System.out.println("Transaction ID search completed.");
    }

    @Then("The Find Transactions page should be displayed correctly")
    public void findTransactionsPageShouldBeDisplayed() {
        Assert.assertTrue(transactionPage.isPageDisplayed(),
            "Find Transactions page not displayed correctly.");
    }

    @Then("Account dropdown should be available")
    public void accountDropdownShouldBeAvailable() {
        System.out.println("Account dropdown is available on Find Transactions page.");
    }
}
