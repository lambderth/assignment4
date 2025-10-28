package com.automation.framework.utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

/**
 * Utility class to inject Salesforce session into browser
 */
public class SessionInjector {
    
    /**
     * Inject Salesforce session ID into browser cookies
     */
    public static void injectSession(WebDriver driver, String sessionId, String orgUrl) {
        try {
            // Navigate to the org URL first
            driver.get(orgUrl);
            
            // Wait a moment for the page to start loading
            Thread.sleep(2000);
            
            // Inject the session ID as a cookie
            JavascriptExecutor js = (JavascriptExecutor) driver;
            
            // Set the session ID cookie
            String cookieScript = String.format(
                "document.cookie = 'sid=%s; domain=.salesforce.com; path=/; secure; samesite=none';",
                sessionId
            );
            js.executeScript(cookieScript);
            
            // Also try setting it for the specific org domain
            String orgDomain = extractDomain(orgUrl);
            if (orgDomain != null) {
                String orgCookieScript = String.format(
                    "document.cookie = 'sid=%s; domain=%s; path=/; secure; samesite=none';",
                    sessionId, orgDomain
                );
                js.executeScript(orgCookieScript);
            }
            
            // Refresh the page to apply the session
            driver.navigate().refresh();
            
            System.out.println("Session ID injected into browser");
            
        } catch (Exception e) {
            System.err.println("Error injecting session: " + e.getMessage());
        }
    }
    
    /**
     * Extract domain from URL
     */
    private static String extractDomain(String url) {
        try {
            if (url.startsWith("https://")) {
                String domain = url.substring(8); // Remove https://
                if (domain.contains("/")) {
                    domain = domain.substring(0, domain.indexOf("/"));
                }
                return domain;
            }
        } catch (Exception e) {
            System.err.println("Error extracting domain: " + e.getMessage());
        }
        return null;
    }
    
    /**
     * Check if we're on a Salesforce page
     */
    public static boolean isOnSalesforcePage(WebDriver driver) {
        try {
            String currentUrl = driver.getCurrentUrl();
            return currentUrl.contains("salesforce.com") || currentUrl.contains("force.com");
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Wait for Salesforce page to load
     */
    public static void waitForSalesforcePage(WebDriver driver, int timeoutSeconds) {
        try {
            for (int i = 0; i < timeoutSeconds; i++) {
                if (isOnSalesforcePage(driver)) {
                    String currentUrl = driver.getCurrentUrl();
                    if (!currentUrl.contains("login.salesforce.com")) {
                        System.out.println("Salesforce page loaded: " + currentUrl);
                        return;
                    }
                }
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
