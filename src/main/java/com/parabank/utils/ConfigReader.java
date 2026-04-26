package com.parabank.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * ConfigReader - Reads configuration from config/config.properties
 * Singleton pattern ensures one instance throughout the test run.
 */
public class ConfigReader {

    private static Properties properties;
    private static ConfigReader instance;
    private static final String CONFIG_PATH = "config/config.properties";

    private ConfigReader() {
        loadProperties();
    }

    public static ConfigReader getInstance() {
        if (instance == null) {
            instance = new ConfigReader();
        }
        return instance;
    }

    private void loadProperties() {
        properties = new Properties();
        try (FileInputStream fis = new FileInputStream(CONFIG_PATH)) {
            properties.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties from: " + CONFIG_PATH, e);
        }
    }

    public String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null || value.trim().isEmpty()) {
            throw new RuntimeException("Property '" + key + "' not found in config.properties");
        }
        return value.trim();
    }

    public String getBaseUrl()           { return getProperty("base.url"); }
    public String getBrowser()           { return getProperty("browser"); }
    public boolean isHeadless()          { return Boolean.parseBoolean(getProperty("headless")); }
    public int getImplicitWait()         { return Integer.parseInt(getProperty("implicit.wait")); }
    public int getExplicitWait()         { return Integer.parseInt(getProperty("explicit.wait")); }
    public int getPageLoadTimeout()      { return Integer.parseInt(getProperty("page.load.timeout")); }
    public boolean isScreenshotOnFail()  { return Boolean.parseBoolean(getProperty("screenshot.on.failure")); }
    public String getReportsDir()        { return getProperty("reports.dir"); }
    public String getScreenshotsDir()    { return getProperty("screenshots.dir"); }
    public String getValidUsername()     { return getProperty("valid.username"); }
    public String getValidPassword()     { return getProperty("valid.password"); }
}
