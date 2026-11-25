# OrangeHRM Directory Search Automation Testing

## 1. Project Title
**OrangeHRM Directory Search Automation Testing (Software Testing Mini Project)**

## 2. Project Introduction
This project implements a UI test automation suite for the **Directory module** of the OrangeHRM web application using **Java 17**, **Selenium WebDriver 4.27.0**, **TestNG 7.10.2**, **Maven**, **Page Object Model (POM)**, **TestNG DataProvider**, **Explicit Waits (`WebDriverWait` + `ExpectedConditions`)**, and **Extent Reports**.

The project follows the Page Object Model architecture and uses the provided framework components (`BaseTest`, `LoginPage`, `NavigationBar`, `DriverFactory`, and `ExtentManager`). It introduces three business Page Objects (`DirectorySearchPage`, `DirectoryResultPage`, and `EmployeeProfilePage`) along with one main TestNG test class (`DirectorySearchTest`).

## 3. Project Objectives
- Automate the employee search functionality in the OrangeHRM Directory module.
- Search for employees using their names.
- Handle dynamic autocomplete suggestions before performing a search.
- Verify that the searched employee appears in the directory results.
- Verify that the employee details preview is displayed.
- Implement Page Object Model (POM) for better code organization and reusability.
- Use explicit waits to handle dynamic web elements and reduce synchronization issues.
- Execute data-driven tests using TestNG `@DataProvider`.
- Generate test execution reports using Extent Reports.

## 4. Application Under Test (AUT)
- **URL:** https://opensource-demo.orangehrmlive.com/
- **Module:** Directory — Employee Search
- **Demo Admin Credentials:** `Admin` / `admin123`

## 5. Technology Stack

| Component | Technology / Version |
| :--- | :--- |
| Programming Language | Java 17 |
| Browser Automation | Selenium WebDriver `4.27.0` |
| Test Framework | TestNG `7.10.2` |
| Build & Dependency Tool | Apache Maven |
| Reporting | Extent Reports `5.1.2` |
| Design Pattern | Page Object Model (POM) |
| Synchronization | WebDriverWait and ExpectedConditions |
| Browser | Google Chrome |

## 6. Framework Architecture

1. **Driver and Reporting Layer (`utils`):**
   - `DriverFactory`: Handles WebDriver initialization and browser management.
   - `ExtentManager`: Configures Extent Reports and manages test report entries.

2. **Base Test Layer (`base`):**
   - `BaseTest`: Provides common test setup, launches the OrangeHRM application, handles login, and manages the test lifecycle.

3. **Page Object Layer (`pages`):**
   - Framework Page Objects: `LoginPage`, `NavigationBar`.
   - Business Page Objects (exactly 3): `DirectorySearchPage`, `DirectoryResultPage`, and `EmployeeProfilePage`.

4. **Test Layer (`tests`):**
   - `DirectorySearchTest`: Extends `BaseTest` and contains TestNG test methods, DataProvider, and assertions for directory search verification.

## 7. Folder Structure

```text
directorysearch/
├── pom.xml
├── testng.xml
├── README.md
└── src/
    └── test/
        └── java/
            ├── base/
            │   └── BaseTest.java
            │
            ├── pages/
            │   ├── LoginPage.java
            │   ├── NavigationBar.java
            │   ├── DirectorySearchPage.java
            │   ├── DirectoryResultPage.java
            │   └── EmployeeProfilePage.java
            │
            ├── tests/
            │   └── DirectorySearchTest.java
            │
            └── utils/
                ├── DriverFactory.java
                └── ExtentManager.java
```

## 8. Explanation of the Three Business Page Objects

1. **`DirectorySearchPage.java` (`pages.DirectorySearchPage`):**
   - Contains the locators and methods required to interact with the employee name search field and Search button.
   - Enters the employee's first name to trigger the autocomplete functionality.
   - Waits for the exact employee suggestion to become clickable.
   - Selects the matching employee suggestion before clicking Search.
   - Uses explicit waits to handle dynamically loaded autocomplete suggestions.

