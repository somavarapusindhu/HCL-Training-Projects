package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import extensions.CommonExtensions;

public class CartPage {
    private final CommonExtensions actions;

    private final By lblCartTitle = By.cssSelector(".title");
    private final By lblCartItemNames = By.className("inventory_item_name");
    private final By lblCartItemPrices = By.className("inventory_item_price");
    private final By lblCartItemQuantity = By.className("cart_quantity");
    private final By btnContinueShopping = By.id("continue-shopping");
    private final By btnCheckout = By.id("checkout");

    public CartPage(WebDriver driver) {
        actions = new CommonExtensions(driver);
    }

    public String getHeading() { return actions.getText(lblCartTitle); }

    public List<String> getItemNames() {
        List<String> values = new ArrayList<>();
        for (WebElement element : actions.findAll(lblCartItemNames)) values.add(element.getText().trim());
        return values;
    }

    public List<String> getItemPrices() {
        List<String> values = new ArrayList<>();
        for (WebElement element : actions.findAll(lblCartItemPrices)) values.add(element.getText().trim());
        return values;
    }

    public List<String> getItemQuantities() {
        List<String> values = new ArrayList<>();
        for (WebElement element : actions.findAll(lblCartItemQuantity)) values.add(element.getText().trim());
        return values;
    }

    public void removeItem(String productName) {
        By removeButton = By.xpath("//div[contains(@class,'cart_item')]" +
                "[.//div[contains(@class,'inventory_item_name') and normalize-space()=\"" +
                productName + "\"]]//button");
        actions.click(removeButton);
    }

    public void continueShopping() { actions.click(btnContinueShopping); }
    public void checkout() { actions.click(btnCheckout); }
}
