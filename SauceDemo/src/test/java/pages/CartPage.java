package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {
	private By pageTitle = By.className("title");
    private By productNames = By.className("inventory_item_name");
    private By productPrices = By.className("inventory_item_price");
    private By cartBadge = By.className("shopping_cart_badge");
    private By continueShoppingbtn = By.id("continue-shopping");
    private By checkoutbtn = By.id("checkout");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public String getPageTitle() {
        return getText(pageTitle);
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

    public void removeFromCart(String productName) {
        click(By.id("remove-" + productName.toLowerCase().replace(" ", "-")));
    }

    public int getItemCount() {
        return getProductNames().size();
    }

    public boolean isItemInCart(String name) {
        return getProductNames().contains(name);
    }

    public boolean isCartEmpty() {
        return getItemCount() == 0;
    }

    public double getTotalPrice() {
        double total = 0;
        for (double price : getProductPrices()) {
            total += price;
        }
        return total;
    }

    public void continueShopping() {
        click(continueShoppingbtn);
        waitForUrlContains("inventory");
    }

    public void checkout() {
        click(checkoutbtn);
        waitForUrlContains("checkout-step-one");
    }

}
