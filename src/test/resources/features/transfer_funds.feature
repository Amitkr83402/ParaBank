# ============================================================
#  Feature: Transfer Funds Between Accounts
#  Application: Parabank Banking Application
# ============================================================

@TransferFunds @Regression
Feature: Transfer Funds Between Accounts

  Background:
    Given User is logged into Parabank with username "john" and password "demo"
    And User navigates to the Transfer Funds page

  @ValidTransfer
  Scenario: Successfully transfer funds between accounts
    When User enters transfer amount "100"
    And User clicks the Transfer button
    Then Transfer should be completed successfully
    And Transfer Complete message should be displayed

  @LargeTransfer
  Scenario: Transfer a large amount between accounts
    When User enters transfer amount "500"
    And User clicks the Transfer button
    Then Transfer should be completed successfully

  @ZeroTransfer
  Scenario: Attempt to transfer zero amount
    When User enters transfer amount "0"
    And User clicks the Transfer button
    Then An error message should be displayed for invalid amount

  @InvalidTransfer
  Scenario Outline: Transfer with various invalid amounts
    When User enters transfer amount "<amount>"
    And User clicks the Transfer button
    Then An appropriate error should be shown for amount "<amount>"

    Examples:
      | amount  |
      | 0       |
      | -100    |
      | abc     |
