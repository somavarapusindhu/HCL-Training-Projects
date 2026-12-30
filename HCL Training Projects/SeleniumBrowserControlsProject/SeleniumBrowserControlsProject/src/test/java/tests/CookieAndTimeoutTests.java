package tests;

import java.time.Duration;
import java.util.Set;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import utils.ConfigReader;

public class CookieAndTimeoutTests extends BaseTest {

    @Test(description="BR-12: read cookie names and perform permitted test-cookie operations")
    public void readAndManageCookies() {
        driver.get(ConfigReader.get("demoblaze.url", "https://www.demoblaze.com/"));
        Set<Cookie> cookies = driver.manage().getCookies();
        System.out.println("Cookie count: " + cookies.size());
        for (Cookie cookie : cookies) System.out.println("Cookie name: " + cookie.getName());

        Cookie testCookie = new Cookie("selenium_test_cookie", "browser-controls");
        driver.manage().addCookie(testCookie);
        Assert.assertNotNull(driver.manage().getCookieNamed("selenium_test_cookie"));
        driver.manage().deleteCookieNamed("selenium_test_cookie");
        Assert.assertNull(driver.manage().getCookieNamed("selenium_test_cookie"));
    }

    @Test(description="BR-13: configure page-load and element waits")
    public void configureTimeoutsAndConditionWait() {
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        driver.get(ConfigReader.get("herokuapp.url", "https://the-internet.herokuapp.com/"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("h1")));
        Assert.assertTrue(driver.findElement(By.tagName("h1")).isDisplayed());
    }
}
