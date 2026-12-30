package tests;

import config.Configuration;
import org.openqa.selenium.WebDriver;
import pages.LoginPage;

public class BaseTest extends Configuration {

    protected void loginToApplication() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(getUsername(), getPassword());
    }

    protected WebDriver getDriver() {
        return driver;
    }
}
