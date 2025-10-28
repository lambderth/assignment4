package com.automation.pages;

import com.automation.framework.base.BasePage;
import com.automation.framework.utils.LightningComboboxHelper;
import com.automation.model.Account;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

/**
 * Salesforce Accounts Page Object
 * Handles all account-related operations
 */
public class SalesforceAccountsPage extends BasePage {
    
    // New Account Button
    @FindBy(xpath = "//div[@title='New']")
    private WebElement newAccountButton;
    
    // Account List View
    @FindBy(xpath = "//div[@class='slds-table_header-fixed_container slds-scrollable_x']")
    private WebElement accountsTable;
    
    // Account Name field - Lightning input component
    @FindBy(xpath = "//lightning-input//input[@name='Name']")
    private WebElement accountNameField;
    
    // Alternative Account Name locators
    @FindBy(xpath = "//input[@name='Name']")
    private WebElement accountNameFieldAlt1;
    
    // Account Number field - Lightning input component
    @FindBy(xpath = "//lightning-input//input[@name='AccountNumber']")
    private WebElement accountNumberField;
    
    // Alternative Account Number locators
    @FindBy(xpath = "//input[@name='AccountNumber']")
    private WebElement accountNumberFieldAlt1;
    
    // Phone field - Lightning input component
    @FindBy(xpath = "//lightning-input//input[@name='Phone']")
    private WebElement phoneField;
    
    // Alternative Phone locators
    @FindBy(xpath = "//input[@name='Phone']")
    private WebElement phoneFieldAlt1;
    
    // Website field - Lightning input component
    @FindBy(xpath = "//lightning-input//input[@name='Website']")
    private WebElement websiteField;
    
    // Alternative Website locators
    @FindBy(xpath = "//input[@name='Website']")
    private WebElement websiteFieldAlt1;
    
    // Industry combobox button (more generic locator)
    @FindBy(xpath = "//lightning-base-combobox//button[@aria-label='Industry']")
    private WebElement industryComboboxButton;
    
    // Type combobox button (more generic locator)
    @FindBy(xpath = "//lightning-base-combobox//button[@aria-label='Type']")
    private WebElement typeComboboxButton;
    
    // Billing Street field - Lightning textarea component
    @FindBy(xpath = "//lightning-textarea//textarea[@name='street']")
    private WebElement billingStreetField;
    
    // Alternative Billing Street locators
    @FindBy(xpath = "//textarea[@name='street']")
    private WebElement billingStreetFieldAlt1;
    
    @FindBy(xpath = "//lightning-textarea//textarea")
    private WebElement billingStreetFieldAlt2;
    
    // Billing City field - Lightning input component
    @FindBy(xpath = "//lightning-input[@field-name='BillingCity']//input")
    private WebElement billingCityField;
    
    // Alternative Billing City locators
    @FindBy(xpath = "//input[@name='BillingCity']")
    private WebElement billingCityFieldAlt1;
    
    // Billing State field - Lightning input component
    @FindBy(xpath = "//lightning-input[@field-name='BillingState']//input")
    private WebElement billingStateField;
    
    // Alternative Billing State locators
    @FindBy(xpath = "//input[@name='BillingState']")
    private WebElement billingStateFieldAlt1;
    
    // Billing Postal Code field - Lightning input component
    @FindBy(xpath = "//lightning-input[@field-name='BillingPostalCode']//input")
    private WebElement billingPostalCodeField;
    
    // Alternative Billing Postal Code locators
    @FindBy(xpath = "//input[@name='BillingPostalCode']")
    private WebElement billingPostalCodeFieldAlt1;
    
    // Billing Country field - Lightning input component
    @FindBy(xpath = "//lightning-input[@field-name='BillingCountry']//input")
    private WebElement billingCountryField;
    
    // Alternative Billing Country locators
    @FindBy(xpath = "//input[@name='BillingCountry']")
    private WebElement billingCountryFieldAlt1;
    
    // Description field
    @FindBy(xpath = "//textarea[@name='Description']")
    private WebElement descriptionField;
    
