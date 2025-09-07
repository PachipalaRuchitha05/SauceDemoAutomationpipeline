package com.saucedemo.tests;

import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.CheckoutPage;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class CheckoutTest extends BaseTest {

    private void loginAndGoToCheckout() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(7));
        wait.until(ExpectedConditions.urlContains("inventory.html"));

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addFirstItemToCart();

        // wait for badge then open cart
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("shopping_cart_badge")));
        inventoryPage.openCart();

        wait.until(ExpectedConditions.urlContains("cart.html"));

        CartPage cartPage = new CartPage(driver);
        cartPage.clickCheckout();

        // ensure checkout step one is visible
        wait.until(ExpectedConditions.urlContains("checkout-step-one.html"));
    }

    @Test
    public void checkoutEmptyFieldsTest() {
        loginAndGoToCheckout();
        CheckoutPage checkoutPage = new CheckoutPage(driver);

        // ensure we are on step-one
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(7));
        wait.until(ExpectedConditions.urlContains("checkout-step-one.html"));

        checkoutPage.clickContinue();

        // wait for error to appear
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='error']")));

        String error = checkoutPage.getErrorMessage();
        Assert.assertTrue(error.contains("First Name is required"),
                "Expected error about first name, but got: " + error);
    }

    @Test
    public void checkoutWithValidInfoTest() {
        loginAndGoToCheckout();
        CheckoutPage checkoutPage = new CheckoutPage(driver);

        checkoutPage.enterFirstName("John");
        checkoutPage.enterLastName("Doe");
        checkoutPage.enterPostalCode("12345");
        checkoutPage.clickContinue();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(7));
        wait.until(ExpectedConditions.urlContains("checkout-step-two.html"));

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("checkout-step-two"),
                "Expected to be on checkout step two but was: " + currentUrl);
    }

    @Test
    public void verifyCheckoutStepOneUrlTest() {
        loginAndGoToCheckout();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(7));
        wait.until(ExpectedConditions.urlContains("checkout-step-one.html"));

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("checkout-step-one"),
                "Expected to be on checkout step one but was: " + currentUrl);
    }

    @Test
    public void finishCheckoutTest() {
        loginAndGoToCheckout();
        CheckoutPage checkoutPage = new CheckoutPage(driver);

        checkoutPage.enterFirstName("Jane");
        checkoutPage.enterLastName("Smith");
        checkoutPage.enterPostalCode("67890");
        checkoutPage.clickContinue();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(7));
        wait.until(ExpectedConditions.urlContains("checkout-step-two.html"));

        // finish and wait for complete page
        checkoutPage.clickFinish();
        wait.until(ExpectedConditions.urlContains("checkout-complete.html"));

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("checkout-complete"),
                "Expected to be on checkout complete page but was: " + currentUrl);
    }

    @Test
    public void verifyCompleteMessageTest() {
        loginAndGoToCheckout();
        CheckoutPage checkoutPage = new CheckoutPage(driver);

        checkoutPage.enterFirstName("Mike");
        checkoutPage.enterLastName("Taylor");
        checkoutPage.enterPostalCode("11111");
        checkoutPage.clickContinue();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(7));
        wait.until(ExpectedConditions.urlContains("checkout-step-two.html"));

        checkoutPage.clickFinish();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("complete-header")));
        String message = checkoutPage.getCompleteMessage();
        Assert.assertTrue(message.toUpperCase().contains("THANK YOU"), "Expected THANK YOU message but got: " + message);
    }
}
