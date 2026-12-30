package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import extensions.CommonExtensions;

public class LoginPage {
    private final CommonExtensions actions;

    private final By txtUsername = By.id("user-name");
    private final By txtPassword = By.id("password");
    private final By btnLogin = By.id("login-button");
    private final By lblErrorMessage = By.cssSelector("[data-test='error']");
    private final By btnErrorClose = By.cssSelector(".error-button");

    public LoginPage(WebDriver driver) {
        actions = new CommonExtensions(driver);
    }

    public void enterUsername(String username) {
        actions.type(txtUsername, username);
    }

    public void enterPassword(String password) {
        actions.type(txtPassword, password);
    }

    public void clickLogin() {
        actions.click(btnLogin);
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public String getErrorMessage() {
        return actions.getText(lblErrorMessage);
    }

    public void closeErrorMessage() {
        actions.click(btnErrorClose);
    }
}
