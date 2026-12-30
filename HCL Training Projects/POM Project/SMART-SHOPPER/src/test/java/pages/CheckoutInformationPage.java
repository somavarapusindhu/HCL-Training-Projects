package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import extensions.CommonExtensions;

public class CheckoutInformationPage {
    private final CommonExtensions actions;

    private final By txtFirstName = By.id("first-name");
    private final By txtLastName = By.id("last-name");
    private final By txtPostalCode = By.id("postal-code");
    private final By btnContinue = By.id("continue");
    private final By btnCancel = By.id("cancel");
    private final By lblErrorMessage = By.cssSelector("[data-test='error']");

    public CheckoutInformationPage(WebDriver driver) {
        actions = new CommonExtensions(driver);
    }

    public void enterFirstName(String value) { actions.type(txtFirstName, value); }
    public void enterLastName(String value) { actions.type(txtLastName, value); }
    public void enterPostalCode(String value) { actions.type(txtPostalCode, value); }

    public void enterCustomerInformation(String first, String last, String postal) {
        enterFirstName(first);
        enterLastName(last);
        enterPostalCode(postal);
    }

    public void clickContinue() { actions.click(btnContinue); }
    public void cancel() { actions.click(btnCancel); }
    public String getErrorMessage() { return actions.getText(lblErrorMessage); }
}
