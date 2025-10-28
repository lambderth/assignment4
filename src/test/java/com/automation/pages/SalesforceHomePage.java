package com.automation.pages;

import com.automation.framework.base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * Salesforce Home Page Object
 * Handles navigation and common elements on Salesforce home page
 */
public class SalesforceHomePage extends BasePage {
    
    @FindBy(xpath = "//div[@class='slds-icon-waffle']")
    private WebElement appLauncher;
    
    @FindBy(xpath = "//input[@placeholder='Search apps and items...']")
    private WebElement searchAppsInput;
    
    @FindBy(xpath = "//a[@id=\"Account\"]")
    private WebElement accountsApp;
    
    @FindBy(xpath = "//span[text()='Accounts']//ancestor::a")
    private WebElement accountsLink;
    
    @FindBy(xpath = "//div[@class='slds-global-header__item']//span[text()='Accounts']")
    private WebElement accountsTab;
    
    @FindBy(xpath = "//div[@class='slds-global-header__item']//span[text()='Setup']")
    private WebElement setupTab;
    
    @FindBy(xpath = "//div[@class='slds-global-header__item']//span[text()='Developer Console']")
    private WebElement developerConsoleTab;
    
    @FindBy(xpath = "//div[@class='slds-global-header__item']//span[text()='Reports']")
    private WebElement reportsTab;
    
    @FindBy(xpath = "//div[@class='slds-global-header__item']//span[text()='Dashboards']")
    private WebElement dashboardsTab;
    
    @FindBy(xpath = "//div[@class='slds-global-header__item']//span[text()='Tasks']")
    private WebElement tasksTab;
    
    @FindBy(xpath = "//div[@class='slds-global-header__item']//span[contains(@class,'slds-truncate')]")
    private WebElement userMenu;
    
    @FindBy(xpath = "//a[text()='Logout']")
    private WebElement logoutLink;
    
    @FindBy(xpath = "//div[@class='slds-global-header__item']//span[text()='Home']")
    private WebElement homeTab;
    
    public SalesforceHomePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }
    
    /**
     * Click on App Launcher
     */
    public void clickAppLauncher() {
        safeClick(appLauncher);
    }
    
    /**
     * Search for apps in the app launcher
     */
    public void searchApps(String appName) {
        sendKeys(searchAppsInput, appName);
    }
    
    /**
     * Click on Accounts app from app launcher
     */
    public void clickAccountsApp() {
        safeClick(accountsApp);
    }
    
    /**
     * Navigate to Accounts tab
     */
    public void navigateToAccounts() {
        
        // If accounts tab is not visible, try using app launcher
        clickAppLauncher();
        searchApps("Accounts");
        clickAccountsApp();
    }
    
    /**
     * Click on Setup tab
     */
    public void clickSetupTab() {
        safeClick(setupTab);
    }
    
    /**
     * Click on Developer Console tab
     */
    public void clickDeveloperConsoleTab() {
        safeClick(developerConsoleTab);
    }
    
    /**
     * Click on Reports tab
     */
    public void clickReportsTab() {
        safeClick(reportsTab);
    }
    
    /**
     * Click on Dashboards tab
     */
    public void clickDashboardsTab() {
        safeClick(dashboardsTab);
    }
    
    /**
     * Click on Tasks tab
     */
    public void clickTasksTab() {
        safeClick(tasksTab);
    }
    
    /**
     * Click on Home tab
     */
    public void clickHomeTab() {
        safeClick(homeTab);
    }
    
    /**
     * Click on user menu
     */
    public void clickUserMenu() {
        safeClick(userMenu);
    }
    
    /**
     * Click logout
     */
    public void logout() {
        clickUserMenu();
        safeClick(logoutLink);
    }
    
    /**
     * Check if user is logged in by looking for common elements
     */
    public boolean isUserLoggedIn() {
        try {
            return appLauncher.isDisplayed() || homeTab.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Check if Accounts tab is visible
     */
    public boolean isAccountsTabVisible() {
        try {
            return accountsTab.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Check if App Launcher is visible
     */
    public boolean isAppLauncherVisible() {
        try {
            return appLauncher.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Wait for page to load completely
     */
    public void waitForPageToLoad() {
        waitForElementToBeVisible(appLauncher);
    }
}
