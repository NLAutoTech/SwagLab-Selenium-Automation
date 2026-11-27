package tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.InventoryPage;
import pages.LoginPage;
import utils.ConfigReader;

public class CartTest extends BaseTest{
    LoginPage lp;
    InventoryPage ip;
    CartPage cp;
    @BeforeMethod
    public void initPages() {
        lp = new LoginPage(driver);
        ip = new InventoryPage(driver);
        cp = new CartPage(driver);
        lp.login(ConfigReader.get("username"), ConfigReader.get("password"));
    }
    @Test
    public void addedItemAppearsInCartTest() {
        String product = "Sauce Labs Backpack";
        ip.addToCart(product);
        ip.openCart();
        Assert.assertEquals(cp.getPageTitle(), "Your Cart");
        Assert.assertTrue(cp.isItemInCart(product));
    }
    @Test
    public void itemCountAndBadgeMatchTest() {
    	ip.addToCart("Sauce Labs Backpack");
    	ip.addToCart("Sauce Labs Fleece Jacket");
    	ip.openCart();
    	int itemCount = cp.getItemCount();
    	int badgeCount = cp.getCartCount();
    	Assert.assertEquals(itemCount, 2);
    	Assert.assertEquals(itemCount, badgeCount);
    }
    @Test
    public void removeItemInCartTest() {
    	String product = "Sauce Labs Backpack";
    	ip.addToCart(product);
    	ip.openCart();
    	cp.removeFromCart(product);
    	 Assert.assertFalse(cp.isItemInCart(product));
    	 Assert.assertTrue(cp.isCartEmpty());
    }
    @Test
    public void continueShoppingTest() {
        String product = "Sauce Labs Backpack";
        ip.addToCart(product);
        ip.openCart();
        cp.continueShopping();
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
        Assert.assertEquals(ip.getProductCount(), 6);
    }
    @Test
    public void checkOutTest() {
        String product = "Sauce Labs Backpack";
        ip.addToCart(product);
        ip.openCart();
    	cp.checkout();
    	Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-one"));
    
    }
    @Test
    public void cartPriceMatchesTest() {
    	double expectedPrice = ip.getProductPrices().get(0);
    	ip.addToCart("Sauce Labs Backpack");
    	ip.openCart();
    	double actualPrice = cp.getProductPrices().get(0);
    	Assert.assertEquals(actualPrice, expectedPrice);
    }
    @Test
    public void cartTotalPriceTest() {
    	List<Double> prices = ip.getProductPrices();
    	double expectedTotal = prices.get(0) + prices.get(3); 
    	ip.addToCart("Sauce Labs Backpack");
    	ip.addToCart("Sauce Labs Fleece Jacket");
    	ip.openCart();
    	double actualTotal = cp.getTotalPrice();
    	Assert.assertEquals(expectedTotal, actualTotal,0.01);
    }
    
    
}


