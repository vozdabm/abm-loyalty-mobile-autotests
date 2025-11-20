package core.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Config {
    private static final Properties properties = new Properties();
    private static final String ENV = System.getProperty("env", "local");

    static {
        loadProperties();
    }

    private static void loadProperties() {
        String fileName = ENV.equalsIgnoreCase("bs") ? "browserstack.conf" : "local.conf";
        try (InputStream input = Config.class.getClassLoader().getResourceAsStream(fileName)) {
            if (input == null) {
                throw new IllegalStateException("Unable to find configuration file: " + fileName);
            }
            properties.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load configuration: " + fileName, e);
        }
    }

    public static String getEnv() {
        return ENV;
    }

    public static String getPlatform() {
        return properties.getProperty("platform", "web");
    }

    public static String getUrl() {
        return properties.getProperty("url");
    }

    public static String getBrowser() {
        return properties.getProperty("browser", "chrome");
    }

    public static String getAppiumServer() {
        return properties.getProperty("appiumServer", "http://127.0.0.1:4723/wd/hub");
    }

    public static String getDeviceName() {
        return System.getProperty("device", properties.getProperty("deviceName"));
    }

    public static String getOsVersion() {
        return properties.getProperty("osVersion");
    }

    public static String getApp() {
        return properties.getProperty("app");
    }

    public static String getBsUser() {
        return properties.getProperty("bsUser");
    }

    public static String getBsKey() {
        return properties.getProperty("bsKey");
    }

    public static String getDevicePlatform() {
        return properties.getProperty("devicePlatform", "android");
    }

    public static String getProjectName() {
        return properties.getProperty("project", "ABM Loyalty");
    }

    public static String getBuildName() {
        return properties.getProperty("build", "Local Build");
    }
}
