package com.automation.pages;

import com.automation.framework.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * Salesforce Login Page Object
 * Handles login functionality to Salesforce
 */
public class SalesforceLoginPage extends BasePage {
    
    @FindBy(id = "username")
    private WebElement usernameField;
    
    @FindBy(id = "password")
    private WebElement passwordField;
    
    @FindBy(id = "Login")
    private WebElement loginButton;
    
    @FindBy(id = "rememberUn")
    private WebElement rememberMeCheckbox;
    
    @FindBy(className = "loginError")
    private WebElement loginError;
    
    @FindBy(className = "slds-form-element__help")
    private WebElement validationError;
    
    public SalesforceLoginPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }
    
    /**
     * Navigate to Salesforce login page
     */
    public void navigateToLoginPage() {
        navigateToUrl("https://login.salesforce.com");
    }
    
    /**
     * Enter username
     */
    public void enterUsername(String username) {
        sendKeys(usernameField, username);
    }
    
    /**
     * Enter password
     */
    public void enterPassword(String password) {
        sendKeys(passwordField, password);
    }
    
    /**
     * Click login button
     */
    public void clickLoginButton() {
        clickElement(loginButton);
    }
    
    /**
     * Check remember me checkbox
     */
    public void checkRememberMe() {
        if (!rememberMeCheckbox.isSelected()) {
            clickElement(rememberMeCheckbox);
        }
    }
    
    /**
     * Uncheck remember me checkbox
     */
    public void uncheckRememberMe() {
        if (rememberMeCheckbox.isSelected()) {
            clickElement(rememberMeCheckbox);
        }
    }
    
    /**
     * Perform login with username and password
     */
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }
    
    /**
     * Perform login with remember me checked
     */
    public void loginWithRememberMe(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        checkRememberMe();
        clickLoginButton();
    }
    
    /**
     * Check if login error is displayed
     */
    public boolean isLoginErrorDisplayed() {
        try {
            return loginError.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Get login error message
     */
    public String getLoginErrorMessage() {
        try {
            return getText(loginError);
        } catch (Exception e) {
            return "";
        }
    }
    
    /**
     * Check if validation error is displayed
     */
    public boolean isValidationErrorDisplayed() {
        try {
            return validationError.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Get validation error message
     */
    public String getValidationErrorMessage() {
        try {
            return getText(validationError);
        } catch (Exception e) {
            return "";
        }
    }
    
    /**
     * Check if username field is displayed
     */
    public boolean isUsernameFieldDisplayed() {
        try {
            return usernameField.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Check if password field is displayed
     */
    public boolean isPasswordFieldDisplayed() {
        try {
            return passwordField.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Check if login button is displayed
     */
    public boolean isLoginButtonDisplayed() {
        try {
            return loginButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
