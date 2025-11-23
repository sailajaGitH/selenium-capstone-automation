package com.selenium.capStone.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.selenium.capStone.base.TestBase;
import com.selenium.capStone.pages.AdminPage;
import com.selenium.capStone.pages.DashboardPage;
import com.selenium.capStone.pages.LoginPage;

public class SearchEmployeeTest extends TestBase {

    @Test
    public void searchEmployeeTest() {

        // Login first
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername(prop.getProperty("username"));
        loginPage.enterPassword(prop.getProperty("password"));
        loginPage.clickLogin();

        // Validate login success
        DashboardPage dp = new DashboardPage(driver);
        Assert.assertTrue(dp.isDashboardDisplayed(), "Login failed!");

        // Go to Admin and search
        AdminPage adminPage = new AdminPage(driver);
        adminPage.goToAdmin();

        adminPage.searchEmployee("Paul Collings");  // employee name available in demo

        // Validate search result
        Assert.assertTrue(adminPage.isResultDisplayed(),
                "Search result not displayed — employee not found!");

        System.out.println("Search Employee Test Passed!");
    }
}
