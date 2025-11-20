package tests;

import core.config.Config;
import core.driver.DriverFactory;
import io.qameta.allure.Attachment;
import io.qameta.allure.Step;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

public abstract class BaseTest {

    protected WebDriver driver;

    @BeforeClass(alwaysRun = true)
    @Step("Initialize driver for environment")
    public void setUp() {
        driver = DriverFactory.getDriver(System.getProperty("env"));
        if (driver != null) {
            driver.manage().deleteAllCookies();
        }
    }

    @AfterMethod(alwaysRun = true)
    public void afterEach(ITestResult result) {
        if (!result.isSuccess()) {
            attachScreenshot();
        }
    }

    @AfterClass(alwaysRun = true)
    @Step("Quit driver")
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Attachment(value = "Failure screenshot", type = "image/png")
    public byte[] attachScreenshot() {
        if (driver instanceof TakesScreenshot) {
            return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        }
        return new byte[0];
    }

    protected String getBaseUrl() {
        return Config.getUrl();
    }
}
