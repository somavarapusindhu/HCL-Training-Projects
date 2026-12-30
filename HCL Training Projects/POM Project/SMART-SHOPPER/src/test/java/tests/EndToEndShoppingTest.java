package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutInformationPage;
import pages.CheckoutOverviewPage;
import pages.OrderCompletePage;
import pages.ProductPage;

public class EndToEndShoppingTest extends BaseTest {

    @Test
    public void completeShoppingJourney() {
        loginToApplication();

        ProductPage products = new ProductPage(driver);
        Assert.assertEquals(products.getHeading(), "Products");
        products.addProductToCart("Sauce Labs Backpack");
        products.addProductToCart("Sauce Labs Bike Light");
        Assert.assertEquals(products.getCartCount(), "2");

        products.openCart();
        CartPage cart = new CartPage(driver);
        Assert.assertEquals(cart.getItemNames().size(), 2);
        cart.checkout();

        CheckoutInformationPage information = new CheckoutInformationPage(driver);
        information.enterCustomerInformation("Sai", "Kumar", "500001");
        information.clickContinue();

        CheckoutOverviewPage overview = new CheckoutOverviewPage(driver);
        Assert.assertEquals(overview.getHeading(), "Checkout: Overview");
        Assert.assertTrue(overview.getTotalPrice().contains("Total"));
        overview.finishOrder();

        OrderCompletePage complete = new OrderCompletePage(driver);
        Assert.assertTrue(complete.isOrderCompleted());
        Assert.assertTrue(complete.getConfirmationMessage().contains("Your order has been dispatched"));
    }

    @Test
    public void completeShoppingJourneyWithOneProduct() {
        loginToApplication();

        ProductPage products = new ProductPage(driver);
        products.addProductToCart("Sauce Labs Bolt T-Shirt");
        products.openCart();

        CartPage cart = new CartPage(driver);
        Assert.assertTrue(cart.getItemNames().contains("Sauce Labs Bolt T-Shirt"));
        cart.checkout();

        CheckoutInformationPage information = new CheckoutInformationPage(driver);
        information.enterCustomerInformation("Test", "User", "12345");
        information.clickContinue();

        new CheckoutOverviewPage(driver).finishOrder();
        Assert.assertTrue(new OrderCompletePage(driver).isOrderCompleted());
    }
}
