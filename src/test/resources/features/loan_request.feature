# ============================================================
#  Feature: Loan Request
#  Application: Parabank Banking Application
# ============================================================

@LoanRequest @Regression
Feature: Request a Loan

  Background:
    Given User is logged into Parabank with username "john" and password "demo"
    And User navigates to the Request Loan page

  @LoanApproved
  Scenario: Apply for a loan with valid amount and down payment
    When User enters loan amount "1000"
    And User enters down payment "100"
    And User clicks Apply Now button
    Then Loan application result should be displayed
    And Loan status should be "Approved"
    And A new loan account number should be created

  @LoanDenied
  Scenario: Apply for loan with very high amount
    When User enters loan amount "1000000"
    And User enters down payment "100"
    And User clicks Apply Now button
    Then Loan application result should be displayed
    And Loan status should be "Denied"

  @LoanScenarioOutline
  Scenario Outline: Apply for loans with different amounts
    When User enters loan amount "<loanAmount>"
    And User enters down payment "<downPayment>"
    And User clicks Apply Now button
    Then Loan application result should be displayed

    Examples:
      | loanAmount | downPayment |
      | 500        | 50          |
      | 2000       | 200         |
      | 5000       | 500         |
