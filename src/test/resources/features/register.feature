# ============================================================
#  Feature: User Registration
#  Application: Parabank Banking Application
# ============================================================

@Register @Smoke @Regression
Feature: User Registration

  Background:
    Given User navigates to the Parabank Registration page

  @ValidRegistration
  Scenario: Successful user registration with valid details
    When User fills in the registration form with the following details:
      | firstName | lastName | address        | city     | state | zip   | phone      | ssn       | username    | password  |
      | John      | Tester   | 123 Test St    | TestCity | CA    | 12345 | 1234567890 | 123-45-67 | testuser123 | Test@1234 |
    And User clicks the Register button
    Then Registration should be successful
    And Success message should contain "Your account was created successfully"

  @EmptyForm
  Scenario: Registration with all empty fields
    When User clicks the Register button without filling any field
    Then First name validation error "First name is required." should be displayed
    And Last name validation error "Last name is required." should be displayed
    And Address validation error "Address is required." should be displayed
    And SSN validation error "Social Security Number is required." should be displayed
    And Username validation error "Username is required." should be displayed
    And Password validation error "Password is required." should be displayed

  @DuplicateUsername
  Scenario: Registration with an already existing username
    When User fills in the registration form with the following details:
      | firstName | lastName | address     | city     | state | zip   | phone      | ssn       | username | password  |
      | Jane      | Doe      | 456 Test Ave| TestCity | NY    | 54321 | 9876543210 | 987-65-43 | john     | Test@1234 |
    And User clicks the Register button
    Then An error message indicating username already exists should be displayed

  @PasswordMismatch
  Scenario: Registration with mismatched passwords
    When User fills registration with mismatched passwords
    Then Confirm password validation error "Passwords did not match." should be displayed
