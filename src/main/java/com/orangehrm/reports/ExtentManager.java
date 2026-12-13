package com.orangehrm.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.nio.file.Files;
import java.nio.file.Path;

public final class ExtentManager {
    private static ExtentReports extent;

    private ExtentManager() {}

    public static synchronized ExtentReports getInstance() {
        if (extent == null) {
            try {
                Files.createDirectories(Path.of("test-output"));
                ExtentSparkReporter spark =
                        new ExtentSparkReporter("test-output/ExtentReport.html");
                spark.config().setDocumentTitle("OrangeHRM Automation Report");
                spark.config().setReportName("OrangeHRM End-to-End Test Results");
                spark.config().setTheme(Theme.STANDARD);

                extent = new ExtentReports();
                extent.attachReporter(spark);
                extent.setSystemInfo("Application", "OrangeHRM Open Source Demo");
                extent.setSystemInfo("Automation", "Java, Selenium, TestNG, POM");
            } catch (Exception e) {
                throw new RuntimeException("Unable to initialize ExtentReports", e);
            }
        }
        return extent;
    }
}
