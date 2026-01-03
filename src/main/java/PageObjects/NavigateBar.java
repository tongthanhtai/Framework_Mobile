package PageObjects;

import commons.HookMobile;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class NavigateBar extends HookMobile {
    public By sigInFreeBtn = By.id("com.android.chrome:id/signin_fre_dismiss_button");
    public By moreBtn = By.xpath("//android.widget.Button[@resource-id=\"com.android.chrome:id/more_button\"]");
    public By gotItBtn = By.xpath("//android.widget.Button[@resource-id=\"com.android.chrome:id/ack_button\"]");
    public By urlBar = By.id("com.android.chrome:id/url_bar");
    private AppiumDriver driver;
    private WebDriverWait wait;

    public NavigateBar(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(50));
    }

    public void clickSiginFreeBtn() {
        WebElement signInFreeButton = wait.until(ExpectedConditions.visibilityOfElementLocated((sigInFreeBtn)));
        signInFreeButton.click();
    }
    public void clickMoreBtn() {
        WebElement moreButton = wait.until(ExpectedConditions.visibilityOfElementLocated((moreBtn)));
        moreButton.click();
    }

    public void clickGoiItBtn() {
        WebElement gotItButton = wait.until(ExpectedConditions.visibilityOfElementLocated((gotItBtn)));
        gotItButton.click();
    }

    public String getUrlBar() {
        WebElement getUrlBar = wait.until(ExpectedConditions.visibilityOfElementLocated((urlBar)));
        return getUrlBar.getText().substring(10);
    }
}
