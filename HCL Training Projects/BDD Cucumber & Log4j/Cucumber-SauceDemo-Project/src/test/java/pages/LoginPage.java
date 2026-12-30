package pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private static final Logger log = LogManager.getLogger(LoginPage.class);
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Locators
    private final By username = By.id("user-name");
    private final By password = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By productsTitle = By.className("title");
    private final By errorMessage = By.cssSelector("[data-test='error']");

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        log.info("LoginPage initialized");
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Open login page
    public void openLoginPage() {
        driver.get("https://www.saucedemo.com/");
        log.info("SauceDemo login page opened");
    }

    // Enter username
    public void enterUsername(String user) {
        log.info("Entering username");
        wait.until(ExpectedConditions.visibilityOfElementLocated(username)).sendKeys(user);
    }

    // Enter password
    public void enterPassword(String pass) {
        log.info("Entering password");
        wait.until(ExpectedConditions.visibilityOfElementLocated(password)).sendKeys(pass);
    }

    // Click login
    public void clickLogin() {
        log.info("Clicking login button");
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    // Verify products page
    public boolean isProductsPageDisplayed() {
        try {
            wait.until(ExpectedConditions.urlContains("inventory.html"));
            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(productsTitle)
            ).isDisplayed();
        } catch (Exception e) {
            if (!driver.findElements(errorMessage).isEmpty()) {
                log.error("Login error: {}", driver.findElement(errorMessage).getText());
            } else {
                log.error("Products page did not appear", e);
            }
            return false;
        }
    }
}
