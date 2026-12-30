package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutInformationPage;
import pages.CheckoutOverviewPage;
import pages.ProductPage;

public class CheckoutTest extends BaseTest {

    private CheckoutInformationPage openCheckoutInformation() {
        loginToApplication();
        ProductPage products = new ProductPage(driver);
        products.addProductToCart("Sauce Labs Backpack");
        products.openCart();
        new CartPage(driver).checkout();
        return new CheckoutInformationPage(driver);
    }

    @Test
    public void verifyCheckoutInformationAndContinue() {
        CheckoutInformationPage information = openCheckoutInformation();
        information.enterCustomerInformation("Sai", "Kumar", "500001");
        information.clickContinue();

        Assert.assertEquals(new CheckoutOverviewPage(driver).getHeading(), "Checkout: Overview");
    }

    @Test
    public void verifyFirstNameRequired() {
        CheckoutInformationPage information = openCheckoutInformation();
        information.enterCustomerInformation("", "Kumar", "500001");
        information.clickContinue();

        Assert.assertTrue(information.getErrorMessage().contains("First Name is required"));
    }

    @Test
    public void verifyLastNameRequired() {
        CheckoutInformationPage information = openCheckoutInformation();
        information.enterCustomerInformation("Sai", "", "500001");
        information.clickContinue();

        Assert.assertTrue(information.getErrorMessage().contains("Last Name is required"));
    }

    @Test
    public void verifyPostalCodeRequired() {
        CheckoutInformationPage information = openCheckoutInformation();
        information.enterCustomerInformation("Sai", "Kumar", "");
        information.clickContinue();

        Assert.assertTrue(information.getErrorMessage().contains("Postal Code is required"));
    }

    @Test
    public void verifyOrderOverviewTotals() {
        CheckoutInformationPage information = openCheckoutInformation();
        information.enterCustomerInformation("Sai", "Kumar", "500001");
        information.clickContinue();

        CheckoutOverviewPage overview = new CheckoutOverviewPage(driver);
        Assert.assertTrue(overview.getItemTotal().contains("Item total"));
        Assert.assertTrue(overview.getTax().contains("Tax"));
        Assert.assertTrue(overview.getTotalPrice().contains("Total"));
    }
}
