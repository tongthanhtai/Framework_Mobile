package commons;

import com.google.common.collect.ImmutableMap;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import utils.ServerAppiumManager;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Set;

public class HookMobile extends BaseTest{
    public AppiumDriver driver;
    ServerAppiumManager serverAppiumManager = new ServerAppiumManager();

    public void hookMobile(String platfrom) throws MalformedURLException {
        serverAppiumManager.startServer();

        switch (platfrom) {
            case "ANDROID":
                setUpAndroid(serverAppiumManager);
                break;
            case "ios":
                setUpIos(serverAppiumManager);
                break;
            default:
                throw new IllegalArgumentException("Invalid platform: " + platfrom);
        }
    }

    private void setUpAndroid(ServerAppiumManager serverAppiumManager) throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();

        options.setCapability("appium:appPackage", "com.android.chrome");
        options.setCapability("appium:appActivity", "com.google.android.apps.chrome.Main");
        options.setCapability("appium:udid", "RF8X803FBNV");
        options.setCapability("appium:platformName", "ANDROID");
        options.setCapability("appium:platformVersion", "14.0");
        options.setCapability("appium:automationName", "uiautomator2");
        options.setCapability("appium:ignoreHiddenApiPolicyError", true);
        options.setCapability("appium:setWebContentsDebuggingEnabled", true);
        options.setCapability("appium:autoGrantPermissions", true);
        options.setCapability("noReset", true);

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
    }
    private void setUpIos(ServerAppiumManager serverAppiumManager) throws MalformedURLException {
        DesiredCapabilities capabilities = new DesiredCapabilities();

        capabilities.setCapability("appium:bundleId", "com.Chrome.myapp");
        capabilities.setCapability("appium:udid", "ed7ca59b8043e412f43b6fa604a8c4d1abca44b2");
        capabilities.setCapability("appium:platformName", "ios");
        capabilities.setCapability("appium:platformVersion", "16.1.1");
        capabilities.setCapability("appium:automationName", "XCUITest");

        driver = new IOSDriver(new URL("http://127.0.0.1:4723"), capabilities);
    }

    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
        serverAppiumManager.endServer();
    }
}