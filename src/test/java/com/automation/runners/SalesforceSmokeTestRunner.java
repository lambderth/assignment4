package com.automation.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

/**
 * Smoke test runner for Salesforce Account Management tests
 * Runs only smoke tests for quick validation
 */
@CucumberOptions(
        features = "src/test/resources/features/SalesforceAccount.feature",
        glue = {
                "com.automation.stepdefinitions",
                "com.automation.framework.base"
        },
        plugin = {
                "pretty",
                "html:target/cucumber-reports/salesforce-smoke-html-report",
                "json:target/cucumber-reports/salesforce-smoke-json-report.json",
                "junit:target/cucumber-reports/salesforce-smoke-junit-report.xml",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        },
        tags = "@core",
        monochrome = true,
        dryRun = false
)
public class SalesforceSmokeTestRunner extends AbstractTestNGCucumberTests {
    
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
