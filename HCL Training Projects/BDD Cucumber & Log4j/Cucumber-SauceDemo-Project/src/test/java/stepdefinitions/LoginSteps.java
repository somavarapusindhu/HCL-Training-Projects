package stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import pages.LoginPage;

public class LoginSteps {

    private WebDriver driver;
    private LoginPage loginPage;

    @Before
    public void setup() {
        driver = new ChromeDriver();
        loginPage = new LoginPage(driver);
        loginPage.openLoginPage();
    }

    @Given("user is on the SauceDemo login page")
    public void user_is_on_login_page() {
        Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo.com"),
                "SauceDemo login page was not opened");
    }

    @When("user enters valid username")
    public void user_enters_username() {
        loginPage.enterUsername("standard_user");
    }

    @When("user enters valid password")
    public void user_enters_password() {
        loginPage.enterPassword("secret_sauce");
    }

    @When("user clicks the login button")
    public void user_clicks_login() {
        loginPage.clickLogin();
    }

    @Then("user should navigate to the products page")
    public void user_should_navigate_to_products_page() {
        Assert.assertTrue(loginPage.isProductsPageDisplayed(),
                "Products page is not displayed");
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
