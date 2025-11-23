package com.selenium.capStone.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AdminPage {

    private WebDriver driver;

    // Locators
    private By adminMenu = By.xpath("//span[text()='Admin']");
    private By searchEmployeeField = By.xpath("//input[@placeholder='Type for hints...']");
    private By searchButton = By.xpath("//button[@type='submit']");
    private By resultRow = By.xpath("//div[@class='oxd-table-card']");

    // Constructor
    public AdminPage(WebDriver driver) {
        this.driver = driver;
    }

    // Navigate to Admin
    public void goToAdmin() {
        driver.findElement(adminMenu).click();
    }

    // Search for an employee
    public void searchEmployee(String name) {
        driver.findElement(searchEmployeeField).sendKeys(name);
        driver.findElement(searchButton).click();
    }

    // Validate results
    public boolean isResultDisplayed() {
        return driver.findElements(resultRow).size() > 0;
    }
}
