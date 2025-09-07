package com.saucedemo.stepdefinitions;

import com.saucedemo.pages.LoginPage;
import com.saucedemo.utils.DriverManager;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class LoginStepDefinitions {

    private WebDriver driver;
    private LoginPage loginPage;

    @Given("I am on the SauceDemo login page")
    public void iAmOnLoginPage() {
        driver = DriverManager.getDriver();
        driver.get("https://www.saucedemo.com/");
        loginPage = new LoginPage(driver);
    }

    @When("I login with username {string} and password {string}")
    public void iLogin(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();
    }

    @Then("I should be redirected to the inventory page")
    public void verifyInventoryPage() {
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"),
                "Expected to be on inventory page but was: " + driver.getCurrentUrl());
        DriverManager.quitDriver();
    }

    @Then("I should see an error message {string}")
    public void verifyErrorMessage(String expectedError) {
        String actualError = loginPage.getErrorMessage();
        Assert.assertTrue(actualError.contains(expectedError),
                "Expected error: " + expectedError + " but got: " + actualError);
        DriverManager.quitDriver();
    }
}
