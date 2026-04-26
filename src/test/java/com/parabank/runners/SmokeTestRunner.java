package com.parabank.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

/**
 * SmokeTestRunner - Runs only @Smoke tagged scenarios.
 */
@CucumberOptions(
    features  = "src/test/resources/features",
    glue      = {"com.parabank.stepdefs", "com.parabank.hooks"},
    tags      = "@Smoke",
    plugin    = {
        "pretty",
        "html:reports/smoke-reports/smoke-report.html",
        "json:reports/smoke-reports/smoke.json",
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
    },
    monochrome = true
)
public class SmokeTestRunner extends AbstractTestNGCucumberTests {
}
