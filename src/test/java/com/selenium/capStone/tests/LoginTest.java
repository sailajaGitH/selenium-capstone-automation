package com.selenium.capStone.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.selenium.capStone.base.TestBase;
import com.selenium.capStone.pages.DashboardPage;
import com.selenium.capStone.pages.LoginPage;

public class LoginTest extends TestBase {

    @Test
    public void loginTest_ValidCredentials() {

        // Create Login Page object
        LoginPage loginPage = new LoginPage(driver);

        // Enter credentials from config.properties
        loginPage.enterUsername(prop.getProperty("username"));
        loginPage.enterPassword(prop.getProperty("password"));
        loginPage.clickLogin();

        // Dashboard page object
        DashboardPage dashboardPage = new DashboardPage(driver);

        // Validate successful login
        Assert.assertTrue(dashboardPage.isDashboardDisplayed(),
                "Dashboard is NOT displayed - Login failed!");

        System.out.println("Login Test Passed Successfully!");
    }
}

/*
✔ Opens browser via TestBase
✔ Navigates to OrangeHRM
✔ Uses LoginPage (POM)
✔ Enters username/password from config.properties
✔ Clicks login
✔ Uses DashboardPage (POM)
✔ Asserts Dashboard is visible
✔ Marks test passed
*/