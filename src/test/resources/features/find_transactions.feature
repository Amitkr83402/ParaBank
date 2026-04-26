# ============================================================
#  Feature: Find Transactions
#  Application: Parabank Banking Application
# ============================================================

@Transactions @Regression
Feature: Find Transactions

  Background:
    Given User is logged into Parabank with username "john" and password "demo"
    And User navigates to the Find Transactions page

  @FindByAmount
  Scenario: Find transactions by amount
    When User selects an account from the dropdown
    And User searches for transactions with amount "100"
    Then Transaction results should be displayed

  @FindByDateRange
  Scenario: Find transactions by date range
    When User selects an account from the dropdown
    And User searches for transactions between "01-01-2024" and "12-31-2024"
    Then Transaction results should be displayed or no results message shown

  @FindByID
  Scenario: Find transaction by transaction ID
    When User selects an account from the dropdown
    And User searches for transaction with ID "12345"
    Then Either transaction results or no results should be displayed

  @TransactionPageDisplay
  Scenario: Verify Find Transactions page loads correctly
    Then The Find Transactions page should be displayed correctly
    And Account dropdown should be available
