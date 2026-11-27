package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class InventoryPage extends BasePage {
	private By pageTitle = By.className("title");
    private By productNames = By.className("inventory_item_name");
    private By productPrices = By.className("inventory_item_price");
    private By sortDropdown = By.className("product_sort_container");
    private By cartIcon = By.className("shopping_cart_link");
    private By cartBadge = By.className("shopping_cart_badge");
    private By menuButton = By.id("react-burger-menu-btn");
    private By logoutLink = By.id("logout_sidebar_link");
	  

    public InventoryPage(WebDriver driver) {
    	super(driver);
    } 
    public String getPageTitle() {
        return getText(pageTitle);
    }

    public int getProductCount() {
        return getProductNames().size();
    }

    public List<String> getProductNames() {
        waitForVisible(pageTitle);
        return getTexts(productNames);
    }

    public List<Double> getProductPrices() {
        waitForVisible(pageTitle);
        List<Double> prices = new ArrayList<>();
        for (String text : getTexts(productPrices)) {
            prices.add(Double.parseDouble(text.replace("$", "")));
        }
        return prices;
    }

    public void sortBy(String value) {          // az, za, lohi, hilo
        new Select(waitForVisible(sortDropdown)).selectByValue(value);
    }

    public void addToCart(String productName) {
        click(By.id("add-to-cart-" + productName.toLowerCase().replace(" ", "-")));
    }

    public void removeFromCart(String productName) {
        click(By.id("remove-" + productName.toLowerCase().replace(" ", "-")));
    }

    public boolean isProductAdded(String productName) {
        String id = "remove-" + productName.toLowerCase().replace(" ", "-");
        return !driver.findElements(By.id(id)).isEmpty();
    }
    public int getCartCount() {
        List<WebElement> badge = driver.findElements(cartBadge);
        return badge.isEmpty() ? 0 : Integer.parseInt(badge.get(0).getText());
    	}
    public void openCart() {
        click(cartIcon);
        waitForUrlContains("cart");
    }

    public void logout() {
        click(menuButton);
        System.out.println("menu clicked");
        waitForVisible(logoutLink);
        System.out.println("waited");
        click(logoutLink);
        System.out.println("clicklogout");

        waitForUrlNotContains("inventory");
    }
   
    }
