package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.ProductPage;

public class CartTest extends BaseTest {

    @Test
    public void verifyCartContainsAddedProduct() {
        loginToApplication();
        ProductPage products = new ProductPage(driver);
        products.addProductToCart("Sauce Labs Backpack");
        products.openCart();

        CartPage cart = new CartPage(driver);
        Assert.assertEquals(cart.getHeading(), "Your Cart");
        Assert.assertTrue(cart.getItemNames().contains("Sauce Labs Backpack"));
    }

    @Test
    public void verifyCartItemPriceAndQuantity() {
        loginToApplication();
        ProductPage products = new ProductPage(driver);
        products.addProductToCart("Sauce Labs Backpack");
        products.openCart();

        CartPage cart = new CartPage(driver);
        Assert.assertEquals(cart.getItemQuantities().get(0), "1");
        Assert.assertFalse(cart.getItemPrices().isEmpty());
    }

    @Test
    public void verifyRemoveItemFromCart() {
        loginToApplication();
        ProductPage products = new ProductPage(driver);
        products.addProductToCart("Sauce Labs Backpack");
        products.openCart();

        CartPage cart = new CartPage(driver);
        cart.removeItem("Sauce Labs Backpack");
        Assert.assertTrue(cart.getItemNames().isEmpty());
    }

    @Test
    public void verifyContinueShopping() {
        loginToApplication();
        ProductPage products = new ProductPage(driver);
        products.openCart();

        CartPage cart = new CartPage(driver);
        cart.continueShopping();
        Assert.assertEquals(new ProductPage(driver).getHeading(), "Products");
    }

    @Test
    public void verifyProceedToCheckout() {
        loginToApplication();
        ProductPage products = new ProductPage(driver);
        products.addProductToCart("Sauce Labs Backpack");
        products.openCart();

        new CartPage(driver).checkout();
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-one"));
    }
}
