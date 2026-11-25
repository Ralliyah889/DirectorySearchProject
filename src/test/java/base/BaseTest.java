package base;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import pages.LoginPage;
import utils.DriverFactory;
import utils.ExtentManager;
import java.lang.reflect.Method;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp(Method method) {
        ExtentManager.createTest(method.getName());

        driver = DriverFactory.getDriver();
        driver.get("https://opensource-demo.orangehrmlive.com");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAsAdmin();

        ExtentManager.getTest().info("Successfully logged in to OrangeHRM");
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (result.getStatus() == ITestResult.SUCCESS) {
            ExtentManager.getTest().pass("Test passed");
        } else if (result.getStatus() == ITestResult.FAILURE) {
            ExtentManager.getTest().fail(result.getThrowable());
        } else {
            ExtentManager.getTest().skip("Test skipped");
        }

        DriverFactory.quitDriver();
        ExtentManager.flush();
    }
}
