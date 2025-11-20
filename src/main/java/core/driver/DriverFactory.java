package core.driver;

import core.config.Config;
import org.openqa.selenium.WebDriver;

public class DriverFactory {

    private DriverFactory() {
    }

    public static WebDriver getDriver(String env) {
        String normalizedEnv = env == null ? Config.getEnv() : env;
        if ("bs".equalsIgnoreCase(normalizedEnv) || "browserstack".equalsIgnoreCase(normalizedEnv)) {
            return new BrowserStackDriverManager().createDriver();
        }
        return new LocalDriverManager().createDriver();
    }
}
