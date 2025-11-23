package com.selenium.capStone.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getInstance() {
        if (extent == null) {
            createInstance();
        }
        return extent;
    }

    public static ExtentReports createInstance() {

        String reportPath = System.getProperty("user.dir") + "/reports/CapstoneReport.html";

        ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);

        // Load external config
      //  spark.loadXMLConfig(System.getProperty("user.dir") + "/src/main/resources/extent-config.xml");
        
        try {
            spark.loadXMLConfig(System.getProperty("user.dir") + "/src/main/resources/extent-config.xml");
        } catch (Exception e) {
            e.printStackTrace();
        }

        spark.config().setTheme(Theme.STANDARD);
        spark.config().setReportName("Capstone Automation Report");
        spark.config().setDocumentTitle("Automation Execution Report");

        extent = new ExtentReports();
        extent.attachReporter(spark);

        // System information
        extent.setSystemInfo("Tester", "Hima");
        extent.setSystemInfo("Environment", "QA");
        extent.setSystemInfo("Browser", "Chrome");

        return extent;
    }
}


/*
Initialize the ExtentReports engine

Attach the Spark HTML reporter

Load the extent-config.xml

Set system information (browser, environment, tester name)
*/