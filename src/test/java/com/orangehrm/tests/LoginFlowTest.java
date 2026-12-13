package com.orangehrm.tests;

import com.orangehrm.base.BaseTest;
import com.orangehrm.config.ConfigReader;
import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginFlowTest extends BaseTest {

    // FLOW 1: Open OrangeHRM -> login with valid credentials -> verify dashboard.
    @Test(description = "Flow 1 - Login with valid credentials")
    public void validLoginFlow() {
        LoginPage loginPage = new LoginPage().open();
        DashboardPage dashboard = loginPage.login(
                ConfigReader.get("username"), ConfigReader.get("password"));

        Assert.assertTrue(dashboard.isDisplayed(),
                "Dashboard should appear after a successful login");
        Assert.assertEquals(dashboard.getHeaderText(), "Dashboard");
        Assert.assertTrue(dashboard.isPimMenuDisplayed(),
                "PIM menu should be available on the dashboard");
    }

    @Test(description = "Negative - Login with invalid password")
    public void invalidPasswordFlow() {
        LoginPage loginPage = new LoginPage().open();
        loginPage.login(ConfigReader.get("username"), "IncorrectPassword123");

        Assert.assertTrue(loginPage.getErrorMessage().contains("Invalid credentials"),
                "Invalid credentials message should be displayed");
    }
}
