package com.saucedemo.tests;

import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class CartTest extends BaseTest {

    private void loginAndAddToCart() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();

        // wait for inventory page to load
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(7));
        wait.until(ExpectedConditions.urlContains("inventory.html"));

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addFirstItemToCart();

        // wait for cart badge to appear (item added)
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("shopping_cart_badge")));

        inventoryPage.openCart();

        // wait for cart page to load
        wait.until(ExpectedConditions.urlContains("cart.html"));
    }

    @Test
    public void verifyCartPageUrlTest() {
        loginAndAddToCart();
        Assert.assertTrue(driver.getCurrentUrl().contains("cart.html"),
                "Expected to be on the cart page but was: " + driver.getCurrentUrl());
    }

    @Test
    public void continueShoppingTest() {
        loginAndAddToCart();
        CartPage cartPage = new CartPage(driver);
        cartPage.continueShopping();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(7));
        wait.until(ExpectedConditions.urlContains("inventory.html"));

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("inventory"),
                "Expected to be redirected to inventory page but was: " + currentUrl);
    }

    @Test
    public void checkoutButtonTest() {
        loginAndAddToCart();
        CartPage cartPage = new CartPage(driver);
        cartPage.clickCheckout();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(7));
        wait.until(ExpectedConditions.urlContains("checkout-step-one.html"));

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("checkout-step-one"),
                "Expected to be redirected to checkout step one but was: " + currentUrl);
    }

    @Test
    public void cartPageHasItemsTest() {
        loginAndAddToCart();

        // check cart items are present
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(7));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".cart_item")));

        boolean itemPresent = driver.findElements(By.cssSelector(".cart_item")).size() > 0;
        Assert.assertTrue(itemPresent, "Expected at least one item in the cart but none found!");
    }

    @Test
    public void cartPageIconBadgeTest() {
        loginAndAddToCart();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(7));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("shopping_cart_badge")));

        String badge = driver.findElement(By.className("shopping_cart_badge")).getText();
        Assert.assertEquals(badge, "1", "Expected cart badge count to be 1 but was: " + badge);
    }
}
