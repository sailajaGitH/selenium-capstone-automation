package com.selenium.capStone.listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.selenium.capStone.base.BaseClass;
import com.selenium.capStone.utils.ExtentManager;
import com.selenium.capStone.utils.ExtentTestManager;

public class TestListener extends BaseClass implements ITestListener {

    private static ExtentReports extent = ExtentManager.getInstance();

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest test = extent.createTest(result.getMethod().getMethodName());
        ExtentTestManager.setTest(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentTestManager.getTest().log(Status.PASS, "Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTestManager.getTest().log(Status.FAIL, "Test Failed");
        ExtentTestManager.getTest().log(Status.FAIL, result.getThrowable());

        // Capture Screenshot
        String screenshotPath = takeScreenshot(result.getMethod().getMethodName());
        try {
            ExtentTestManager.getTest().addScreenCaptureFromPath(screenshotPath);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTestManager.getTest().log(Status.SKIP, "Test Skipped");
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }
}
/*
 ✔ Create a new ExtentTest for each test
✔ Log PASS / FAIL / SKIP
✔ Capture screenshot on failure
✔ Attach screenshot to Extent Report
✔ Flush the report after all tests finish

Event	Action
onTestStart	Creates a new ExtentTest node
onTestSuccess	Logs green PASS status
onTestFailure	Logs red FAIL + error + screenshot
onTestSkipped	Logs SKIP
onFinish	Writes HTML report to disk

This listener ties your entire reporting framework together.
 */

