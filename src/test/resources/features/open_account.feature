# ============================================================
#  Feature: Open New Bank Account
#  Application: Parabank Banking Application
# ============================================================

@OpenAccount @Regression
Feature: Open New Bank Account

  Background:
    Given User is logged into Parabank with username "john" and password "demo"
    And User navigates to the Open New Account page

  @OpenSavings
  Scenario: Open a new Savings account successfully
    When User selects account type "SAVINGS"
    And User clicks the Open New Account button
    Then A new account should be created successfully
    And Congratulations message should be displayed
    And A new account number should be generated

  @OpenChecking
  Scenario: Open a new Checking account successfully
    When User selects account type "CHECKING"
    And User clicks the Open New Account button
    Then A new account should be created successfully
    And Congratulations message should be displayed
    And A new account number should be generated

  @MultipleAccounts
  Scenario Outline: Open multiple account types
    When User selects account type "<accountType>"
    And User clicks the Open New Account button
    Then A new account should be created successfully

    Examples:
      | accountType |
      | CHECKING    |
      | SAVINGS     |
