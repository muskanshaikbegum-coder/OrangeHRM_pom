package com.orangehrm.pages;

import com.orangehrm.utils.WaitUtils;
import org.openqa.selenium.By;

public class EmployeeListPage {
    private final By employeeNameInput =
            By.xpath("//label[normalize-space()='Employee Name']/../following-sibling::div//input");
    private final By searchButton = By.xpath("//button[normalize-space()='Search']");
    private final By resetButton = By.xpath("//button[normalize-space()='Reset']");
    private final By resultRows = By.cssSelector(".oxd-table-body .oxd-table-row");
    private final By noRecords = By.xpath("//*[contains(normalize-space(),'No Records Found')]");

    public EmployeeListPage enterEmployeeName(String name) {
        var input = WaitUtils.visible(employeeNameInput);
        input.clear();
        input.sendKeys(name);
        return this;
    }

    public EmployeeListPage search() {
        WaitUtils.clickable(searchButton).click();
        return this;
    }

    public EmployeeListPage reset() {
        WaitUtils.clickable(resetButton).click();
        return this;
    }

    public boolean hasMatchingEmployee(String employeeName) {
        try {
            // Search results are rendered in the table. Match the employee's displayed name.
            return WaitUtils.visible(resultRows).getText().contains(employeeName);
        } catch (Exception e) {
            return false;
        }
    }

    public boolean hasNoRecordsMessage() {
        return WaitUtils.isVisible(noRecords);
    }
}
