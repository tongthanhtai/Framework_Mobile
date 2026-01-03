package utils;

import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import io.appium.java_client.service.local.flags.GeneralServerFlag;

import java.io.File;

public class ServerAppiumManager {
    private AppiumDriverLocalService service;
    public void startServer() {
        String appiumHome = System.getenv("APPIUM_HOME");

       /* Path Android */
        File appiumJs = new File(appiumHome + "\\build\\lib\\main.js");
        File nodeExecutable  = new File("C:\\Program Files\\nodejs\\node.exe");

        AppiumServiceBuilder builder = new AppiumServiceBuilder();
        builder.withAppiumJS(appiumJs);
        builder.usingDriverExecutable(nodeExecutable);
        builder.withIPAddress("127.0.0.1");
        builder.usingPort(4723);
        builder.withArgument(GeneralServerFlag.SESSION_OVERRIDE);
        builder.withArgument(GeneralServerFlag.LOG_LEVEL, "error");

        service = AppiumDriverLocalService.buildService(builder);
        if (!service.isRunning()) {
            service.start();
            System.out.println("Appium server started successfully.");
        } else {
            System.out.println("Appium server is already running.");
        }
    }
    public void endServer(){
        if (service != null && service.isRunning()) {
            service.stop();
            System.out.println("Appium server stopped successfully.");
        }
    }
}
