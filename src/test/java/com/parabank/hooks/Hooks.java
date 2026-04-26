package com.parabank.hooks;

import com.parabank.utils.ConfigReader;
import com.parabank.utils.DriverManager;
import com.parabank.utils.ScreenshotUtil;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

/**
 * Hooks - Cucumber Before/After hooks for setup and teardown.
 */
public class Hooks {

    private final ConfigReader config = ConfigReader.getInstance();

    @Before(order = 1)
    public void setUp(Scenario scenario) {
        System.out.println("\n========================================");
        System.out.println("Starting Scenario: " + scenario.getName());
        System.out.println("Tags: " + scenario.getSourceTagNames());
        System.out.println("========================================");

        // Initialize the driver (reads browser from config)
        DriverManager.initDriver();

        System.out.println("Browser launched: " + config.getBrowser().toUpperCase());
    }

    @After(order = 1)
    public void tearDown(Scenario scenario) {
        System.out.println("\n========================================");
        System.out.println("Scenario: " + scenario.getName());
        System.out.println("Status: " + scenario.getStatus());
        System.out.println("========================================");

        // Take screenshot on failure
        if (scenario.isFailed() && config.isScreenshotOnFail()) {
            try {
                byte[] screenshot = ScreenshotUtil.captureScreenshotAsBytes(DriverManager.getDriver());
                scenario.attach(screenshot, "image/png", "Screenshot on Failure - " + scenario.getName());
                System.out.println("Screenshot captured for failed scenario: " + scenario.getName());
            } catch (Exception e) {
                System.err.println("Failed to capture screenshot: " + e.getMessage());
            }
        }

        // Quit driver
        DriverManager.quitDriver();
        System.out.println("Browser closed.");
    }
}
