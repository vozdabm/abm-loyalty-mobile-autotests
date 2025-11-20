package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By phoneInput = By.id("phone");
    private final By passwordInput = By.id("password");
    private final By submitBtn = By.id("submit");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Open login page: {url}")
    public LoginPage open(String url) {
        driver.get(url);
        return this;
    }

    @Step("Verify login page is displayed")
    public boolean isDisplayed() {
        return waitForVisible(phoneInput).isDisplayed();
    }

    @Step("Enter phone: {phone}")
    public LoginPage enterPhone(String phone) {
        type(phoneInput, phone);
        return this;
    }

    @Step("Enter password")
    public LoginPage enterPassword(String password) {
        type(passwordInput, password);
        return this;
    }

    @Step("Submit login form")
    public HomePage submit() {
        click(submitBtn);
        return new HomePage(driver);
    }
}
