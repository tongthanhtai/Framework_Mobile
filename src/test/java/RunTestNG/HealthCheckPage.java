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

public class HealthCheckPage extends BaseTest {
    private static HookMobile hookMobile;
    String serverJob = System.getenv("BUILD_URL");
    TelegramBotMessageSender telegramBotMessageSender = new TelegramBotMessageSender();
    TelegramBotImageSender telegramBotImageSender = new TelegramBotImageSender();

    @AfterClass
    public static void tearDown() {
        hookMobile.tearDown();
    }

    @BeforeClass
    public void setup() throws MalformedURLException {
        hookMobile = new HookMobile();
        hookMobile.hookMobile("ANDROID");
    }

    @Test
    public void twoPageFunction() {
        try {
            NavigateBar navigateBar = new NavigateBar(hookMobile.driver);
            navigateBar.clickSiginFreeBtn();
            navigateBar.clickMoreBtn();
            navigateBar.clickGoiItBtn();

            WebDriver.Navigation navigation = hookMobile.driver.navigate();
            navigation.to("https://google.com");
            Thread.sleep(3000);
            if (serverJob == null) {
                telegramBotMessageSender.sendMessageToGroupMobile(
                        "====== Job running via Local Machine - For Debugging ======");
            } else {
                telegramBotMessageSender.sendMessageToGroupMobile(
                        "====== Job running via [" + serverJob + "] - Jobs Server ======");
            }
            takeScreenshots(hookMobile.driver, FileReaderManager.getInstance().getConfigReader().getPathImageMobile());
            telegramBotMessageSender.sendMessageToGroupMobile(formatTime() + " - [Android] - Home Page");
            telegramBotImageSender.sendImageMobile(
                    FileReaderManager.getInstance().getConfigReader().getPathImageMobile());

            navigation.to("https://google.com");
            Thread.sleep(3000);
            if (serverJob == null) {
                telegramBotMessageSender.sendMessageToGroupMobile(
                        "====== Job running via Local Machine - For Debugging ======");
            } else {
                telegramBotMessageSender.sendMessageToGroupMobile(
                        "====== Job running via [" + serverJob + "] - Jobs Server ======");
            }
            takeScreenshots(hookMobile.driver, FileReaderManager.getInstance().getConfigReader().getPathImageMobile());
            telegramBotMessageSender.sendMessageToGroupMobile(formatTime() + " - [Android] - event-insurance-2024");
            telegramBotImageSender.sendImageMobile(
                    FileReaderManager.getInstance().getConfigReader().getPathImageMobile());

            navigation.to("https://google.com");
            Thread.sleep(3000);
            if (serverJob == null) {
                telegramBotMessageSender.sendMessageToGroupMobile(
                        "====== Job running via Local Machine - For Debugging ======");
            } else {
                telegramBotMessageSender.sendMessageToGroupMobile(
                        "====== Job running via [" + serverJob + "] - Jobs Server ======");
            }
            takeScreenshots(hookMobile.driver, FileReaderManager.getInstance().getConfigReader().getPathImageMobile());
            telegramBotMessageSender.sendMessageToGroupMobile(formatTime() + " - [Android] - event-2025");
            telegramBotImageSender.sendImageMobile(
                    FileReaderManager.getInstance().getConfigReader().getPathImageMobile());

            telegramBotMessageSender.sendMessageToGroupMobile("================== End of 1 run ==================");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
