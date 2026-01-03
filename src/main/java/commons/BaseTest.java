package commons;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class BaseTest {

    public static void takeScreenshots(WebDriver driver, String fileWithPath) throws IOException {
        TakesScreenshot scrShot = ((TakesScreenshot) driver);
        File SrcFile = scrShot.getScreenshotAs(OutputType.FILE);
        File DestFile = new File(fileWithPath);
        FileUtils.copyFile(SrcFile, DestFile);
    }

    public static String formatTime() {
        LocalDateTime currentTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("'['yyyy-MM-dd HH:mm:ss']'");
        return currentTime.format(formatter);
    }

    public static void scrollUp(AppiumDriver driver) {
        String uiScrollableText = "new UiScrollable(new UiSelector().scrollable(true)).scrollToEnd(2)";
        driver.findElement(AppiumBy.androidUIAutomator(uiScrollableText));
    }

    public static void scrollDown(AppiumDriver driver) {
        String uiScrollableText = "new UiScrollable(new UiSelector().scrollable(true)).scrollBackward()";
        driver.findElement(AppiumBy.androidUIAutomator(uiScrollableText));
    }

    public long generateTenDigitNumber() {
        Random random = new Random();
        long min = 1000000000L;
        long max = 9999999999L;
        return min + (long) (random.nextDouble() * (max - min + 1));
    }

}
