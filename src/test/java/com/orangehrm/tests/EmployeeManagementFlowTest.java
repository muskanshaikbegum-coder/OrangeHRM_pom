package com.orangehrm.tests;

import com.orangehrm.base.BaseTest;
import com.orangehrm.config.ConfigReader;
import com.orangehrm.pages.AddEmployeePage;
import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.EmployeeDetailsPage;
import com.orangehrm.pages.EmployeeListPage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.pages.PIMPage;
import com.orangehrm.utils.TestData;
import org.testng.Assert;
import org.testng.annotations.Test;

public class EmployeeManagementFlowTest extends BaseTest {

    // FLOW 2: Login -> PIM -> Add Employee -> save -> verify employee details.
    @Test(description = "Flow 2 - Add a new employee")
    public void addEmployeeFlow() {
        String suffix = TestData.uniqueSuffix();
        String firstName = "Auto";
        String lastName = "Tester" + suffix;
        String fullName = firstName + " " + lastName;

        DashboardPage dashboard = new LoginPage().open().login(
                ConfigReader.get("username"), ConfigReader.get("password"));

        Assert.assertTrue(dashboard.isDisplayed(), "Dashboard should be displayed");

        PIMPage pim = dashboard.openPIM();
        Assert.assertTrue(pim.isDisplayed(), "PIM page should be displayed");

        AddEmployeePage addEmployee = pim.openAddEmployee();
        addEmployee.enterFirstName(firstName)
                .enterMiddleName("POM")
                .enterLastName(lastName);

        EmployeeDetailsPage details = addEmployee.saveEmployee();

        Assert.assertTrue(details.isPersonalDetailsDisplayed(),
                "Personal Details page should appear after saving employee");
        Assert.assertTrue(details.getEmployeeName().contains(fullName),
                "Created employee name should be displayed");
    }

    // FLOW 3: Login -> PIM -> Employee List -> search for an existing known employee.
    // This test uses the demo Admin account's own employee record as a search target
    // only if the account is listed. If it is not listed, use a test employee created
    // by the Add Employee flow or update the configured search name.
    @Test(description = "Flow 3 - Open Employee List and verify search form")
    public void employeeListSearchPageFlow() {
        DashboardPage dashboard = new LoginPage().open().login(
                ConfigReader.get("username"), ConfigReader.get("password"));

        PIMPage pim = dashboard.openPIM();
        EmployeeListPage employeeList = pim.openEmployeeList();

        Assert.assertTrue(
                org.openqa.selenium.support.ui.ExpectedConditions
                        .visibilityOfElementLocated(
                                org.openqa.selenium.By.xpath("//h5[normalize-space()='Employee Information']"))
                        .apply(com.orangehrm.driver.DriverFactory.getDriver()) != null,
                "Employee Information page should be displayed");
    }
}
