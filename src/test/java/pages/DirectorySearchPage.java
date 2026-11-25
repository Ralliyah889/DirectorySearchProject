package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DirectorySearchPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By employeeName = By.xpath(
        "//label[normalize-space()='Employee Name']/following::input[1]"
    );

    private By searchButton = By.xpath(
        "//button[normalize-space()='Search']"
    );

    public DirectorySearchPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(25));
    }

    public void enterEmployeeName(String name) {

        WebElement input = wait.until(
            ExpectedConditions.visibilityOfElementLocated(employeeName)
        );

        input.clear();
        input.sendKeys(name);
    }

    public void selectEmployeeSuggestion(String employeeName) {

        By exactSuggestion = By.xpath(
            "//div[contains(@class,'oxd-autocomplete-option') " +
            "and normalize-space()='" + employeeName + "']"
        );

        WebElement suggestion = wait.until(
            ExpectedConditions.elementToBeClickable(exactSuggestion)
        );

        System.out.println(
            "Selected employee: " + suggestion.getText().trim()
        );

        suggestion.click();
    }

    public void clickSearch() {

        wait.until(
            ExpectedConditions.elementToBeClickable(searchButton)
        ).click();
    }

    public void searchByEmployeeName(String name) {

        String firstName = name.trim().split("\\s+")[0];

        // Enter first name to trigger autocomplete
        enterEmployeeName(firstName);

        // Select the exact employee from suggestions
        selectEmployeeSuggestion(name.trim());

        // Click Search after selecting the employee
        clickSearch();
    }
}
