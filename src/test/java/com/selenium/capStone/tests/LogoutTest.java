package com.selenium.capStone.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.selenium.capStone.base.TestBase;
import com.selenium.capStone.pages.DashboardPage;
import com.selenium.capStone.pages.LoginPage;

public class LogoutTest extends TestBase {

    @Test
    public void logoutTest() {

        // Login first
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername(prop.getProperty("username"));
        loginPage.enterPassword(prop.getProperty("password"));
        loginPage.clickLogin();

        // Dashboard page
        DashboardPage dashboardPage = new DashboardPage(driver);
        Assert.assertTrue(dashboardPage.isDashboardDisplayed(),
                "Login failed — cannot start logout test!");

        // Logout
        dashboardPage.clickProfileIcon();
        dashboardPage.clickLogout();

        // Verify Login Page is displayed again
        Assert.assertTrue(driver.getCurrentUrl().contains("login"),
                "Logout unsuccessful — Login page not displayed.");

        System.out.println("Logout Test Passed Successfully!");
    }
}
