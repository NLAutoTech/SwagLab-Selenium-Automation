package tests;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.InventoryPage;
import pages.LoginPage;
import utils.ConfigReader;

public class InventoryTest extends BaseTest {
    LoginPage lp;
    InventoryPage ip;
    @BeforeMethod(alwaysRun = true)
    public void initPages() {
        lp = new LoginPage(driver);
        ip = new InventoryPage(driver);
        lp.login(ConfigReader.get("username"), ConfigReader.get("password"));
    }
    @Test(groups = {"Inventory"})
    public void sortZtoATest() {
        ip.sortBy("za");
        List<String> actual = ip.getProductNames();
        List<String> expected = new ArrayList<>(actual);
        Collections.sort(expected, Collections.reverseOrder());
        Assert.assertEquals(actual, expected);
    }
    @Test(groups = {"Inventory"})
    public void sortAtoZTest() {
        ip.sortBy("za");   // change away from the default first
        ip.sortBy("az");   // now sort A to Z
        List<String> actual = ip.getProductNames();
        List<String> expected = new ArrayList<>(actual);
        Collections.sort(expected);
        Assert.assertEquals(actual, expected);
    }
    @Test(groups = {"Inventory"})
    public void sortHighToLow() {
    	ip.sortBy("hilo");
    	List<Double> actual = ip.getProductPrices();
    	List<Double> expected = new ArrayList<>(actual);
    	 Collections.sort(expected, Collections.reverseOrder());
        Assert.assertEquals(actual, expected);
    }
    @Test(groups = {"Inventory"})
    public void sortLowToHigh() {
    	ip.sortBy("lohi");
    	List<Double> actual = ip.getProductPrices();
    	List<Double> expected = new ArrayList<>(actual);
    	Collections.sort(expected);
    	Assert.assertEquals(actual, expected);
    }
    @Test(groups = {"Inventory"})
    public void productCountTest() {
    	int  actual = ip.getProductCount();
    	
    	Assert.assertEquals(actual, 6);
    }
    @Test(groups = {"Inventory"})
    public void productNamesTest() {
        List<String> expected = Arrays.asList(
            "Sauce Labs Backpack",
            "Sauce Labs Bike Light",
            "Sauce Labs Bolt T-Shirt",
            "Sauce Labs Fleece Jacket",
            "Sauce Labs Onesie",
            "Test.allTheThings() T-Shirt (Red)");
        Assert.assertEquals(ip.getProductNames(), expected);
    }
    @Test(groups = {"Inventory"})
    public void addOneItemTest() {
    	ip.addToCart("Sauce Labs Backpack");
    	int actual = ip.getCartCount();
    	Assert.assertEquals(actual, 1);
    }
    @Test
    public void addTwoItemTest() {
    	ip.addToCart("Sauce Labs Bike Light");
    	ip.addToCart("Sauce Labs Fleece Jacket");
    	int actual = ip.getCartCount();
    	Assert.assertEquals(actual, 2);
    }
    @Test
    public void removeFromCartTest() {
    	ip.addToCart("Sauce Labs Bike Light");
    	ip.removeFromCart("Sauce Labs Bike Light");
    	int  actual = ip.getCartCount();
    	Assert.assertEquals(actual, 0);
    }
    @Test
    public void addedProductShowsRemoveButtonTest() {
        String product = "Sauce Labs Backpack";
        ip.addToCart(product);
        Assert.assertTrue(ip.isProductAdded(product));
    }

    @Test
    public void notAddedProductHasNoRemoveButtonTest() {
        ip.addToCart("Sauce Labs Backpack");
        Assert.assertFalse(ip.isProductAdded("Sauce Labs Bike Light"));
    }
    
    @Test
    public void logoutTest() {
        ip.logout();

        Assert.assertTrue(
            driver.findElement(By.id("login-button")).isDisplayed(),
            "Login button should be displayed after logout"
        );
    }
}

