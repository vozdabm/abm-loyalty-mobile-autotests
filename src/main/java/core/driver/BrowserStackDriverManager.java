package core.driver;

import core.config.Config;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.remote.options.BaseOptions;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class BrowserStackDriverManager {

    public WebDriver createDriver() {
        if ("web".equalsIgnoreCase(Config.getPlatform())) {
            return createWebDriver();
        }
        return createMobileDriver();
    }

    private WebDriver createWebDriver() {
        MutableCapabilities capabilities = new MutableCapabilities();
        capabilities.setCapability("browserName", "Chrome");
        capabilities.setCapability("browserVersion", "latest");
        Map<String, Object> bstackOptions = new HashMap<>();
        bstackOptions.put("userName", Config.getBsUser());
        bstackOptions.put("accessKey", Config.getBsKey());
        bstackOptions.put("os", "Windows");
        bstackOptions.put("osVersion", "11");
        bstackOptions.put("projectName", Config.getProjectName());
        bstackOptions.put("buildName", Config.getBuildName());
        capabilities.setCapability("bstack:options", bstackOptions);
        try {
            return new RemoteWebDriver(new URL(Config.getUrl()), capabilities);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("Invalid BrowserStack URL", e);
        }
    }

    private WebDriver createMobileDriver() {
        BaseOptions<?> options = new BaseOptions<>()
                .setPlatformName(Config.getDevicePlatform())
                .setPlatformVersion(Config.getOsVersion())
                .setDeviceName(Config.getDeviceName())
                .setApp(Config.getApp());

        Map<String, Object> bstackOptions = new HashMap<>();
        bstackOptions.put("projectName", Config.getProjectName());
        bstackOptions.put("buildName", Config.getBuildName());
        bstackOptions.put("userName", Config.getBsUser());
        bstackOptions.put("accessKey", Config.getBsKey());
        bstackOptions.put("debug", true);
        options.setCapability("bstack:options", bstackOptions);
        try {
            return new AppiumDriver<>(new URL(Config.getUrl()), options);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException("Invalid BrowserStack URL", e);
        }
    }
}
