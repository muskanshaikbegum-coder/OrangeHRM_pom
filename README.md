# OrangeHRM Selenium POM Automation

This repository contains a Java Selenium WebDriver automation project using Page Object Model, Maven, TestNG and ExtentReports.

## Implemented end-to-end flows

1. **Valid login:** Open OrangeHRM, sign in, verify Dashboard and PIM navigation.
2. **Add employee:** Sign in, navigate to PIM > Add Employee, enter employee details, save, and verify the employee details page.
3. **Employee list navigation:** Sign in, navigate to PIM > Employee List, and verify the Employee Information page.
4. **Logout:** Sign in, open the user menu, select Logout, and verify the login page.
5. **Negative login:** Attempt login with an invalid password and verify the error message.

## Stack

- Java 17
- Selenium WebDriver 4
- Maven
- TestNG
- Page Object Model
- ExtentReports
- WebDriverManager

## Prerequisites

Install JDK 17+, Maven 3.8+, and Chrome or Firefox.

Check:

```bash
java -version
mvn -version
```

## Run

From the project root:

```bash
mvn clean test
```

Run with Firefox:

```bash
mvn clean test -Dbrowser=firefox
```

Run headless by changing `headless=true` in `src/test/resources/config.properties`.

## Reports

- HTML report: `test-output/ExtentReport.html`
- Failure screenshots: `test-output/screenshots/`

## Demo credentials

The configuration currently uses the commonly published OrangeHRM demo credentials (`Admin` / `admin123`) at `https://opensource-demo.orangehrmlive.com/`. This is a shared public demo; its credentials, data and availability may change. Verify the current credentials if login fails.

## Project layout

```text
orangehrm-pom-full/
├── pom.xml
├── testng.xml
├── README.md
├── .gitignore
└── src/
    ├── main/java/com/orangehrm/
    │   ├── config/ConfigReader.java
    │   ├── driver/DriverFactory.java
    │   ├── pages/
    │   │   ├── LoginPage.java
    │   │   ├── DashboardPage.java
    │   │   ├── PIMPage.java
    │   │   ├── AddEmployeePage.java
    │   │   ├── EmployeeDetailsPage.java
    │   │   └── EmployeeListPage.java
    │   ├── reports/
    │   │   ├── ExtentManager.java
    │   │   └── ExtentTestManager.java
    │   └── utils/
    │       ├── WaitUtils.java
    │       ├── ScreenshotUtils.java
    │       └── TestData.java
    └── test/
        ├── java/com/orangehrm/
        │   ├── base/BaseTest.java
        │   ├── listeners/TestListener.java
        │   └── tests/
        │       ├── LoginFlowTest.java
        │       ├── EmployeeManagementFlowTest.java
        │       └── LogoutFlowTest.java
        └── resources/config.properties
```

## Push to GitHub

Create an empty GitHub repository, then run these commands in the project root:

```bash
git init
git add .
git commit -m "Add OrangeHRM Selenium POM automation"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/orangehrm-pom-full.git
git push -u origin main
```

Replace `YOUR_USERNAME` and the repository URL with your own GitHub details.

## Notes

- Page locators and page actions are kept in page classes.
- Test methods contain the scenario flow and assertions.
- Explicit waits are used instead of fixed sleeps.
- The Add Employee test creates a new demo employee each time. The public demo may retain or reset records unpredictably.
- The Employee List test verifies navigation and page availability; it does not depend on a hard-coded employee record.
