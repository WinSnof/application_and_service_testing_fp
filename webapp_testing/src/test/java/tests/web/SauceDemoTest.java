package tests.web;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.web.InventoryPage;
import pages.web.LoginPage;

public class SauceDemoTest extends BaseTest {

    @Test
    public void testLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        Assert.assertEquals(inventoryPage.getTitleText(), "Products");
    }

    @Test
    public void testAddProductToCart() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addBackpackToCart();

        Assert.assertEquals(inventoryPage.getCartBadgeCount(), "1");
    }

    @Test
    public void testRemoveProductFromCart() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addBackpackToCart();
        Assert.assertTrue(inventoryPage.isCartBadgePresent(), "Корзина должна быть не пуста");
        inventoryPage.removeBackpack();
        Assert.assertFalse(inventoryPage.isCartBadgePresent(), "Индикатор корзины должен исчезнуть");
    }

    @Test
    public void testLogout() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.logout();

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("index.html") || currentUrl.equals("https://www.saucedemo.com/"),
                "После логаута мы должны быть на главной странице");
    }

    @Test
    public void testSortZtoA() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.selectSortOption("za");

        Assert.assertEquals(inventoryPage.getFirstItemName(), "Test.allTheThings() T-Shirt (Red)");
    }

    @Test
    public void testItemDetailsPage() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        String expectedName = inventoryPage.getFirstItemName();

        inventoryPage.openFirstItemDetails();

        Assert.assertEquals(inventoryPage.getDetailsItemName(), expectedName);
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory-item.html"), "URL должен содержать id товара");
    }
}
