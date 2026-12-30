package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import extensions.CommonExtensions;

public class ProductPage {
    private final CommonExtensions actions;

    private final By lblProductsTitle = By.cssSelector(".title");
    private final By ddlProductSort = By.cssSelector("[data-test='product-sort-container']");
    private final By lblProductNames = By.cssSelector(".inventory_item_name");
    private final By lblProductPrices = By.cssSelector(".inventory_item_price");
    private final By lnkShoppingCart = By.className("shopping_cart_link");
    private final By lblCartBadge = By.className("shopping_cart_badge");

    public ProductPage(WebDriver driver) {
        actions = new CommonExtensions(driver);
    }

    public String getHeading() {
        return actions.getText(lblProductsTitle);
    }

    public List<String> getProductNames() {
        List<String> values = new ArrayList<>();
        for (WebElement element : actions.findAll(lblProductNames)) {
            values.add(element.getText().trim());
        }
        return values;
    }

    public List<String> getProductPrices() {
        List<String> values = new ArrayList<>();
        for (WebElement element : actions.findAll(lblProductPrices)) {
            values.add(element.getText().trim());
        }
        return values;
    }

    public void sortProducts(String visibleText) {
        actions.selectByVisibleText(ddlProductSort, visibleText);
    }

    public void addProductToCart(String productName) {
        By addButton = By.xpath("//div[contains(@class,'inventory_item')]" +
                "[.//div[contains(@class,'inventory_item_name') and normalize-space()=\"" +
                productName + "\"]]//button");
        actions.click(addButton);
    }

    public void removeProductFromCart(String productName) {
        By removeButton = By.xpath("//div[contains(@class,'inventory_item')]" +
                "[.//div[contains(@class,'inventory_item_name') and normalize-space()=\"" +
                productName + "\"]]//button");
        actions.click(removeButton);
    }

    public String getCartCount() {
        return actions.isDisplayed(lblCartBadge) ? actions.getText(lblCartBadge) : "0";
    }

    public void openCart() {
        actions.click(lnkShoppingCart);
    }
}
