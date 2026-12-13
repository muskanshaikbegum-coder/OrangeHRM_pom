package com.orangehrm.pages;

import com.orangehrm.utils.WaitUtils;
import org.openqa.selenium.By;

public class AddEmployeePage {
    private final By firstName = By.name("firstName");
    private final By middleName = By.name("middleName");
    private final By lastName = By.name("lastName");
    private final By saveButton = By.cssSelector("button[type='submit']");
    private final By personalDetailsHeader =
            By.xpath("//h6[normalize-space()='Personal Details']");

    public AddEmployeePage enterFirstName(String value) {
        var field = WaitUtils.visible(firstName);
        field.clear();
        field.sendKeys(value);
        return this;
    }

    public AddEmployeePage enterMiddleName(String value) {
        var field = WaitUtils.visible(middleName);
        field.clear();
        field.sendKeys(value);
        return this;
    }

    public AddEmployeePage enterLastName(String value) {
        var field = WaitUtils.visible(lastName);
        field.clear();
        field.sendKeys(value);
        return this;
    }

    public EmployeeDetailsPage saveEmployee() {
        WaitUtils.clickable(saveButton).click();
        WaitUtils.visible(personalDetailsHeader);
        return new EmployeeDetailsPage();
    }
}
