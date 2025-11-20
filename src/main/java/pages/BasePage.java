package pages;

import core.utils.WaitUtils;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.time.Duration;

public abstract class BasePage {
    protected final WebDriver driver;
    protected final WaitUtils wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver, Duration.ofSeconds(15));
    }

    @Step("Click on element {locator}")
    protected void click(By locator) {
        WebElement element = wait.waitForClickable(locator);
        element.click();
    }

    @Step("Type '{text}' into element {locator}")
    protected void type(By locator, String text) {
        WebElement element = wait.waitForVisible(locator);
        element.clear();
        element.sendKeys(text);
    }

    @Step("Wait for element visible {locator}")
    protected WebElement waitForVisible(By locator) {
        return wait.waitForVisible(locator);
    }

    @Step("Wait for element clickable {locator}")
    protected WebElement waitForClickable(By locator) {
        return wait.waitForClickable(locator);
    }
}
