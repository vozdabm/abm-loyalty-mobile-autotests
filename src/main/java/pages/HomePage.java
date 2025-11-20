package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    private final By welcomeBanner = By.id("home-banner");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    @Step("Validate that home page is visible")
    public boolean isLoaded() {
        return waitForVisible(welcomeBanner).isDisplayed();
    }
}
