package tests;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import utils.ConfigReader;

public class BrowserLaunchAndWindowTests extends BaseTest {

    @Test(description="BR-01 to BR-03: launch browser and record title and URL")
    public void launchAndReadPageDetails() {
        driver.get(ConfigReader.get("demoblaze.url", "https://www.demoblaze.com/"));
        recordPage("DemoBlaze opened");
        Assert.assertTrue(driver.getTitle().toLowerCase().contains("store"));
        Assert.assertTrue(driver.getCurrentUrl().contains("demoblaze.com"));
    }

    @Test(description="Required window controls: maximize, minimize, fullscreen, size and position")
    public void demonstrateWindowControls() {
        driver.get(ConfigReader.get("herokuapp.url", "https://the-internet.herokuapp.com/"));
        driver.manage().window().maximize();
        Dimension maximized = driver.manage().window().getSize();
        Point position = driver.manage().window().getPosition();
        System.out.println("Maximized size=" + maximized + ", position=" + position);

        driver.manage().window().setSize(new Dimension(1200, 800));
        System.out.println("Custom size=" + driver.manage().window().getSize());

        driver.manage().window().fullscreen();
        driver.manage().window().minimize();
        driver.manage().window().maximize();
        Assert.assertTrue(driver.manage().window().getSize().getWidth() > 0);
    }
}
