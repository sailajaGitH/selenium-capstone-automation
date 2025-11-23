package com.selenium.capStone.base;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

    public static WebDriver driver;
    public static Properties prop;
    public static Logger logger;

    // Load config + logger in constructor
    public BaseClass() {
        try {
            logger = LogManager.getLogger("AutomationLogger");

            prop = new Properties();
            FileInputStream ip = new FileInputStream(
                    System.getProperty("user.dir") + "/src/main/resources/config.properties");
            prop.load(ip);

            logger.info("Loaded config.properties successfully.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Initialize Browser
    public void launchBrowser() {

        String browserName = prop.getProperty("browser");
        boolean isHeadless = Boolean.parseBoolean(prop.getProperty("headless"));

        logger.info("Launching Browser: " + browserName);

        if (browserName.equalsIgnoreCase("chrome")) {

            ChromeOptions options = new ChromeOptions();
            if (isHeadless) {
                options.addArguments("--headless=new");
            }

            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver(options);
        }

        // Browser Settings
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(
                Duration.ofSeconds(Integer.parseInt(prop.getProperty("implicitWait"))));
        driver.manage().timeouts().pageLoadTimeout(
                Duration.ofSeconds(Integer.parseInt(prop.getProperty("pageLoadTimeout"))));

        String appUrl = prop.getProperty("url");
        driver.get(appUrl);

        logger.info("Navigated to URL: " + appUrl);
    }

    // Quit browser
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            logger.info("Browser closed successfully.");
        }
    }

    // Screenshot Utility
    public String takeScreenshot(String testName) {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String path = System.getProperty("user.dir") + "/screenshots/" + testName + ".png";

        try {
            FileUtils.copyFile(src, new File(path));
        } catch (IOException e) {
            e.printStackTrace();
        }
        return path;
    }
}

/*Loads config.properties
✔ Initializes WebDriver using WebDriverManager
✔ Supports headless mode
✔ Maximizes browser and sets waits
✔ Logs actions using Log4j2
✔ Provides screenshot method
✔ Provides tearDown method*/