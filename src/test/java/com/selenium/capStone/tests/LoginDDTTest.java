package com.selenium.capStone.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.selenium.capStone.base.TestBase;
import com.selenium.capStone.pages.LoginPage;
import com.selenium.capStone.utils.ExcelUtil;

public class LoginDDTTest extends TestBase {

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        String path = System.getProperty("user.dir") + "/" + prop.getProperty("excelPath");
        return ExcelUtil.getData(path, "LoginData");
    }

    @Test(dataProvider = "loginData")
    public void loginDDT(String username, String password) {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();

        // If login is successful, dashboard URL contains "dashboard"
        if (driver.getCurrentUrl().contains("dashboard")) {
            System.out.println("Login successful for: " + username);
            Assert.assertTrue(true);
        } 
        else {
            // Login failed → error must be shown
            String error = loginPage.getErrorMessage();
            Assert.assertTrue(error.contains("Invalid credentials") 
                    || error.contains("Required"),
                    "Unexpected error message: " + error);
            System.out.println("Login failed for: " + username + " | Error: " + error);
        }
    }
}
/*
The test:

Reads credentials

Attempts login

If login succeeds → asserts dashboard

If login fails → reads error message

Marks PASS/FAIL accordingly

Logs everything in Extent Reports
*/