package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
    private WebDriver driver;

    private By cartTitle = By.className("title");
    private By checkoutButton = By.id("checkout");
    private By removeButton = By.cssSelector("button[data-test='remove-sauce-labs-backpack']");
    private By continueShoppingButton = By.id("continue-shopping");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isCartPageDisplayed() {
        return driver.findElement(cartTitle).isDisplayed();
    }

    public void clickCheckout() {
        driver.findElement(checkoutButton).click();
    }

    public void removeItem() {
        driver.findElement(removeButton).click();
    }

    public void continueShopping() {
        driver.findElement(continueShoppingButton).click();
    }
}
