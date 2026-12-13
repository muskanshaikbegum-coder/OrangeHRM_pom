package com.orangehrm.pages;

import com.orangehrm.utils.WaitUtils;
import org.openqa.selenium.By;

public class DashboardPage {
    private final By dashboardHeader = By.xpath("//h6[normalize-space()='Dashboard']");
    private final By pimMenu = By.xpath("//span[normalize-space()='PIM']");
    private final By userDropdown = By.cssSelector(".oxd-userdropdown-tab");
    private final By logoutLink = By.xpath("//a[normalize-space()='Logout']");

    public boolean isDisplayed() {
        return WaitUtils.isVisible(dashboardHeader);
    }

    public String getHeaderText() {
        return WaitUtils.visible(dashboardHeader).getText();
    }

    public boolean isPimMenuDisplayed() {
        return WaitUtils.isVisible(pimMenu);
    }

    public PIMPage openPIM() {
        WaitUtils.clickable(pimMenu).click();
        WaitUtils.urlContains("/pim");
        return new PIMPage();
    }

    public LoginPage logout() {
        WaitUtils.clickable(userDropdown).click();
        WaitUtils.clickable(logoutLink).click();
        return new LoginPage();
    }
}
