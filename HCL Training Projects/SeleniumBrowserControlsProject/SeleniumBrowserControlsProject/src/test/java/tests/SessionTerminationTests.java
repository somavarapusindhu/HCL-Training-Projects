package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import utils.ConfigReader;

public class SessionTerminationTests extends BaseTest {

    @Test(description="BR-15: close current window; BaseTest teardown then ends the session")
    public void closeCurrentWindow() {
        driver.get(ConfigReader.get("herokuapp.url", "https://the-internet.herokuapp.com/"));
        Assert.assertEquals(driver.getWindowHandles().size(), 1);
        driver.close();
        // The test method intentionally does not call driver.quit().
        // @AfterMethod performs complete WebDriver session termination.
        driver = null;
    }
}
