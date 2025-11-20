package tests;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import core.utils.TestDataUtils;

@Epic("Authentication")
@Feature("Login")
public class LoginTest extends BaseTest {

    @Test(description = "User can login with valid phone and password")
    @Story("Valid credentials allow access")
    public void loginSuccess() {
        LoginPage loginPage = new LoginPage(driver)
                .open(getBaseUrl());

        Assert.assertTrue(loginPage.isDisplayed(), "Login page should be visible");

        HomePage homePage = loginPage
                .enterPhone(TestDataUtils.getPhone())
                .enterPassword(TestDataUtils.getPassword())
                .submit();

        Assert.assertTrue(homePage.isLoaded(), "Home page should be displayed after login");
    }
}
