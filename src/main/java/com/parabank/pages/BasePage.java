package com.parabank.pages;

import com.parabank.utils.ConfigReader;
import com.parabank.utils.DriverManager;
import com.parabank.utils.WaitUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

/**
 * BasePage - Parent class for all Page Object classes.
 * Contains reusable Selenium interactions.
 */
public abstract class BasePage {

    protected WebDriver driver;
    protected ConfigReader config;

    public BasePage() {
        this.driver = DriverManager.getDriver();
        this.config  = ConfigReader.getInstance();
        PageFactory.initElements(driver, this);
    }

    // ── Navigation ──────────────────────────────────────────
    public void navigateTo(String url) {
        driver.get(url);
    }

    public void navigateToBaseUrl() {
        driver.get(config.getBaseUrl());
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    // ── Element Interactions ────────────────────────────────
    public void click(WebElement element) {
        WaitUtil.waitForClickability(driver, element).click();
    }

    public void type(WebElement element, String text) {
        WaitUtil.waitForVisibility(driver, element).clear();
        element.sendKeys(text);
    }

    public String getText(WebElement element) {
        return WaitUtil.waitForVisibility(driver, element).getText().trim();
    }

    public boolean isDisplayed(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void selectByVisibleText(WebElement element, String text) {
        new Select(element).selectByVisibleText(text);
    }

    public void selectByValue(WebElement element, String value) {
        new Select(element).selectByValue(value);
    }

    public String getSelectedOption(WebElement element) {
        return new Select(element).getFirstSelectedOption().getText();
    }

    // ── JavaScript Utilities ────────────────────────────────
    public void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }

    public void jsClick(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    // ── Wait Utilities ──────────────────────────────────────
    public void waitForUrl(String urlFragment) {
        WaitUtil.waitForUrlContains(driver, urlFragment);
    }

    public WebElement waitForElement(By locator) {
        return WaitUtil.waitForVisibility(driver, locator);
    }
}
