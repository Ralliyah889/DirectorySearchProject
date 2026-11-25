package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class NavigationBar {
    private WebDriver driver;
    private WebDriverWait wait;

    public NavigationBar(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void openDirectory() {
        By directoryMenu = By.xpath("//span[normalize-space()='Directory']");

        wait.until(ExpectedConditions.elementToBeClickable(directoryMenu))
            .click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//h6[normalize-space()='Directory']")
        ));
    }

    public void openPIM() {
        clickMenu("PIM");
    }

    public void openAdmin() {
        clickMenu("Admin");
    }

    public void openLeave() {
        clickMenu("Leave");
    }

    public void openRecruitment() {
        clickMenu("Recruitment");
    }

    public void openMyInfo() {
        clickMenu("My Info");
    }

    private void clickMenu(String menuName) {
        By menu = By.xpath("//span[normalize-space()='" + menuName + "']");
        wait.until(ExpectedConditions.elementToBeClickable(menu)).click();
    }
}
