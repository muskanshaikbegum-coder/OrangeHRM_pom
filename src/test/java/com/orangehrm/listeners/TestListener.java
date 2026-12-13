package com.orangehrm.listeners;

import com.aventstack.extentreports.Status;
import com.orangehrm.reports.ExtentManager;
import com.orangehrm.reports.ExtentTestManager;
import com.orangehrm.utils.ScreenshotUtils;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {
    @Override
    public void onTestStart(ITestResult result) {
        ExtentTestManager.setTest(
                ExtentManager.getInstance().createTest(result.getMethod().getMethodName()));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        if (ExtentTestManager.getTest() != null) {
            ExtentTestManager.getTest().log(Status.PASS, "Test passed");
        }
        ExtentTestManager.removeTest();
    }

    @Override
    public void onTestFailure(ITestResult result) {
        if (ExtentTestManager.getTest() != null) {
            ExtentTestManager.getTest().log(Status.FAIL, result.getThrowable());
            String screenshot = ScreenshotUtils.capture(result.getMethod().getMethodName());
            if (screenshot != null) {
                try {
                    ExtentTestManager.getTest().addScreenCaptureFromPath(screenshot);
                } catch (Exception ignored) {
                    // Keep the original test failure as the primary result.
                }
            }
        }
        ExtentTestManager.removeTest();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        if (ExtentTestManager.getTest() != null) {
            ExtentTestManager.getTest().log(Status.SKIP, "Test skipped");
        }
        ExtentTestManager.removeTest();
    }

    @Override
    public void onFinish(org.testng.ITestContext context) {
        ExtentManager.getInstance().flush();
    }
}
