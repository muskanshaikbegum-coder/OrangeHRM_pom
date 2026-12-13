package com.orangehrm.tests;

import com.orangehrm.base.BaseTest;
import com.orangehrm.config.ConfigReader;
import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LogoutFlowTest extends BaseTest {

    // FLOW 4: Login -> open user menu -> Logout -> verify login page.
    @Test(description = "Flow 4 - Logout from OrangeHRM")
    public void logoutFlow() {
        DashboardPage dashboard = new LoginPage().open().login(
                ConfigReader.get("username"), ConfigReader.get("password"));

        Assert.assertTrue(dashboard.isDisplayed(), "Dashboard should be displayed before logout");

        LoginPage loginPage = dashboard.logout();
        Assert.assertTrue(loginPage.isLoginPageDisplayed(),
                "Login page should be displayed after logout");
    }
}
