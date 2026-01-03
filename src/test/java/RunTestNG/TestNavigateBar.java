package RunTestNG;

import PageObjects.NavigateBar;
import commons.BaseTest;
import commons.HookMobile;
import managers.FileReaderManager;
import org.junit.AfterClass;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.TelegramBotImageSender;
import utils.TelegramBotMessageSender;

import java.net.MalformedURLException;

public class TestNavigateBar extends BaseTest {
    private static HookMobile hookMobile;
    String serverJob = System.getenv("BUILD_URL");
    TelegramBotMessageSender telegramBotMessageSender = new TelegramBotMessageSender();
    TelegramBotImageSender telegramBotImageSender = new TelegramBotImageSender();

    public TestNavigateBar() {}
    @AfterMethod
    public static void tearDown() {
        hookMobile.tearDown();
    }

    @BeforeMethod
    public void setup() throws MalformedURLException {
        hookMobile = new HookMobile();
        hookMobile.hookMobile("ANDROID");
    }

    @Test
    public void NavigateBar() {
        try {
            NavigateBar navigateBar = new NavigateBar(hookMobile.driver);
            navigateBar.clickSiginFreeBtn();
            navigateBar.clickMoreBtn();
            navigateBar.clickGoiItBtn();

            hookMobile.driver.navigate().to("https://google.com");

            } catch (Exception e) {
            e.printStackTrace();
        }
    }
}