package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import extensions.CommonExtensions;

public class OrderCompletePage {
    private final CommonExtensions actions;

    private final By lblCompleteTitle = By.cssSelector(".title");
    private final By lblConfirmationMessage = By.className("complete-text");
    private final By btnBackHome = By.id("back-to-products");

    public OrderCompletePage(WebDriver driver) {
        actions = new CommonExtensions(driver);
    }

    public String getHeading() { return actions.getText(lblCompleteTitle); }
    public String getConfirmationMessage() { return actions.getText(lblConfirmationMessage); }
    public boolean isOrderCompleted() {
        return actions.isDisplayed(lblCompleteTitle) && getHeading().equalsIgnoreCase("Checkout: Complete!");
    }
    public void backHome() { actions.click(btnBackHome); }
}
