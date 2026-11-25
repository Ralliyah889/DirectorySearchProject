package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pages.NavigationBar;
import pages.DirectorySearchPage;
import pages.DirectoryResultPage;
import pages.EmployeeProfilePage;
import utils.ExtentManager;

public class DirectorySearchTest extends BaseTest {

    @DataProvider(name = "employeeData")
    public Object[][] employeeData() {
        return new Object[][] {
            {"bala kumar ravi"},
            {"Rebecca Harmony"},
            {"Radha Gupta"}
        };
    }

    @Test(dataProvider = "employeeData")
    public void verifyDirectorySearch(String employeeName) {

        NavigationBar navigation = new NavigationBar(driver);
        DirectorySearchPage searchPage = new DirectorySearchPage(driver);
        DirectoryResultPage resultPage = new DirectoryResultPage(driver);
        EmployeeProfilePage profilePage = new EmployeeProfilePage(driver);

        navigation.openDirectory();

        searchPage.searchByEmployeeName(employeeName);

        Assert.assertTrue(
            resultPage.isDirectoryPageDisplayed(),
            "Directory page should remain displayed after search"
        );

        Assert.assertTrue(
            resultPage.isEmployeeDisplayed(employeeName),
            "Employee should appear in search results: " + employeeName
        );

        resultPage.clickEmployee(employeeName);

        Assert.assertTrue(
            profilePage.isEmployeePreviewDisplayed(employeeName),
            "Employee details preview should be displayed for: " + employeeName
        );

        ExtentManager.getTest().pass(
            "Directory search and employee details preview verified for: "
            + employeeName
        );
    }
}
