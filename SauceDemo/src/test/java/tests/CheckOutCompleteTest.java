package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.CheckOutCompletePage;
import pages.CheckOutStepOnePage;
import pages.CheckOutStepTwoPage;
import pages.InventoryPage;
import pages.LoginPage;
import utils.ConfigReader;


public class CheckOutCompleteTest extends BaseTest {
	LoginPage lp;
    InventoryPage ip;
    CartPage cp;
    CheckOutStepOnePage step1;
    CheckOutStepTwoPage step2;
    CheckOutCompletePage check;
    @BeforeMethod
    public void initPages() {
        lp = new LoginPage(driver);
        ip = new InventoryPage(driver);
        cp = new CartPage(driver);
        step1 = new CheckOutStepOnePage(driver);
        step2 = new CheckOutStepTwoPage(driver);
        check = new CheckOutCompletePage(driver);
        lp.login(ConfigReader.get("username"), ConfigReader.get("password"));
    }
    @Test
    public void verifyOrderConfirmation() {

        ip.addToCart("Sauce Labs Backpack");
        ip.openCart();
        cp.checkout();

        step1.fillDetails("Test", "User", "400001");
        step1.clickContinue();

        step2.clickFinish();

        CheckOutCompletePage complete = new CheckOutCompletePage(driver);
        Assert.assertEquals(complete.getConfirmationTitle(),
            "Thank you for your order!");
        Assert.assertEquals(complete.getConfirmationMessage(),
            "Your order has been dispatched, and will arrive just as fast as the pony can get there!");
    }
    @Test
    public void verifyCancelButton() {

        ip.addToCart("Sauce Labs Backpack");
        ip.openCart();
        cp.checkout();
        step1.fillDetails("Test", "User", "400001");
        step1.clickContinue();
        step2.clickCancel();
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"),
            "User should navigate back to Products page");
    }
    
}

