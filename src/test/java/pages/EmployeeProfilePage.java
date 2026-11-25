package pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class EmployeeProfilePage {

    private WebDriver driver;
    private WebDriverWait wait;

    public EmployeeProfilePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public boolean isEmployeePreviewDisplayed(String employeeName) {
        try {
            By employeeDetails = By.xpath(
                "//*[normalize-space()='" + employeeName + "']"
            );

            return wait.until(
                ExpectedConditions.visibilityOfElementLocated(employeeDetails)
            ).isDisplayed();

        } catch (Exception e) {
            return false;
        }
    }
}
