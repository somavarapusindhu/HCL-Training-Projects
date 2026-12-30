package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import extensions.CommonExtensions;

public class CheckoutOverviewPage {
    private final CommonExtensions actions;

    private final By lblOverviewTitle = By.cssSelector(".title");
    private final By lblItemNames = By.className("inventory_item_name");
    private final By lblItemPrices = By.className("inventory_item_price");
    private final By lblPaymentInformation = By.className("summary_value_label");
    private final By lblShippingInformation = By.cssSelector(".summary_value_label:nth-of-type(2)");
    private final By lblItemTotal = By.className("summary_subtotal_label");
    private final By lblTax = By.className("summary_tax_label");
    private final By lblTotalPrice = By.className("summary_total_label");
    private final By btnFinish = By.id("finish");
    private final By btnCancel = By.id("cancel");

    public CheckoutOverviewPage(WebDriver driver) {
        actions = new CommonExtensions(driver);
    }

    public String getHeading() { return actions.getText(lblOverviewTitle); }

    public List<String> getItemNames() {
        List<String> values = new ArrayList<>();
        for (WebElement element : actions.findAll(lblItemNames)) values.add(element.getText().trim());
        return values;
    }

    public List<String> getItemPrices() {
        List<String> values = new ArrayList<>();
        for (WebElement element : actions.findAll(lblItemPrices)) values.add(element.getText().trim());
        return values;
    }

    public String getPaymentInformation() { return actions.getText(lblPaymentInformation); }
    public String getShippingInformation() { return actions.getText(lblShippingInformation); }
    public String getItemTotal() { return actions.getText(lblItemTotal); }
    public String getTax() { return actions.getText(lblTax); }
    public String getTotalPrice() { return actions.getText(lblTotalPrice); }
    public void finishOrder() { actions.click(btnFinish); }
    public void cancel() { actions.click(btnCancel); }
}
