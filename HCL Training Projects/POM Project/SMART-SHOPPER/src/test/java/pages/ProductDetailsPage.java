package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import extensions.CommonExtensions;

public class ProductDetailsPage {
    private final CommonExtensions actions;

    private final By lblProductName = By.className("inventory_details_name");
    private final By lblProductDescription = By.className("inventory_details_desc");
    private final By lblProductPrice = By.className("inventory_details_price");
    private final By btnAddToCart = By.cssSelector(".inventory_details button");
    private final By btnBackToProducts = By.id("back-to-products");

    public ProductDetailsPage(WebDriver driver) {
        actions = new CommonExtensions(driver);
    }

    public String getProductName() { return actions.getText(lblProductName); }
    public String getProductDescription() { return actions.getText(lblProductDescription); }
    public String getProductPrice() { return actions.getText(lblProductPrice); }
    public void addToCart() { actions.click(btnAddToCart); }
    public void backToProducts() { actions.click(btnBackToProducts); }
}
