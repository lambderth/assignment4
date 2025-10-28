package com.automation.framework.utils;

import com.automation.framework.api.SalesforceSOAPLogin;
import com.automation.framework.api.SalesforceAPIClient;
import com.automation.framework.config.ConfigReader;
import org.openqa.selenium.WebDriver;

/**
 * Login cache utility to avoid multiple logins per feature
 */
public class LoginCache {
    private static boolean isLoggedIn = false;
    private static SalesforceSOAPLogin cachedSoapLogin;
    private static SalesforceAPIClient cachedApiClient;
    private static String cachedOrgUrl;
    
    /**
     * Check if user is already logged in
     */
    public static boolean isLoggedIn() {
        return isLoggedIn;
    }
    
    /**
     * Set login status and cache login objects
     */
    public static void setLoggedIn(SalesforceSOAPLogin soapLogin, SalesforceAPIClient apiClient, String orgUrl) {
        isLoggedIn = true;
        cachedSoapLogin = soapLogin;
        cachedApiClient = apiClient;
        cachedOrgUrl = orgUrl;
        System.out.println("✓ Login cached successfully");
    }
    
    /**
     * Get cached SOAP login
     */
    public static SalesforceSOAPLogin getCachedSoapLogin() {
        return cachedSoapLogin;
    }
    
    /**
     * Get cached API client
     */
    public static SalesforceAPIClient getCachedApiClient() {
        return cachedApiClient;
    }
    
    /**
     * Get cached org URL
     */
    public static String getCachedOrgUrl() {
        return cachedOrgUrl;
    }
    
    /**
     * Clear login cache
     */
    public static void clearCache() {
        isLoggedIn = false;
        cachedSoapLogin = null;
        cachedApiClient = null;
        cachedOrgUrl = null;
        System.out.println("✓ Login cache cleared");
    }
    
    /**
     * Perform cached login - returns true if already logged in, false if needs login
     */
    public static boolean performCachedLogin(WebDriver driver) {
        if (isLoggedIn && cachedSoapLogin != null && cachedApiClient != null) {
            System.out.println("Using cached login...");
            
            // Navigate to cached org URL and inject session
            try {
                driver.get(cachedOrgUrl);
                SessionInjector.injectSession(driver, cachedSoapLogin.getSessionIdForAPI(), 
                    ConfigReader.getSalesforceHomeUrl());
                SessionInjector.waitForSalesforcePage(driver, 10);
                System.out.println("✓ Cached login successful");
                return true;
            } catch (Exception e) {
                System.err.println("Cached login failed, will perform fresh login: " + e.getMessage());
                clearCache();
                return false;
            }
        }
        return false;
    }
}
