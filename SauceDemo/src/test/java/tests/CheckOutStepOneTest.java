package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import dataProvider.LoginData;
import pages.CartPage;
import pages.CheckOutStepOnePage;
import pages.InventoryPage;
import pages.LoginPage;
import utils.ConfigReader;

public class CheckOutStepOneTest extends BaseTest {
    LoginPage lp;
    InventoryPage ip;
    CartPage cp;
    CheckOutStepOnePage step1;
    
    @BeforeMethod(alwaysRun = true)
    public void initPages() {
        lp = new LoginPage(driver);
        ip = new InventoryPage(driver);
        cp = new CartPage(driver);
        step1 = new CheckOutStepOnePage(driver);
        lp.login(ConfigReader.get("username"), ConfigReader.get("password"));
    }
    
    @Test
    public void validDetailsTest() throws InterruptedException {
        ip.addToCart("Sauce Labs Backpack");
        ip.openCart();
        cp.checkout();
        step1.fillDetails("Test", "User", "400001");
        step1.clickContinue();
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-two"));
    }
    @Test(dataProvider = "checkoutData", dataProviderClass = LoginData.class)
    public void missingFieldTest(String first, String last, String postal, String expectedError) throws InterruptedException {
        ip.addToCart("Sauce Labs Backpack");
        ip.openCart();
        cp.checkout();
        System.out.println(driver.getCurrentUrl());
        step1.fillDetails(first, last, postal);
        step1.clickContinueExpectingError();
        Assert.assertEquals(step1.getErrorMessage(), expectedError);
    }
}

