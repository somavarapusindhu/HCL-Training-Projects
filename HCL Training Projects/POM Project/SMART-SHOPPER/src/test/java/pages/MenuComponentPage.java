package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import extensions.CommonExtensions;

public class MenuComponentPage {
    private final CommonExtensions actions;

    private final By btnMenu = By.id("react-burger-menu-btn");
    private final By btnCloseMenu = By.id("react-burger-cross-btn");
    private final By lnkAllItems = By.id("inventory_sidebar_link");
    private final By lnkAbout = By.id("about_sidebar_link");
    private final By lnkLogout = By.id("logout_sidebar_link");
    private final By lnkResetAppState = By.id("reset_sidebar_link");

    public MenuComponentPage(WebDriver driver) {
        actions = new CommonExtensions(driver);
    }

    public void openMenu() { actions.click(btnMenu); }
    public void closeMenu() { actions.click(btnCloseMenu); }
    public void clickAllItems() { actions.click(lnkAllItems); }
    public void clickAbout() { actions.click(lnkAbout); }
    public void logout() { actions.click(lnkLogout); }
    public void resetAppState() { actions.click(lnkResetAppState); }
}