    // Save button
    @FindBy(xpath = "//button[@name='SaveEdit']")
    private WebElement saveButton;
    
    // Cancel button
    @FindBy(xpath = "//button[@name='CancelEdit']")
    private WebElement cancelButton;
    
    // Edit button
    @FindBy(xpath = "//button[@name='Edit']")
    private WebElement editButton;
    
    // Delete button
    @FindBy(xpath = "//button[@name='Delete']")
    private WebElement deleteButton;
    
    // Delete confirmation button
    @FindBy(xpath = "//button[@title='Delete']")
    private WebElement confirmDeleteButton;
    
    // Account name in detail view
    @FindBy(xpath = "//span[@data-aura-class='forceOutputField']")
    private WebElement accountNameDetail;
    
    // Success message
    @FindBy(xpath = "//span[@class='toastMessage slds-text-heading--small forceActionsText']")
    private WebElement successMessage;
    
    // Error message
    @FindBy(xpath = "//div[@class='slds-notify slds-notify--alert slds-theme--error slds-theme--alert-texture']")
    private WebElement errorMessage;
    
    // Account list items
    @FindBy(xpath = "//tbody//tr")
    private List<WebElement> accountListItems;
    
    // Search box
    @FindBy(xpath = "//input[@placeholder='Search this list...']")
    private WebElement searchBox;
    
    // View dropdown
    @FindBy(xpath = "//select[@class='slds-select']")
    private WebElement viewDropdown;
    
    // Lightning combobox helper
    private LightningComboboxHelper comboboxHelper;
    
