package com.automation.framework.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

/**
 * Helper class for handling Lightning Web Component comboboxes
 */
public class LightningComboboxHelper {
    
    private final WebDriver driver;
    private final WebDriverWait wait;
    
    public LightningComboboxHelper(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    
    /**
     * Select a value from a Lightning combobox by aria-label
     */
    public void selectFromCombobox(String ariaLabel, String value) {
        try {
            // Find the combobox button by aria-label
            String buttonXpath = String.format(
                "//lightning-base-combobox//button[@aria-label='%s']", 
                ariaLabel
            );
            WebElement comboboxButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(buttonXpath)));
            
            System.out.println("Found combobox button for: " + ariaLabel);
            System.out.println("Button attributes: " + comboboxButton.getAttribute("outerHTML"));
            
            comboboxButton.click();
            
            // Wait for dropdown to open and options to load
            Thread.sleep(2000);
            
            // Check if dropdown is open
            String dropdownXpath = String.format(
                "//lightning-base-combobox//div[@role='listbox' and @aria-label='%s']", 
                ariaLabel
            );
            
            try {
                WebElement dropdown = driver.findElement(By.xpath(dropdownXpath));
                System.out.println("Dropdown found: " + dropdown.isDisplayed());
                System.out.println("Dropdown HTML: " + dropdown.getAttribute("outerHTML"));
            } catch (Exception e) {
                System.out.println("Dropdown not found, trying alternative locator");
                // Try alternative dropdown locator
                String altDropdownXpath = "//lightning-base-combobox//div[@role='listbox']";
                try {
                    WebElement altDropdown = driver.findElement(By.xpath(altDropdownXpath));
                    System.out.println("Alternative dropdown found: " + altDropdown.isDisplayed());
                } catch (Exception e2) {
                    System.out.println("No dropdown found at all");
                }
            }
            
            // Try multiple approaches to find and click the option
            selectOption(value);
            
        } catch (Exception e) {
            System.err.println("Error selecting from combobox '" + ariaLabel + "': " + e.getMessage());
            throw new RuntimeException("Failed to select value from combobox", e);
        }
    }
    
    /**
     * Select a value from a Lightning combobox by field name
     */
    public void selectFromComboboxByFieldName(String fieldName, String value) {
        try {
            // Find the combobox button by field name
            String buttonXpath = String.format(
                "//lightning-base-combobox[.//input[@name='%s'] or .//button[contains(@aria-label,'%s')]]//button", 
                fieldName, fieldName
            );
            WebElement comboboxButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(buttonXpath)));
            comboboxButton.click();
            
            // Wait for dropdown to open
            Thread.sleep(1000);
            
            // Try multiple approaches to find and click the option
            selectOption(value);
            
        } catch (Exception e) {
            System.err.println("Error selecting from combobox field '" + fieldName + "': " + e.getMessage());
            throw new RuntimeException("Failed to select value from combobox", e);
        }
    }
    
    /**
     * Try multiple approaches to select an option
     */
    private void selectOption(String value) {
        // Approach 1: Find by title attribute
        try {
            String optionXpath = String.format(
                "//lightning-base-combobox-item[contains(@class,'slds-listbox__option')]//span[@title='%s']", 
                value
            );
            WebElement option = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(optionXpath)));
            option.click();
            return;
        } catch (Exception e) {
            System.out.println("Approach 1 failed for value: " + value);
        }
        
        // Approach 2: Find by data-value attribute
        try {
            String optionXpath = String.format(
                "//lightning-base-combobox-item[@data-value='%s']", 
                value
            );
            WebElement option = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(optionXpath)));
            option.click();
            return;
        } catch (Exception e) {
            System.out.println("Approach 2 failed for value: " + value);
        }
        
        // Approach 3: Find by text content
        try {
            String optionXpath = String.format(
                "//lightning-base-combobox-item[contains(@class,'slds-listbox__option')]//span[text()='%s']", 
                value
            );
            WebElement option = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(optionXpath)));
            option.click();
            return;
        } catch (Exception e) {
            System.out.println("Approach 3 failed for value: " + value);
        }
        
        // Approach 4: Find by partial text match
        try {
            String optionXpath = String.format(
                "//lightning-base-combobox-item[contains(@class,'slds-listbox__option')]//span[contains(text(),'%s')]", 
                value
            );
            WebElement option = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(optionXpath)));
            option.click();
            return;
        } catch (Exception e) {
            System.out.println("Approach 4 failed for value: " + value);
        }
        
        // Approach 5: Find by role and text
        try {
            String optionXpath = String.format(
                "//lightning-base-combobox-item[@role='option']//span[text()='%s']", 
                value
            );
            WebElement option = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(optionXpath)));
            option.click();
            return;
        } catch (Exception e) {
            System.out.println("Approach 5 failed for value: " + value);
        }
        
        throw new RuntimeException("All approaches failed to select value: " + value);
    }
    
    /**
     * Check if a combobox is open
     */
    public boolean isComboboxOpen(String ariaLabel) {
        try {
            String dropdownXpath = String.format(
                "//lightning-base-combobox//div[@role='listbox' and @aria-label='%s']", 
                ariaLabel
            );
            WebElement dropdown = driver.findElement(By.xpath(dropdownXpath));
            return dropdown.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Close combobox if open
     */
    public void closeCombobox(String ariaLabel) {
        try {
            if (isComboboxOpen(ariaLabel)) {
                // Click outside the combobox to close it
                String buttonXpath = String.format(
                    "//lightning-base-combobox//button[@aria-label='%s']", 
                    ariaLabel
                );
                WebElement comboboxButton = driver.findElement(By.xpath(buttonXpath));
                comboboxButton.click();
            }
        } catch (Exception e) {
            System.err.println("Error closing combobox: " + e.getMessage());
        }
    }
    
    /**
     * Get all available options from a combobox
     */
    public java.util.List<String> getComboboxOptions(String ariaLabel) {
        java.util.List<String> options = new java.util.ArrayList<>();
        try {
            String buttonXpath = String.format(
                "//lightning-base-combobox//button[@aria-label='%s']", 
                ariaLabel
            );
            WebElement comboboxButton = driver.findElement(By.xpath(buttonXpath));
            comboboxButton.click();
            
            Thread.sleep(1000);
            
            String optionsXpath = "//lightning-base-combobox-item[contains(@class,'slds-listbox__option')]//span";
            java.util.List<WebElement> optionElements = driver.findElements(By.xpath(optionsXpath));
            
            for (WebElement option : optionElements) {
                options.add(option.getText());
            }
            
        } catch (Exception e) {
            System.err.println("Error getting combobox options: " + e.getMessage());
        }
        return options;
    }
    
    /**
     * Handle Type combobox specifically (might have different behavior)
     */
    public void selectFromTypeCombobox(String value) {
        try {
            System.out.println("Attempting to select Type: " + value);
            
            // Find the Type combobox button
            String buttonXpath = "//lightning-base-combobox//button[@aria-label='Type']";
            WebElement comboboxButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(buttonXpath)));
            
            System.out.println("Found Type combobox button");
            
            // Click to open dropdown
            comboboxButton.click();
            
            // Wait for dropdown to open and options to load
            Thread.sleep(2000);
            
            // Check if dropdown opened
            String dropdownXpath = "//lightning-base-combobox//div[@role='listbox']";
            try {
                WebElement dropdown = driver.findElement(By.xpath(dropdownXpath));
                System.out.println("Type dropdown found: " + dropdown.isDisplayed());
                
                // Get all available options
                String optionsXpath = "//lightning-base-combobox-item[contains(@class,'slds-listbox__option')]";
                java.util.List<WebElement> optionElements = driver.findElements(By.xpath(optionsXpath));
                System.out.println("Found " + optionElements.size() + " Type options");
                
                for (WebElement option : optionElements) {
                    String optionText = option.getText();
                    String dataValue = option.getAttribute("data-value");
                    System.out.println("Option text: " + optionText + ", data-value: " + dataValue);
                }
                
            } catch (Exception e) {
                System.out.println("Type dropdown not found: " + e.getMessage());
            }
            
            // Try to select the value with enhanced selection logic
            selectTypeOption(value);
            
        } catch (Exception e) {
            System.err.println("Error selecting Type: " + e.getMessage());
            throw new RuntimeException("Failed to select Type value", e);
        }
    }
    
    /**
     * Enhanced Type option selection with proper wait and click handling
     * @throws Exception 
     */
    private void selectTypeOption(String value) throws Exception {
        try {
            // Wait for options to be available
            String optionsXpath = "//lightning-base-combobox-item[contains(@class,'slds-listbox__option')]";
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(optionsXpath)));
            
            // Try multiple approaches to find and click the option
            boolean selected = false;
            
            // Approach 1: Find by data-value attribute
            try {
                String optionXpath = String.format("//lightning-base-combobox-item[@data-value='%s']", value);
                WebElement option = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(optionXpath)));
                System.out.println("Found Type option by data-value: " + value);
                
                // Scroll to element and click
                ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", option);
                Thread.sleep(500);
                option.click();
                selected = true;
                System.out.println("Successfully selected Type option by data-value");
            } catch (Exception e) {
                System.out.println("Data-value approach failed: " + e.getMessage());
            }
            
            // Approach 2: Find by title attribute
            if (!selected) {
                try {
                    String optionXpath = String.format("//lightning-base-combobox-item//span[@title='%s']", value);
                    WebElement option = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(optionXpath)));
                    System.out.println("Found Type option by title: " + value);
                    
                    // Scroll to element and click
                    ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", option);
                    Thread.sleep(500);
                    option.click();
                    selected = true;
                    System.out.println("Successfully selected Type option by title");
                } catch (Exception e) {
                    System.out.println("Title approach failed: " + e.getMessage());
                }
            }
            
            // Approach 3: Find by text content
            if (!selected) {
                try {
                    String optionXpath = String.format("//lightning-base-combobox-item//span[text()='%s']", value);
                    WebElement option = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(optionXpath)));
                    System.out.println("Found Type option by text: " + value);
                    
                    // Scroll to element and click
                    ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", option);
                    Thread.sleep(500);
                    option.click();
                    selected = true;
                    System.out.println("Successfully selected Type option by text");
                } catch (Exception e) {
                    System.out.println("Text approach failed: " + e.getMessage());
                }
            }
            
            if (!selected) {
                throw new RuntimeException("All Type selection approaches failed for value: " + value);
            }
            
            // Wait for selection to be processed and dropdown to close
            Thread.sleep(2000);
            
            // Verify selection was made
            try {
                String buttonXpath = "//lightning-base-combobox//button[@aria-label='Type']";
                WebElement comboboxButton = driver.findElement(By.xpath(buttonXpath));
                String selectedValue = comboboxButton.getAttribute("data-value");
                System.out.println("Type combobox selected value: " + selectedValue);
                
                if (!value.equals(selectedValue)) {
                    System.out.println("Warning: Selected value doesn't match expected value");
                }
            } catch (Exception e) {
                System.out.println("Could not verify Type selection: " + e.getMessage());
            }
            
        } catch (Exception e) {
            System.err.println("Error in selectTypeOption: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Check if Type combobox has options loaded
     */
    public boolean hasTypeOptions() {
        try {
            String buttonXpath = "//lightning-base-combobox//button[@aria-label='Type']";
            WebElement comboboxButton = driver.findElement(By.xpath(buttonXpath));
            comboboxButton.click();
            
            Thread.sleep(2000);
            
            String optionsXpath = "//lightning-base-combobox-item[contains(@class,'slds-listbox__option')]";
            java.util.List<WebElement> optionElements = driver.findElements(By.xpath(optionsXpath));
            
            return optionElements.size() > 0;
            
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Handle Type combobox with empty options (might need to populate first)
     */
    public void selectFromTypeComboboxWithEmptyOptions(String value) {
        try {
            System.out.println("Attempting to select Type with empty options: " + value);
            
            // Find the Type combobox button
            String buttonXpath = "//lightning-base-combobox//button[@aria-label='Type']";
            WebElement comboboxButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(buttonXpath)));
            
            System.out.println("Found Type combobox button");
            
            // Click to open dropdown
            comboboxButton.click();
            Thread.sleep(2000);
            
            // Check if dropdown is empty
            String optionsXpath = "//lightning-base-combobox-item[contains(@class,'slds-listbox__option')]";
            java.util.List<WebElement> optionElements = driver.findElements(By.xpath(optionsXpath));
            
            if (optionElements.size() == 0) {
                System.out.println("Type dropdown is empty, trying to populate options");
                
                // Try clicking again or waiting longer
                comboboxButton.click();
                Thread.sleep(3000);
                
                // Check again
                optionElements = driver.findElements(By.xpath(optionsXpath));
                System.out.println("After retry, found " + optionElements.size() + " options");
            }
            
            // If still no options, try typing in the combobox
            if (optionElements.size() == 0) {
                System.out.println("No options found, trying to type in combobox");
                
                // Try to find an input field within the combobox
                String inputXpath = "//lightning-base-combobox//input";
                try {
                    WebElement inputField = driver.findElement(By.xpath(inputXpath));
                    inputField.clear();
                    inputField.sendKeys(value);
                    Thread.sleep(1000);
                    
                    // Look for matching options after typing
                    optionElements = driver.findElements(By.xpath(optionsXpath));
                    System.out.println("After typing, found " + optionElements.size() + " options");
                    
                } catch (Exception e) {
                    System.out.println("No input field found in Type combobox");
                }
            }
            
            // Try to select the value if options are available
            if (optionElements.size() > 0) {
                selectOption(value);
            } else {
                System.out.println("No Type options available, skipping Type selection");
            }
            
        } catch (Exception e) {
            System.err.println("Error selecting Type with empty options: " + e.getMessage());
            throw new RuntimeException("Failed to select Type value", e);
        }
    }
}
