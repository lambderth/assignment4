package com.automation.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

/**
 * Test runner for Salesforce Account Management tests
 */
@CucumberOptions(
        features = "src/test/resources/features/SalesforceAccount.feature",
        glue = {
                "com.automation.stepdefinitions",
                "com.automation.framework.base"
        },
        plugin = {
                "pretty",
                "html:target/cucumber-reports/salesforce-html-report",
                "json:target/cucumber-reports/salesforce-json-report.json",
                "junit:target/cucumber-reports/salesforce-junit-report.xml",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        },
        tags = "@core",
        monochrome = true,
        dryRun = false
)
public class SalesforceTestRunner extends AbstractTestNGCucumberTests {
    
    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
