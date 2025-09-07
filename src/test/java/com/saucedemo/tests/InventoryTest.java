package com.saucedemo.tests;

import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class InventoryTest extends BaseTest {

    private void login() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
    }

    @Test
    public void inventoryPageLoadedTest() {
        login();
        InventoryPage inventoryPage = new InventoryPage(driver);
        Assert.assertTrue(inventoryPage.isInventoryPageDisplayed());
    }

    @Test
    public void addItemToCartTest() {
        login();
        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addFirstItemToCart();
        Assert.assertEquals(inventoryPage.getCartCount(), "1");
    }

    @Test
    public void logoutTest() {
        login();
        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.logout();
        Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo.com"));
    }
}
