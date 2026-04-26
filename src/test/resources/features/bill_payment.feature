# ============================================================
#  Feature: Bill Payment
#  Application: Parabank Banking Application
# ============================================================

@BillPay @Regression
Feature: Bill Payment Service

  Background:
    Given User is logged into Parabank with username "john" and password "demo"
    And User navigates to the Bill Pay page

  @ValidBillPay
  Scenario: Successfully pay a bill with valid payee details
    When User fills in the bill payment form with the following details:
      | payeeName | address       | city     | state | zip   | phone      | account   | amount |
      | Test Corp | 100 Payee St  | PayCity  | CA    | 90001 | 5551234567 | 123456789 | 150    |
    And User clicks the Send Payment button
    Then Bill payment should be completed successfully
    And Bill Payment Complete message should be displayed

  @EmptyBillPay
  Scenario: Bill payment with empty payee name
    When User submits the bill pay form without payee name
    Then Payee name validation error should be displayed

  @BillPayScenarioOutline
  Scenario Outline: Pay bills to multiple payees
    When User fills in the bill payment form with the following details:
      | payeeName   | address      | city    | state | zip   | phone      | account   | amount   |
      | <payeeName> | <address>    | <city>  | <state>| <zip> | <phone>    | <account> | <amount> |
    And User clicks the Send Payment button
    Then Bill payment should be completed successfully

    Examples:
      | payeeName   | address        | city      | state | zip   | phone      | account   | amount |
      | Utility Co  | 200 Util Ave   | UtilCity  | TX    | 73301 | 4441234567 | 111111111 | 75     |
      | Internet Co | 300 Net Blvd   | NetCity   | FL    | 33101 | 3331234567 | 222222222 | 50     |
