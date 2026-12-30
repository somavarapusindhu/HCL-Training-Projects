package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductPage;

public class LoginTest extends BaseTest {

    @Test
    public void verifySuccessfulLogin() {
        loginToApplication();
        Assert.assertEquals(new ProductPage(driver).getHeading(), "Products");
    }

    @Test
    public void verifyInvalidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("invalid_user", "wrong_password");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Username and password"));
    }

    @Test
    public void verifyEmptyUsername() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("", getPassword());
        Assert.assertTrue(loginPage.getErrorMessage().contains("Username is required"));
    }

    @Test
    public void verifyEmptyPassword() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(getUsername(), "");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Password is required"));
    }

    @Test
    public void verifyLockedOutUser() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("locked_out_user", getPassword());
        Assert.assertTrue(loginPage.getErrorMessage().contains("locked out"));
    }
}
