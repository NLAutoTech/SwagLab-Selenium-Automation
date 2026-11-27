package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.CheckOutStepOnePage;
import pages.CheckOutStepTwoPage;
import pages.InventoryPage;
import pages.LoginPage;
import utils.ConfigReader;

public class CheckOutStepTwoTest extends BaseTest {
    LoginPage lp;
    InventoryPage ip;
    CartPage cp;
    CheckOutStepOnePage step1;
    CheckOutStepTwoPage step2;
    
    @BeforeMethod
    public void initPages() {
        lp = new LoginPage(driver);
        ip = new InventoryPage(driver);
        cp = new CartPage(driver);
        step1 = new CheckOutStepOnePage(driver);
        step2 = new CheckOutStepTwoPage(driver);
        lp.login(ConfigReader.get("username"), ConfigReader.get("password"));
    }
    
    @Test
    public void verifyCheckOutOverview() {
        ip.addToCart("Sauce Labs Backpack");
        ip.openCart();
        cp.checkout();
        step1.fillDetails("Test", "User", "400001");
        step1.clickContinue();
        Assert.assertEquals(step2.getProductName(),"Sauce Labs Backpack");
        Assert.assertEquals(step2.getProductPrice(),"$29.99");
        Assert.assertEquals(step2.getPaymentInfo(), "SauceCard #31337");    
        Assert.assertEquals(step2.getShippingInfo(),"Free Pony Express Delivery!");
    }
    @Test
    public void verifyPriceCalculation() {

        ip.addToCart("Sauce Labs Backpack");
        ip.openCart();
        cp.checkout();

        step1.fillDetails("Test", "User", "400001");
        step1.clickContinue();

        // Extract values
        String itemText = step2.getItemTotal();
        String taxText = step2.getTax();
        String totalText = step2.getTotal();

        // Convert String values into double
        double item = Double.parseDouble(itemText.replace("Item total: $", ""));
        double tax = Double.parseDouble(taxText.replace("Tax: $", ""));
        double total = Double.parseDouble(totalText.replace("Total: $", ""));

        // Validate calculation
        Assert.assertEquals(item + tax, total, 0.01);
    }
    
    
    
    
}

