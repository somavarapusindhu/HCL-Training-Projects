package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ProductPage;

public class ProductsTest extends BaseTest {

    @Test
    public void verifyProductsPageAndProductList() {
        loginToApplication();
        ProductPage products = new ProductPage(driver);
        Assert.assertEquals(products.getHeading(), "Products");
        Assert.assertEquals(products.getProductNames().size(), 6);
        Assert.assertEquals(products.getProductPrices().size(), 6);
    }

    @Test
    public void verifyAddProductToCart() {
        loginToApplication();
        ProductPage products = new ProductPage(driver);
        products.addProductToCart("Sauce Labs Backpack");
        Assert.assertEquals(products.getCartCount(), "1");
    }

    @Test
    public void verifyRemoveProductFromCart() {
        loginToApplication();
        ProductPage products = new ProductPage(driver);
        products.addProductToCart("Sauce Labs Backpack");
        products.removeProductFromCart("Sauce Labs Backpack");
        Assert.assertEquals(products.getCartCount(), "0");
    }

    @Test
    public void verifySortProductsByPriceLowToHigh() {
        loginToApplication();
        ProductPage products = new ProductPage(driver);
        products.sortProducts("Price (low to high)");
        Assert.assertEquals(products.getProductNames().size(), 6);
    }

    @Test
    public void verifySortProductsByNameZToA() {
        loginToApplication();
        ProductPage products = new ProductPage(driver);
        products.sortProducts("Name (Z to A)");
        Assert.assertEquals(products.getProductNames().get(0), "Test.allTheThings() T-Shirt (Red)");
    }

    @Test
    public void verifyOpenCartFromProductsPage() {
        loginToApplication();
        ProductPage products = new ProductPage(driver);
        products.openCart();
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/cart.html");
    }
}