    public SalesforceAccountsPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
        this.comboboxHelper = new LightningComboboxHelper(driver);
    }
    
    /**
     * Click New Account button
     */
    public void clickNewAccountButton() {
        clickElement(newAccountButton);
    }
    
    /**
     * Create a new account with basic information
     */
    public void createNewAccount(Account account) {
        clickNewAccountButton();
        fillAccountForm(account);
        clickSaveButton();
    }
    
    /**
     * Fill account form with provided account data (skipping comboboxes for now)
     */
    public void fillAccountForm(Account account) {
        System.out.println("Filling account form (skipping combobox selections)...");
        
        if (account.getAccountName() != null) {
            System.out.println("Filling Account Name: " + account.getAccountName());
            sendKeysToLightningInput("Name", account.getAccountName());
        }
        if (account.getAccountNumber() != null) {
            System.out.println("Filling Account Number: " + account.getAccountNumber());
            sendKeysToLightningInput("AccountNumber", account.getAccountNumber());
        }
        if (account.getPhone() != null) {
            System.out.println("Filling Phone: " + account.getPhone());
            sendKeysToLightningInput("Phone", account.getPhone());
        }
        if (account.getWebsite() != null) {
            System.out.println("Filling Website: " + account.getWebsite());
            sendKeysToLightningInput("Website", account.getWebsite());
        }
        
        // Skip combobox selections for now
        System.out.println("Skipping Industry combobox selection");
        System.out.println("Skipping Type combobox selection");
        System.out.println("Skipping Billing State combobox selection");
        System.out.println("Skipping Billing Country combobox selection");
        
        if (account.getBillingStreet() != null) {
            System.out.println("Filling Billing Street: " + account.getBillingStreet());
            sendKeysToLightningTextarea("street", account.getBillingStreet());
        }
        if (account.getBillingCity() != null) {
            System.out.println("Filling Billing City: " + account.getBillingCity());
            sendKeysToLightningInput("city", account.getBillingCity());
        }
        if (account.getBillingPostalCode() != null) {
            System.out.println("Filling Billing Postal Code: " + account.getBillingPostalCode());
            sendKeysToLightningInput("postalCode", account.getBillingPostalCode());
        }
        if (account.getDescription() != null) {
            System.out.println("Filling Description: " + account.getDescription());
            sendKeysToLightningTextarea("Description", account.getDescription());
        }
        
        System.out.println("Account form filling completed (comboboxes skipped)");
    }
    
    /**
     * Select industry from Lightning combobox
     */
    public void selectIndustry(String industry) {
        try {
            comboboxHelper.selectFromCombobox("Industry", industry);
            System.out.println("Successfully selected industry: " + industry);
        } catch (Exception e) {
            System.err.println("Error selecting industry '" + industry + "': " + e.getMessage());
            // Try alternative approach by field name
            try {
                comboboxHelper.selectFromComboboxByFieldName("Industry", industry);
                System.out.println("Successfully selected industry using field name: " + industry);
            } catch (Exception e2) {
                System.err.println("Alternative industry selection also failed: " + e2.getMessage());
                throw new RuntimeException("Failed to select industry: " + industry, e2);
            }
        }
    }
    
    /**
     * Select type from Lightning combobox
     */
    public void selectType(String type) {
        try {
            // Check if Type combobox has options first
            if (comboboxHelper.hasTypeOptions()) {
                System.out.println("Type combobox has options, using standard method");
                comboboxHelper.selectFromTypeCombobox(type);
            } else {
                System.out.println("Type combobox appears empty, using empty options method");
                comboboxHelper.selectFromTypeComboboxWithEmptyOptions(type);
            }
            System.out.println("Successfully selected type: " + type);
        } catch (Exception e) {
            System.err.println("Error selecting type '" + type + "': " + e.getMessage());
            // Try alternative approach by field name
            try {
                comboboxHelper.selectFromComboboxByFieldName("Type", type);
                System.out.println("Successfully selected type using field name: " + type);
            } catch (Exception e2) {
                System.err.println("Alternative type selection also failed: " + e2.getMessage());
                // Try the standard combobox method as last resort
                try {
                    comboboxHelper.selectFromCombobox("Type", type);
                    System.out.println("Successfully selected type using standard method: " + type);
                } catch (Exception e3) {
                    System.err.println("All type selection methods failed: " + e3.getMessage());
                    // As a last resort, try the empty options method
                    try {
                        comboboxHelper.selectFromTypeComboboxWithEmptyOptions(type);
                        System.out.println("Successfully selected type using empty options method: " + type);
                    } catch (Exception e4) {
                        System.err.println("All type selection methods including empty options failed: " + e4.getMessage());
                        throw new RuntimeException("Failed to select type: " + type, e4);
                    }
                }
            }
        }
    }
    
    /**
     * Select billing state from Lightning combobox
     */
    public void selectBillingState(String state) {
        try {
            comboboxHelper.selectFromCombobox("Billing State/Province", state);
            System.out.println("Successfully selected billing state: " + state);
        } catch (Exception e) {
            System.err.println("Error selecting billing state '" + state + "': " + e.getMessage());
            // Try alternative approach by field name
            try {
                comboboxHelper.selectFromComboboxByFieldName("Billing State/Province", state);
                System.out.println("Successfully selected billing state using field name: " + state);
            } catch (Exception e2) {
                System.err.println("Alternative billing state selection also failed: " + e2.getMessage());
                throw new RuntimeException("Failed to select billing state: " + state, e2);
            }
        }
    }
    
    /**
     * Select billing country from Lightning combobox
     */
    public void selectBillingCountry(String country) {
        try {
            comboboxHelper.selectFromCombobox("Billing Country", country);
            System.out.println("Successfully selected billing country: " + country);
        } catch (Exception e) {
            System.err.println("Error selecting billing country '" + country + "': " + e.getMessage());
            // Try alternative approach by field name
            try {
                comboboxHelper.selectFromComboboxByFieldName("Billing Country", country);
                System.out.println("Successfully selected billing country using field name: " + country);
            } catch (Exception e2) {
                System.err.println("Alternative billing country selection also failed: " + e2.getMessage());
                throw new RuntimeException("Failed to select billing country: " + country, e2);
            }
        }
    }
    
    /**
     * Click Save button
     */
    public void clickSaveButton() {
        clickElement(saveButton);
    }
    
    /**
     * Click Cancel button
     */
    public void clickCancelButton() {
        clickElement(cancelButton);
    }
    
    /**
     * Click Edit button
     */
    public void clickEditButton() {
        clickElement(editButton);
    }
    
    /**
     * Click Delete button
     */
    public void clickDeleteButton() {
        clickElement(deleteButton);
    }
    
    /**
     * Click on account name in the accounts list to navigate to details page
     */
    public void clickAccountNameInList(String accountName) {
        try {
            System.out.println("Clicking on account name: " + accountName);
            
            // Try multiple XPath strategies to find the account name link
            String[] xpathStrategies = {
                // Strategy 1: Direct link in table
                "//table[@role='grid']//tr//a[contains(text(),'" + accountName + "')]",
                // Strategy 2: Force-lookup component
                "//force-lookup//a[contains(text(),'" + accountName + "')]",
                // Strategy 3: Lightning primitive custom cell
                "//lightning-primitive-custom-cell//a[contains(text(),'" + accountName + "')]",
                // Strategy 4: Lst-output-lookup component
                "//lst-output-lookup//a[contains(text(),'" + accountName + "')]",
                // Strategy 5: Span within force-lookup (fixed)
                "//force-lookup//span[contains(text(),'" + accountName + "')]/parent::a",
                // Strategy 6: Alternative span approach
                "//span[contains(text(),'" + accountName + "')]/parent::a",
                // Strategy 7: Title attribute approach
                "//a[@title='" + accountName + "']"
            };
            
            WebElement accountLink = null;
            for (int i = 0; i < xpathStrategies.length; i++) {
                try {
                    System.out.println("Trying strategy " + (i + 1) + ": " + xpathStrategies[i]);
                    accountLink = driver.findElement(org.openqa.selenium.By.xpath(xpathStrategies[i]));
                    System.out.println("✓ Found account link with strategy " + (i + 1));
                    break;
                } catch (Exception e) {
                    System.out.println("✗ Strategy " + (i + 1) + " failed: " + e.getMessage());
                    if (i == xpathStrategies.length - 1) {
                        throw e; // Re-throw the last exception
                    }
                }
            }
            
            if (accountLink != null) {
                waitForElementToBeClickable(accountLink);
                accountLink.click();
                System.out.println("✓ Clicked on account name: " + accountName);
                
                // Wait for page to load
                Thread.sleep(2000);
            } else {
                throw new RuntimeException("Could not find account link for: " + accountName);
            }
            
        } catch (Exception e) {
            System.err.println("Error clicking account name '" + accountName + "': " + e.getMessage());
            throw new RuntimeException("Failed to click account name: " + accountName, e);
        }
    }
    
    /**
     * Click Edit button from details page dropdown menu
     */
    public void clickEditFromDetailsDropdown() {
        try {
            System.out.println("Clicking Edit from details page dropdown...");
            
            // Try multiple strategies to find the dropdown button
            String[] dropdownStrategies = {
                // Strategy 1: Lightning button menu with aria-label
                "//lightning-button-menu//button[contains(@aria-label,'Show more actions')]",
                // Strategy 2: Button with assistive text
                "//button[contains(@class,'slds-button_icon-border-filled')]//span[contains(text(),'Show more actions')]/parent::button",
                // Strategy 3: Lightning button menu button
                "//lightning-button-menu//button[@aria-haspopup='true']",
                // Strategy 4: Generic dropdown trigger
                "//button[contains(@class,'slds-dropdown-trigger')]",
            };
            
            WebElement dropdownButton = null;
            for (int i = 0; i < dropdownStrategies.length; i++) {
                try {
                    System.out.println("Trying dropdown strategy " + (i + 1) + ": " + dropdownStrategies[i]);
                    dropdownButton = driver.findElement(org.openqa.selenium.By.xpath(dropdownStrategies[i]));
                    System.out.println("✓ Found dropdown button with strategy " + (i + 1));
                    break;
                } catch (Exception e) {
                    System.out.println("✗ Dropdown strategy " + (i + 1) + " failed: " + e.getMessage());
                    if (i == dropdownStrategies.length - 1) {
                        throw e; // Re-throw the last exception
                    }
                }
            }
            
            if (dropdownButton != null) {
                // Use safeClick method
                safeClick(dropdownButton);
                System.out.println("✓ Clicked details page dropdown button");
                
                // Wait for dropdown menu to appear and click Edit
                Thread.sleep(1000); // Give time for dropdown to appear
                
                String editXpath = "//span[text()=\"Edit\"]/..";
                WebElement editOption = driver.findElement(org.openqa.selenium.By.xpath(editXpath));
                safeClick(editOption);
                System.out.println("✓ Clicked Edit option from details page dropdown");
            } else {
                throw new RuntimeException("Could not find dropdown button");
            }
            
        } catch (Exception e) {
            System.err.println("Error clicking Edit from details dropdown: " + e.getMessage());
            throw new RuntimeException("Failed to click Edit from details dropdown", e);
        }
    }
    
    /**
     * Click Delete button from details page dropdown menu
     */
    public void clickDeleteFromDetailsDropdown() {
        try {
            System.out.println("Clicking Delete from details page dropdown...");
            
            // Try multiple strategies to find the dropdown button
            String[] dropdownStrategies = {
                // Strategy 1: Lightning button menu with aria-label
                "//lightning-button-menu//button[contains(@aria-label,'Show more actions')]",
                // Strategy 2: Button with assistive text
                "//button[contains(@class,'slds-button_icon-border-filled')]//span[contains(text(),'Show more actions')]/parent::button",
                // Strategy 3: Lightning button menu button
                "//lightning-button-menu//button[@aria-haspopup='true']",
                // Strategy 4: Generic dropdown trigger
                "//button[contains(@class,'slds-dropdown-trigger')]"
            };
            
            WebElement dropdownButton = null;
            for (int i = 0; i < dropdownStrategies.length; i++) {
                try {
                    System.out.println("Trying dropdown strategy " + (i + 1) + ": " + dropdownStrategies[i]);
                    dropdownButton = driver.findElement(org.openqa.selenium.By.xpath(dropdownStrategies[i]));
                    System.out.println("✓ Found dropdown button with strategy " + (i + 1));
                    break;
                } catch (Exception e) {
                    System.out.println("✗ Dropdown strategy " + (i + 1) + " failed: " + e.getMessage());
                    if (i == dropdownStrategies.length - 1) {
                        throw e; // Re-throw the last exception
                    }
                }
            }
            
            if (dropdownButton != null) {
                // Use safeClick method
                safeClick(dropdownButton);
                System.out.println("✓ Clicked details page dropdown button");
                
                // Wait for dropdown menu to appear and click Delete
                Thread.sleep(1000); // Give time for dropdown to appear
                
                String deleteXpath = "//span[text()=\"Delete\"]/..";
                WebElement deleteOption = driver.findElement(org.openqa.selenium.By.xpath(deleteXpath));
                safeClick(deleteOption);
                System.out.println("✓ Clicked Delete option from details page dropdown");
            } else {
                throw new RuntimeException("Could not find dropdown button");
            }
            
        } catch (Exception e) {
            System.err.println("Error clicking Delete from details dropdown: " + e.getMessage());
            throw new RuntimeException("Failed to click Delete from details dropdown", e);
        }
    }
    
    /**
     * Click dropdown menu for a specific account and select Edit (legacy method)
     */
    public void clickAccountDropdownAndEdit(String accountName) {
        try {
            System.out.println("Looking for dropdown menu for account: " + accountName);
            
            // Find the row containing the account name
            String rowXpath = "//table[@role='grid']//tr[.//a[contains(text(),'" + accountName + "')]]";
            WebElement accountRow = driver.findElement(org.openqa.selenium.By.xpath(rowXpath));
            
            // Find the dropdown button in that row
            String dropdownXpath = ".//button[contains(@class,'slds-button_icon-border') and contains(@aria-label,'Show Actions')]";
            WebElement dropdownButton = accountRow.findElement(org.openqa.selenium.By.xpath(dropdownXpath));
            
            // Click the dropdown button
            waitForElementToBeClickable(dropdownButton);
            dropdownButton.click();
            System.out.println("✓ Clicked dropdown button for account: " + accountName);
            
            // Wait for dropdown menu to appear and click Edit
            String editXpath = "//div[@role='menu']//a[contains(text(),'Edit')]";
            WebElement editOption = driver.findElement(org.openqa.selenium.By.xpath(editXpath));
            waitForElementToBeClickable(editOption);
            editOption.click();
            System.out.println("✓ Clicked Edit option for account: " + accountName);
            
        } catch (Exception e) {
            System.err.println("Error clicking dropdown and edit for account '" + accountName + "': " + e.getMessage());
            throw new RuntimeException("Failed to click dropdown and edit for account: " + accountName, e);
        }
    }
    
    /**
     * Click dropdown menu for a specific account and select Delete
     */
    public void clickAccountDropdownAndDelete(String accountName) {
        try {
            System.out.println("Looking for dropdown menu for account: " + accountName);
            
            // Find the row containing the account name
            String rowXpath = "//table[@role='grid']//tr[.//a[contains(text(),'" + accountName + "')]]";
            WebElement accountRow = driver.findElement(org.openqa.selenium.By.xpath(rowXpath));
            
            // Find the dropdown button in that row
            String dropdownXpath = ".//button[contains(@class,'slds-button_icon-border') and contains(@aria-label,'Show Actions')]";
            WebElement dropdownButton = accountRow.findElement(org.openqa.selenium.By.xpath(dropdownXpath));
            
            // Click the dropdown button
            waitForElementToBeClickable(dropdownButton);
            dropdownButton.click();
            System.out.println("✓ Clicked dropdown button for account: " + accountName);
            
            // Wait for dropdown menu to appear and click Delete
            String deleteXpath = "//div[@role='menu']//a[contains(text(),'Delete')]";
            WebElement deleteOption = driver.findElement(org.openqa.selenium.By.xpath(deleteXpath));
            waitForElementToBeClickable(deleteOption);
            deleteOption.click();
            System.out.println("✓ Clicked Delete option for account: " + accountName);
            
        } catch (Exception e) {
            System.err.println("Error clicking dropdown and delete for account '" + accountName + "': " + e.getMessage());
            throw new RuntimeException("Failed to click dropdown and delete for account: " + accountName, e);
        }
    }
    
    /**
     * Confirm delete operation
     */
    public void confirmDelete() {
        clickElement(confirmDeleteButton);
    }
    
    /**
     * Delete an account
     */
    public void deleteAccount() {
        clickDeleteButton();
        confirmDelete();
    }
    
    /**
     * Edit an existing account
     */
    public void editAccount(Account updatedAccount) {
        clickEditButton();
        fillAccountForm(updatedAccount);
        clickSaveButton();
    }
    
    /**
     * Search for an account
     */
    public void searchAccount(String accountName) {
        sendKeys(searchBox, accountName);
    }
    
    /**
     * Get account name from detail view
     */
    public String getAccountNameFromDetail() {
        return getText(accountNameDetail);
    }
    
    /**
     * Get phone from detail view
     */
    public String getPhoneFromDetail() {
        try {
            // Try multiple strategies to find phone field based on actual HTML structure
            String[] xpathStrategies = {
                // Strategy 1: Lightning formatted phone
                "//lightning-formatted-phone//a[contains(@href,'tel:')]",
                // Strategy 2: Records output phone
                "//records-output-phone//lightning-formatted-phone//a",
                // Strategy 3: Field component with phone
                "//p[@title='Phone']/following-sibling::p//lightning-formatted-phone//a",
                // Strategy 4: Generic phone link
                "//a[contains(@href,'tel:')]",
                // Strategy 5: Lightning formatted text with phone data
                "//lightning-formatted-text[contains(@data-field-name,'Phone')]"
            };
            
            for (String xpath : xpathStrategies) {
                try {
                    WebElement phoneElement = driver.findElement(org.openqa.selenium.By.xpath(xpath));
                    String phoneText = phoneElement.getText();
                    if (!phoneText.isEmpty()) {
                        System.out.println("✓ Found phone: " + phoneText);
                        return phoneText;
                    }
                } catch (Exception e) {
                    // Continue to next strategy
                }
            }
            
            System.err.println("Could not find phone field in details page");
            return "";
        } catch (Exception e) {
            System.err.println("Error getting phone from detail: " + e.getMessage());
            return "";
        }
    }
    
    /**
     * Get website from detail view
     */
    public String getWebsiteFromDetail() {
        try {
            // Try multiple strategies to find website field based on actual HTML structure
            String[] xpathStrategies = {
                // Strategy 1: Lightning formatted URL
                "//lightning-formatted-url//a[contains(@href,'http')]",
                // Strategy 2: Field component with website
                "//p[@title='Website']/following-sibling::p//lightning-formatted-url//a",
                // Strategy 3: Generic website link
                "//a[contains(@href,'http') and contains(@class,'slds-truncate')]",
                // Strategy 4: Lightning formatted URL with data field
                "//lightning-formatted-url[contains(@data-field-name,'Website')]//a",
                // Strategy 5: Any link with http
                "//a[contains(@href,'http')]"
            };
            
            for (String xpath : xpathStrategies) {
                try {
                    WebElement websiteElement = driver.findElement(org.openqa.selenium.By.xpath(xpath));
                    String websiteText = websiteElement.getText();
                    if (!websiteText.isEmpty()) {
                        System.out.println("✓ Found website: " + websiteText);
                        return websiteText;
                    }
                } catch (Exception e) {
                    // Continue to next strategy
                }
            }
            
            System.err.println("Could not find website field in details page");
            return "";
        } catch (Exception e) {
            System.err.println("Error getting website from detail: " + e.getMessage());
            return "";
        }
    }
    
    /**
     * Get account name from details page header (h1 element)
     */
    public String getAccountNameFromDetailsHeader() {
        try {
            // Look for the account name in the h1 header element
            String xpath = "//h1//lightning-formatted-text[contains(@slot,'primaryField')]";
            WebElement headerElement = driver.findElement(org.openqa.selenium.By.xpath(xpath));
            String accountName = headerElement.getText();
            System.out.println("Found account name in header: " + accountName);
            return accountName;
        } catch (Exception e) {
            System.err.println("Error getting account name from details header: " + e.getMessage());
            return "";
        }
    }
    
    /**
     * Check if account name is visible in the details page header
     */
    public boolean isAccountNameInDetailsHeader(String accountName) {
        try {
            System.out.println("Checking if account name '" + accountName + "' is in details header...");
            String headerAccountName = getAccountNameFromDetailsHeader();
            boolean isVisible = headerAccountName.contains(accountName);
            if (isVisible) {
                System.out.println("✓ Account name '" + accountName + "' found in details header");
            } else {
                System.out.println("✗ Account name '" + accountName + "' not found in details header. Found: " + headerAccountName);
            }
            return isVisible;
        } catch (Exception e) {
            System.err.println("Error checking account name in details header: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Check if delete confirmation message is visible
     */
    public boolean isDeleteConfirmationMessageVisible() {
        try {
            System.out.println("Checking for delete confirmation message...");
            
            // Look for the success toast message
            String xpath = "//div[contains(@class,'slds-theme--success') and contains(@class,'slds-notify--toast')]";
            WebElement confirmationMessage = driver.findElement(org.openqa.selenium.By.xpath(xpath));
            
            boolean isVisible = confirmationMessage.isDisplayed();
            if (isVisible) {
                String messageText = confirmationMessage.getText();
                System.out.println("✓ Delete confirmation message found: " + messageText);
            } else {
                System.out.println("✗ Delete confirmation message not found");
            }
            return isVisible;
            
        } catch (Exception e) {
            System.err.println("Error checking delete confirmation message: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Get success message
     */
    public String getSuccessMessage() {
        try {
            return getText(successMessage);
        } catch (Exception e) {
            return "";
        }
    }
    
    /**
     * Get error message
     */
    public String getErrorMessage() {
        try {
            return getText(errorMessage);
        } catch (Exception e) {
            return "";
        }
    }
    
    /**
     * Check if success message is displayed
     */
    public boolean isSuccessMessageDisplayed() {
        try {
            return successMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Check if error message is displayed
     */
    public boolean isErrorMessageDisplayed() {
        try {
            return errorMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Check if account exists in the list by searching for text in table rows
     */
    public boolean isAccountInList(String accountName) {
        try {
            System.out.println("Searching for account: " + accountName);
            
            // Wait for table to be visible
            waitForElementToBeVisible(accountsTable);
            
            // Search for account name in table rows
            String xpath = "//table[@role='grid']//tr//a[contains(text(),'" + accountName + "')]";
            java.util.List<WebElement> accountLinks = driver.findElements(org.openqa.selenium.By.xpath(xpath));
            
            System.out.println("Found " + accountLinks.size() + " matching account links");
            
            if (accountLinks.size() > 0) {
                System.out.println("✓ Account '" + accountName + "' found in the list");
                return true;
            }
            
            // Alternative search in table cells
            String cellXpath = "//table[@role='grid']//td[contains(text(),'" + accountName + "')]";
            java.util.List<WebElement> accountCells = driver.findElements(org.openqa.selenium.By.xpath(cellXpath));
            
            System.out.println("Found " + accountCells.size() + " matching account cells");
            
            if (accountCells.size() > 0) {
                System.out.println("✓ Account '" + accountName + "' found in table cells");
                return true;
            }
            
            System.out.println("✗ Account '" + accountName + "' not found in the list");
            return false;
            
        } catch (Exception e) {
            System.err.println("Error searching for account '" + accountName + "': " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Get number of accounts in the list
     */
    public int getAccountCount() {
        return accountListItems.size();
    }
    
    /**
     * Wait for page to load
     */
    public void waitForPageToLoad() {
        waitForElementToBeVisible(newAccountButton);
    }
    
    /**
     * Check if new account button is visible
     */
    public boolean isNewAccountButtonVisible() {
        try {
            return newAccountButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Check if accounts table is visible
     */
    public boolean isAccountsTableVisible() {
        try {
            return accountsTable.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Send keys to Lightning input field with multiple fallback locators
     */
    private void sendKeysToLightningInput(String fieldName, String value) {
        try {
            // Try Lightning input component first (most common)
            String lightningXpath = String.format("//lightning-input//input[@name='%s']", fieldName);
            try {
                WebElement lightningField = driver.findElement(org.openqa.selenium.By.xpath(lightningXpath));
                sendKeys(lightningField, value);
                System.out.println("✓ Filled " + fieldName);
                return;
            } catch (Exception e) {
                // Try traditional input with name attribute (fallback)
                String traditionalXpath = String.format("//input[@name='%s']", fieldName);
                WebElement traditionalField = driver.findElement(org.openqa.selenium.By.xpath(traditionalXpath));
                sendKeys(traditionalField, value);
                System.out.println("✓ Filled " + fieldName + " (traditional)");
                return;
            }
        } catch (Exception e) {
            System.err.println("✗ Failed to fill " + fieldName + ": " + e.getMessage());
            throw new RuntimeException("Failed to find input field for " + fieldName, e);
        }
    }
    
    /**
     * Send keys to Lightning textarea field with multiple fallback locators
     */
    private void sendKeysToLightningTextarea(String fieldName, String value) {
        try {
            // Try Lightning textarea component first (most common)
            String lightningXpath = String.format("//lightning-textarea//textarea[@name='%s']", fieldName);
            try {
                WebElement lightningField = driver.findElement(org.openqa.selenium.By.xpath(lightningXpath));
                sendKeys(lightningField, value);
                System.out.println("✓ Filled textarea " + fieldName);
                return;
            } catch (Exception e) {
                // Try traditional textarea with name attribute (fallback)
                String traditionalXpath = String.format("//textarea[@name='%s']", fieldName);
                WebElement traditionalField = driver.findElement(org.openqa.selenium.By.xpath(traditionalXpath));
                sendKeys(traditionalField, value);
                System.out.println("✓ Filled textarea " + fieldName + " (traditional)");
                return;
            }
        } catch (Exception e) {
            System.err.println("✗ Failed to fill textarea " + fieldName + ": " + e.getMessage());
            throw new RuntimeException("Failed to find textarea field for " + fieldName, e);
        }
    }
}
