package core.driver;

import core.config.Config;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.net.MalformedURLException;
import java.net.URL;

public class LocalDriverManager {

    public WebDriver createDriver() {
        String platform = Config.getPlatform();
        if ("mobile".equalsIgnoreCase(platform)) {
            return createLocalMobileDriver();
        }
        return createLocalWebDriver();
    }

    private WebDriver createLocalWebDriver() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications");
        return new ChromeDriver(options);
    }

    private WebDriver createLocalMobileDriver() {
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName(Config.getDeviceName())
                .setPlatformVersion(Config.getOsVersion())
                .setApp(Config.getApp())
                .setAutomationName("UiAutomator2");
        try {
            return new AppiumDriver<>(new URL(Config.getAppiumServer()), options);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("Invalid Appium server URL", e);
        }
    }
}
