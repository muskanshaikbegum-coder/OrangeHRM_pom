package com.orangehrm.pages;

import com.orangehrm.config.ConfigReader;
import com.orangehrm.driver.DriverFactory;
import com.orangehrm.utils.WaitUtils;
import org.openqa.selenium.By;

public class LoginPage {
    private final By username = By.name("username");
    private final By password = By.name("password");
    private final By loginButton = By.cssSelector("button[type='submit']");
    private final By loginTitle = By.cssSelector(".orangehrm-login-title");
    private final By errorMessage = By.cssSelector(".oxd-alert-content-text");

    public LoginPage open() {
        DriverFactory.getDriver().get(ConfigReader.get("baseUrl"));
        WaitUtils.visible(username);
        return this;
    }

    public LoginPage enterUsername(String value) {
        var field = WaitUtils.visible(username);
        field.clear();
        field.sendKeys(value);
        return this;
    }

    public LoginPage enterPassword(String value) {
        var field = WaitUtils.visible(password);
        field.clear();
        field.sendKeys(value);
        return this;
    }

    public void clickLogin() {
        WaitUtils.clickable(loginButton).click();
    }

    public DashboardPage login(String user, String pass) {
        enterUsername(user);
        enterPassword(pass);
        clickLogin();
        return new DashboardPage();
    }

    public boolean isLoginPageDisplayed() {
        return WaitUtils.isVisible(loginTitle);
    }

    public String getErrorMessage() {
        return WaitUtils.visible(errorMessage).getText();
    }
}
