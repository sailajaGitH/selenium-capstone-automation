package com.selenium.capStone.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage {

    private WebDriver driver;

    // Locators
    private By dashboardHeader = By.xpath("//h6[text()='Dashboard']");
    private By profileIcon = By.cssSelector("img.oxd-userdropdown-img");
    private By logoutBtn = By.xpath("//a[text()='Logout']");

    // Constructor
    public DashboardPage(WebDriver driver) {
        this.driver = driver;
    }

    // Validate dashboard visibility
    public boolean isDashboardDisplayed() {
        return driver.findElement(dashboardHeader).isDisplayed();
    }

    // Click on user profile (top right corner)
    public void clickProfileIcon() {
        driver.findElement(profileIcon).click();
    }

    // Logout action
    public void clickLogout() {
        driver.findElement(logoutBtn).click();
    }
}


/*
 ✔ Validate successful login
✔ Navigate to profile icon
✔ Perform logout
✔ Used in testcases:

Login test

Logout test
 
 */
 