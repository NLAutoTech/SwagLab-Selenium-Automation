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

public class EndToEndTest extends BaseTest {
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
    
    @Test (groups = {"EndToEnd"})
    public void EndToEnd(){
        // Step 1: Verify inventory page
        Assert.assertEquals(ip.getProductCount(), 6);

        // Step 2: Add product to cart
        String product = "Sauce Labs Backpack";
        ip.addToCart(product);
        
        Assert.assertEquals(ip.getCartCount(), 1);
        // Step 3: Open cart and verify product
        ip.openCart();
        Assert.assertEquals(cp.getPageTitle(), "Your Cart");
        Assert.assertTrue(cp.isItemInCart(product));
        
        // Step 4: Proceed to checkout
        cp.checkout();
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-one"));
        
        // Step 5: Enter customer details
        step1.fillDetails("Test", "User", "400001");
        step1.clickContinue();
        
        // Step 6: Verify checkout overview
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-two"));
        
        // Step 7: Complete purchase
        step2.clickFinish();
        
        // Step 8: Verify order confirmation
        Assert.assertEquals(check.getConfirmationTitle(),"Thank you for your order!");
        Assert.assertEquals(check.getConfirmationMessage(),"Your order has been dispatched, and will arrive just as fast as the pony can get there!");
    }
}


