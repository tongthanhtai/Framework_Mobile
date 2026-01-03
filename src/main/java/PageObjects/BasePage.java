package PageObjects;

import commons.HookMobile;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage extends HookMobile {
    private final AppiumDriver driver;
    private final WebDriverWait wait;
    public By processBar = By.xpath("//android.widget.ProgressBar");

    public BasePage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    public void waitForProcess() {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(processBar));
    }
}
