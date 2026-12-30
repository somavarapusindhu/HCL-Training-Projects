package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import utils.ConfigReader;

public class FrameTests extends BaseTest {

    @Test(description="BR-11: switch into iframe, interact and return to main document")
    public void interactWithFrame() {
        driver.get(ConfigReader.get("herokuapp.url", "https://the-internet.herokuapp.com/"));
        driver.findElement(By.linkText("Frames")).click();
        driver.findElement(By.linkText("iFrame")).click();

        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("mce_0_ifr")));
        WebElement editor = driver.findElement(By.id("tinymce"));
        editor.clear();
        editor.sendKeys("Selenium frame interaction");
        Assert.assertTrue(editor.getText().contains("Selenium frame interaction"));

        driver.switchTo().parentFrame();
        Assert.assertTrue(driver.findElement(By.id("page-title")).isDisplayed());
        driver.switchTo().defaultContent();
        recordPage("Returned to default content");
    }
}
