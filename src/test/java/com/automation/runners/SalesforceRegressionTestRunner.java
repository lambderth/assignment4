package com.automation.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

/**
 * Regression test runner for Salesforce Account Management tests
 * Runs all regression tests for comprehensive validation
 */
@CucumberOptions(
        features = "src/test/resources/features/SalesforceAccount.feature",
        glue = {
                "com.automation.stepdefinitions",
                "com.automation.framework.base"
        },
        plugin = {
                "pretty",
                "html:target/cucumber-reports/salesforce-regression-html-report",
                "json:target/cucumber-reports/salesforce-regression-json-report.json",
                "junit:target/cucumber-reports/salesforce-regression-junit-report.xml",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        },
        tags = "@core",
        monochrome = true,
        dryRun = false
)
public class SalesforceRegressionTestRunner extends AbstractTestNGCucumberTests {
    
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
