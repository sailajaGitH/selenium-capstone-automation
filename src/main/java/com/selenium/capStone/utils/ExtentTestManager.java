package com.selenium.capStone.utils;

import com.aventstack.extentreports.ExtentTest;

public class ExtentTestManager {

    private static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

    public static ExtentTest getTest() {
        return extentTest.get();
    }

    public static void setTest(ExtentTest test) {
        extentTest.set(test);
    }
}
/*
Stores a separate ExtentTest object for every test method

Thread-safe (using ThreadLocal)

Listener will call setTest()

Tests will use getTest() to log info
*/