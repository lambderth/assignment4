Feature: Salesforce Account Management - Core Test Cases
  As a Salesforce user
  I want to manage account records
  So that I can maintain customer information

  Background:
    Given I am on the Salesforce login page
    When I login with valid credentials
    Then I should be successfully logged in
    And I should navigate to the Accounts tab

  @core @account-creation
  Scenario: Create a new account record
    Given I am on the Accounts page
    When I click the "New" button
    And I fill in the account form with the following details:
      | Field        | Value                    |
      | Account Name | Test Account Automation   |
      | Phone        | +1-555-123-4567          |
      | Website      | www.testaccount.com      |
    And I click the "Save" button
    Then I should be redirected to the account details page
    And I should see "Test Account Automation" in the account details header
    And the account should be created successfully

  @core @account-editing
  Scenario: Edit a record and confirm related records are handled correctly
    Given I have created an account with name "Test Account for Edit"
    When I click on the account name "Test Account for Edit" in the accounts list
    And I click the "Edit" button from the details page dropdown
    And I update the account information:
      | Field        | New Value                    |
      | Phone        | +1-555-999-8888              |
      | Website      | www.updatedtest.com          |
    And I click the "Save" button
    Then I should be redirected to the account details page
    And I should see "Test Account for Edit" in the account details header
    And the account should be updated successfully
    And any related records should be preserved

  @core @account-deletion
  Scenario: Delete a record and confirm related records are handled correctly
    Given I have created an account with name "Test Account for Delete"
    When I click on the account name "Test Account for Delete" in the accounts list
    And I click the "Delete" button from the details page dropdown
    And I confirm the deletion
    And I should see the delete confirmation message

  @core @account-validation
  Scenario: Validate the results against expected data
    Given I am on the Accounts page
    When I click the "New" button
    And I fill in the account form with the following details:
      | Field        | Value                    |
      | Account Name | Validation Test Account  |
      | Phone        | +1-555-111-2222         |
      | Website      | www.validationtest.com   |
    And I click the "Save" button
    Then I should be redirected to the account details page
    And I should see "Validation Test Account" in the account details header
    And the account should be created successfully
    And the account data should match the expected values:
      | Field        | Expected Value            |
      | Account Name | Validation Test Account  |
      | Phone        | +1-555-111-2222         |
      | Website      | www.validationtest.com   |