2. **`DirectoryResultPage.java` (`pages.DirectoryResultPage`):**
   - Handles verification of the Directory page after a search.
   - Checks whether the searched employee is displayed in the search results.
   - Provides a method to click the employee entry when required.

3. **`EmployeeProfilePage.java` (`pages.EmployeeProfilePage`):**
   - Handles verification of the employee details preview.
   - Checks whether the selected employee's name is visible in the details preview.
   - Uses explicit waits to verify the visibility of the employee details.

## 9. Explanation of `DirectorySearchTest.java`

`DirectorySearchTest` extends `BaseTest` and coordinates the directory search workflow using the three business Page Objects.

The test:
- Navigates to the Directory module.
- Performs employee searches using the `DirectorySearchPage`.
- Verifies the Directory page and employee search results using the `DirectoryResultPage`.
- Verifies the employee details preview using the `EmployeeProfilePage`.
- Uses TestNG assertions to validate the expected results.
- Logs successful test execution using `ExtentManager`.

## 10. Explanation of TestNG

TestNG is used as the test execution framework. It provides annotations and features such as:
- `@Test` — Executes the test method.
- `@DataProvider` — Supplies multiple employee names to the test method.
- `@BeforeMethod` and `@AfterMethod` — Used for test setup and teardown through the base framework.
- `Assert.assertTrue()` — Verifies expected application behaviour.
- `testng.xml` — Defines the TestNG test suite.

## 11. Explanation of DataProvider

The `employeeData()` method supplies three employee names for data-driven testing:

1. Bala Kumar Ravi
2. Rebecca Harmony
3. Radha Gupta

The same test method executes separately for each employee name, avoiding the need to write multiple test methods for the same search functionality.

## 12. Explanation of Explicit Waits

Explicit waits are implemented using Selenium's `WebDriverWait` and `ExpectedConditions`.

The project uses conditions such as:
- `visibilityOfElementLocated()` — Waits until an element becomes visible.
- `elementToBeClickable()` — Waits until an element can be clicked.

These waits are particularly important for the employee autocomplete feature because suggestions are loaded dynamically after entering a name.

## 13. Explanation of Assertions

TestNG assertions are used to verify the expected outcomes of the automation tests.

The project validates:
- Whether the Directory page remains displayed after searching.
- Whether the searched employee appears in the results.
- Whether the employee details preview is displayed.

`Assert.assertTrue()` is used to ensure that the expected conditions are satisfied.

## 14. Explanation of Extent Reports

Extent Reports is used to maintain an HTML test execution report.

- `ExtentManager` manages the report configuration.
- Test execution results are logged using the Extent Reports instance.
- Successful directory search executions are recorded in the report.

## 15. Test Case Summary

| Test Case ID | Test Scenario | Type |
| :--- | :--- | :--- |
| TC01 | Search for Bala Kumar Ravi in the Directory | Positive |
| TC02 | Search for Rebecca Harmony in the Directory | Positive |
| TC03 | Search for Radha Gupta in the Directory | Positive |
| TC04 | Verify that the Directory page remains displayed after searching | Functional Verification |
| TC05 | Verify that the searched employee appears in the results | Functional Verification |
| TC06 | Verify that the employee details preview is displayed | Functional Verification |

## 16. Installation Instructions

1. Install **Java JDK 17 or above**.
2. Install **Apache Maven**.
3. Install **Google Chrome**.
4. Ensure an active internet connection to access OrangeHRM and download Maven dependencies.

## 17. Maven Execution Commands

- **Clean previous build files and execute tests:**
  ```bash
  mvn clean test
  ```

- **Compile the test source code:**
  ```bash
  mvn test-compile
  ```

## 18. Test Execution Results

The project was successfully executed using Maven.

**Latest successful execution:**
- Total TestNG invocations: 3
- Passed: 3
- Failed: 0
- Errors: 0
- Skipped: 0
- Build Status: `BUILD SUCCESS`

## 19. Conclusion

The project demonstrates the automation of the OrangeHRM Employee Directory Search functionality using Java, Selenium WebDriver, TestNG, and Maven.

By implementing the Page Object Model, explicit waits, data-driven testing, assertions, and Extent Reports, the project provides a structured and reusable approach to web application test automation.