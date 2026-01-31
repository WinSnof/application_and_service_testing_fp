package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class InventoryPage {

    private final WebDriver driver;

    private final By title = By.className("title");
    private final By addToCartBackpack = By.id("add-to-cart-sauce-labs-backpack");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By removeButton = By.id("remove-sauce-labs-backpack");
    private final By menuButton = By.id("react-burger-menu-btn");
    private final By logoutLink = By.id("logout_sidebar_link");
    private final By sortContainer = By.className("product_sort_container");
    private final By firstInventoryName = By.className("inventory_item_name");
    private final By inventoryDetailsName = By.className("inventory_details_name");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getTitleText() {
        return driver.findElement(title).getText();
    }

    public void addBackpackToCart() {
        driver.findElement(addToCartBackpack).click();
    }

    public String getCartBadgeCount() {
        return driver.findElement(cartBadge).getText();
    }

    public void removeBackpack() {
        driver.findElement(removeButton).click();
    }

    public void logout() {
        driver.findElement(menuButton).click();
        driver.findElement(logoutLink).click();
    }

    public boolean isCartBadgePresent() {
        return !driver.findElements(cartBadge).isEmpty();
    }

    public void selectSortOption(String value) {
        Select sortSelect = new Select(driver.findElement(sortContainer));
        sortSelect.selectByValue(value);
    }

    public String getFirstItemName() {
        return driver.findElement(firstInventoryName).getText();
    }

    public void openFirstItemDetails() {
        driver.findElement(firstInventoryName).click();
    }

    public String getDetailsItemName() {
        return driver.findElement(inventoryDetailsName).getText();
    }
}
