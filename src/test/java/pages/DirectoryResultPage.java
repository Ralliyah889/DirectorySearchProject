package pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DirectoryResultPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public DirectoryResultPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public boolean isDirectoryPageDisplayed() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h6[normalize-space()='Directory']")
            )
        ).isDisplayed();
    }

    public boolean isEmployeeDisplayed(String employeeName) {
        By employee = By.xpath(
            "//*[normalize-space()='" + employeeName + "']"
        );

        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(employee)
        ).isDisplayed();
    }

    public void clickEmployee(String employeeName) {
        By employee = By.xpath(
            "//*[normalize-space()='" + employeeName + "']"
        );

        WebElement employeeElement = wait.until(
            ExpectedConditions.elementToBeClickable(employee)
        );

        employeeElement.click();
    }
}
