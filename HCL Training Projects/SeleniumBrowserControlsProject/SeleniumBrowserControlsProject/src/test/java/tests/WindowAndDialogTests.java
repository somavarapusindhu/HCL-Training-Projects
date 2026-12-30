package tests;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import utils.ConfigReader;

public class WindowAndDialogTests extends BaseTest {

    @Test(description="BR-06 to BR-09: open and switch between browser windows")
    public void handleMultipleWindows() {
        driver.get(ConfigReader.get("herokuapp.url", "https://the-internet.herokuapp.com/"));
        String original = driver.getWindowHandle();
        driver.findElement(By.linkText("Multiple Windows")).click();
        driver.findElement(By.linkText("Click Here")).click();

        wait.until(d -> d.getWindowHandles().size() == 2);
        Set<String> handles = driver.getWindowHandles();
        for (String handle : handles) {
            if (!handle.equals(original)) {
                driver.switchTo().window(handle);
                recordPage("Additional window");
                Assert.assertTrue(driver.getPageSource().contains("New Window"));
                driver.close(); // close only the extra window
            }
        }
        driver.switchTo().window(original);
        recordPage("Returned to original window");
        Assert.assertTrue(driver.getTitle().contains("The Internet"));
    }

    @Test(description="BR-10: alert, confirmation and prompt dialogs")
    public void handleJavaScriptAlerts() {
        driver.get(ConfigReader.get("herokuapp.url", "https://the-internet.herokuapp.com/"));
        driver.findElement(By.linkText("JavaScript Alerts")).click();

        driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        System.out.println("Alert text: " + alert.getText());
        alert.accept();

        driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
        Alert confirm = wait.until(ExpectedConditions.alertIsPresent());
        System.out.println("Confirm text: " + confirm.getText());
        confirm.dismiss();

        driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
        Alert prompt = wait.until(ExpectedConditions.alertIsPresent());
        prompt.sendKeys("Browser controls test");
        prompt.accept();
        Assert.assertTrue(driver.findElement(By.id("result")).getText().contains("Browser controls test"));
    }
}
