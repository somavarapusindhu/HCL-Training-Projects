package tests;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import utils.ConfigReader;

public class DemoBlazeJourneyTests extends BaseTest {

    @Test(description="BR-04, BR-05 and BR-14: category, product, back, forward and refresh")
    public void browseCategoryAndProduct() {
        driver.get(ConfigReader.get("demoblaze.url", "https://www.demoblaze.com/"));
        recordPage("Home");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("cat")));

        // Click the Phones category; website content is dynamic, so wait for product links.
        driver.findElement(By.linkText("Phones")).click();
        wait.until(d -> !d.findElements(By.cssSelector("#tbodyid .hrefch")).isEmpty());
        recordPage("Phones category");

        List<WebElement> products = driver.findElements(By.cssSelector("#tbodyid .hrefch"));
        Assert.assertFalse(products.isEmpty(), "No product links were displayed");
        String productName = products.get(0).getText();
        products.get(0).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".name")));
        recordPage("Product details: " + productName);
        Assert.assertTrue(driver.findElement(By.cssSelector(".name")).isDisplayed());

        driver.navigate().back();
        recordPage("Back");
        driver.navigate().forward();
        recordPage("Forward");
        driver.navigate().refresh();
        recordPage("Refreshed product page");
        Assert.assertTrue(driver.getCurrentUrl().contains("demoblaze.com"));
    }
}
