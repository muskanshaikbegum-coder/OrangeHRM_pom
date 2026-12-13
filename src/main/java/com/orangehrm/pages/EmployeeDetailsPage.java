package com.orangehrm.pages;

import com.orangehrm.utils.WaitUtils;
import org.openqa.selenium.By;

public class EmployeeDetailsPage {
    private final By personalDetailsHeader =
            By.xpath("//h6[normalize-space()='Personal Details']");
    private final By employeeNameHeader = By.cssSelector(".orangehrm-edit-employee-name");

    public boolean isPersonalDetailsDisplayed() {
        return WaitUtils.isVisible(personalDetailsHeader);
    }

    public String getEmployeeName() {
        return WaitUtils.visible(employeeNameHeader).getText();
    }
}
