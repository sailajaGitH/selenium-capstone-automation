package com.selenium.capStone.base;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class TestBase extends BaseClass {

    public TestBase() {
        super();  // loads config + logger from BaseClass constructor
    }

    @BeforeMethod
    public void setUp() {
        launchBrowser();  // start browser before every test
    }

    @AfterMethod
    public void tearDownTest() {
        tearDown();  // quit browser after every test
    }
}


/*✔ Inherits BaseClass

So TestBase already has:

WebDriver

config

logger

screenshot method

✔ @BeforeMethod

Runs before every test → starts browser.

✔ @AfterMethod

Runs after every test → closes browser.

✔ All tests will extend TestBase
*/