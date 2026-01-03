package PageObjects;

import commons.HookMobile;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginAndRegisterPage extends HookMobile {
    public By registerBtn = By.xpath("//android.widget.Button[@text=\"Đăng Ký\"]");
    public By loginBtn = By.xpath("//android.widget.Button[@text=\"Đăng Nhập\"]");
    public By usernameInput = By.xpath(
            "//android.view.View[@resource-id=\"__nuxt\"]/android.view.View[1]/android.view.View[1]/android.view.View/android.widget.EditText");
    public By passwordInput = By.xpath(
            "//android.view.View[@resource-id=\"__nuxt\"]/android.view.View[1]/android.view.View[2]/android.view.View/android.widget.EditText");
    public By confirmBtn = By.xpath("(//android.widget.Button[@text=\"Đăng Nhập\"])[2]");
    public By phoneNumberInput = By.xpath(
            "//android.view.View[@resource-id=\"__nuxt\"]/android.view.View[1]/android.view.View[3]/android.view.View/android.widget.EditText");
    public By backBtn = By.xpath("//android.widget.TextView[@text=\"\uEB3D\"]");
    public By logoutBtn = By.xpath("//android.widget.TextView[@text=\"Đăng Xuất\"]");
    public By confirmLogoutBtn = By.xpath("//android.widget.Button[@text=\"Đăng xuất\"]");

    private AppiumDriver driver;
    private WebDriverWait wait;

    public LoginAndRegisterPage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    public void clickLoginBtn() {
        WebElement clickLoginBtn = driver.findElement(loginBtn);
        clickLoginBtn.click();
    }

    public void enterUsernameLogin(String username) {
        WebElement enterUsername = wait.until(ExpectedConditions.elementToBeClickable(usernameInput));
        enterUsername.sendKeys(username);
    }

    public void enterPasswordLogin(String password) {
        WebElement enterPassword = wait.until(ExpectedConditions.elementToBeClickable(passwordInput));
        enterPassword.sendKeys(password);
    }

    public void clickBackBtnLogin() {
        WebElement clickBackBtn = wait.until(ExpectedConditions.elementToBeClickable(backBtn));
        clickBackBtn.click();
    }

    public void clickRegisterBtn() {
        WebElement clickRegisterBtn = driver.findElement(registerBtn);
        clickRegisterBtn.click();
    }

    public void enterUsername(String username) {
        WebElement enterUsername = wait.until(ExpectedConditions.elementToBeClickable(usernameInput));
        enterUsername.sendKeys(username);
    }

    public void enterPassword(String password) {
        WebElement enterPassword = wait.until(ExpectedConditions.elementToBeClickable(passwordInput));
        enterPassword.sendKeys(password);
    }

    public void enterPhoneNumber(String phone) {
        WebElement enterPhoneNumber = wait.until(ExpectedConditions.elementToBeClickable(phoneNumberInput));
        enterPhoneNumber.sendKeys(phone);
    }

    public void clickConfirmBtn() {
        WebElement clickConfirmBtn = wait.until(ExpectedConditions.elementToBeClickable(confirmBtn));
        clickConfirmBtn.click();
    }

    public void clickBackBtnRegister() {
        WebElement clickBackBtn = wait.until(ExpectedConditions.elementToBeClickable(backBtn));
        clickBackBtn.click();
    }

    public void clickLogoutBtn() {
        WebElement clickLogoutBtn = wait.until(ExpectedConditions.elementToBeClickable(logoutBtn));
        clickLogoutBtn.click();
    }

    public void clickConfirmLogoutBtn(){
        WebElement clickConfirmLogoutBtn = wait.until(ExpectedConditions.elementToBeClickable(confirmLogoutBtn));
        clickConfirmLogoutBtn.click();
    }
}
