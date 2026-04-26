package com.parabank.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

/**
 * TestRunner - Cucumber TestNG Runner class.
 * Run this class to execute all BDD tests.
 *
 * Tags available:
 *   @Smoke        - Quick sanity tests
 *   @Regression   - Full regression suite
 *   @Login        - Login module only
 *   @Register     - Registration module only
 *   @OpenAccount  - Open Account module only
 *   @TransferFunds- Transfer Funds module only
 *   @BillPay      - Bill Payment module only
 *   @LoanRequest  - Loan module only
 *   @Transactions - Transaction search module only
 */
@CucumberOptions(
    features  = "src/test/resources/features",
    glue      = {"com.parabank.stepdefs", "com.parabank.hooks"},
    tags      = "@Regression or @Smoke",
    plugin    = {
        "pretty",
        "html:reports/cucumber-reports/cucumber-html-report.html",
        "json:reports/cucumber-reports/cucumber.json",
        "junit:reports/cucumber-reports/cucumber.xml",
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
    },
    monochrome = true,
    publish    = false
)
public class TestRunner extends AbstractTestNGCucumberTests {

    /**
     * Override to enable parallel execution via TestNG.
     * Set parallel = true in testng.xml to run scenarios in parallel.
     */
    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
