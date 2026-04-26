# ============================================================
#  Feature: User Login
#  Application: Parabank Banking Application
#  Author: QA Automation Team
# ============================================================

@Login @Smoke @Regression
Feature: User Login

  Background:
    Given User navigates to the Parabank login page

  @ValidLogin
  Scenario: Successful login with valid credentials
    When User enters username "john" and password "demo"
    And User clicks the Login button
    Then User should be redirected to the Accounts Overview page
    And Logout link should be visible

  @InvalidLogin
  Scenario Outline: Login with invalid credentials
    When User enters username "<username>" and password "<password>"
    And User clicks the Login button
    Then An error message "<errorMessage>" should be displayed

    Examples:
      | username      | password    | errorMessage                                           |
      | wronguser     | demo        | The username and password could not be verified.       |
      | john          | wrongpass   | The username and password could not be verified.       |
      | invaliduser   | invalidpass | The username and password could not be verified.       |

  @EmptyLogin
  Scenario: Login with empty username and password
    When User leaves username and password fields empty
    And User clicks the Login button
    Then An error message "Please enter a username and password." should be displayed

  @EmptyUsername
  Scenario: Login with empty username only
    When User enters username "" and password "demo"
    And User clicks the Login button
    Then An error message "Please enter a username and password." should be displayed

  @Logout
  Scenario: Successful logout after login
    When User enters username "john" and password "demo"
    And User clicks the Login button
    Then User should be redirected to the Accounts Overview page
    When User clicks the Logout link
    Then User should be redirected to the Login page
