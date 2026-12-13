package com.orangehrm.pages;

import com.orangehrm.utils.WaitUtils;
import org.openqa.selenium.By;

public class PIMPage {
    private final By addEmployeeTab = By.xpath("//a[normalize-space()='Add Employee']");
    private final By employeeListTab = By.xpath("//a[normalize-space()='Employee List']");
    private final By pimHeader = By.xpath("//h6[normalize-space()='PIM']");

    public boolean isDisplayed() {
        return WaitUtils.isVisible(pimHeader);
    }

    public AddEmployeePage openAddEmployee() {
        WaitUtils.clickable(addEmployeeTab).click();
        WaitUtils.urlContains("/pim/addEmployee");
        return new AddEmployeePage();
    }

    public EmployeeListPage openEmployeeList() {
        WaitUtils.clickable(employeeListTab).click();
        WaitUtils.urlContains("/pim/viewEmployeeList");
        return new EmployeeListPage();
    }
}
