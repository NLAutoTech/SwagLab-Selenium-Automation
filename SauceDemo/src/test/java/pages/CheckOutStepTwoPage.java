package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckOutStepTwoPage extends BasePage{
	public CheckOutStepTwoPage(WebDriver driver) {
    	super(driver);
    }
	// Product details
    private By productName = By.className("inventory_item_name");
    private By productPrice = By.className("inventory_item_price");

    // Payment and shipping
    private By paymentInfo = By.xpath("(//div[@class='summary_value_label'])[1]");
    private By shippingInfo = By.xpath("(//div[@class='summary_value_label'])[2]");

    // Price details
    private By itemTotal = By.className("summary_subtotal_label");
    private By tax = By.className("summary_tax_label");
    private By total = By.className("summary_total_label");

    // Buttons
    private By finishBtn = By.id("finish");
    private By cancelBtn = By.id("cancel");

    public String getProductName() {
        return getText(productName);
    }

    public String getProductPrice() {
        return getText(productPrice);
    }

    public String getPaymentInfo() {
        return getText(paymentInfo);
    }

    public String getShippingInfo() {
        return getText(shippingInfo);
    }

    public String getItemTotal() {
        return getText(itemTotal);
    }

    public String getTax() {
        return getText(tax);
    }

    public String getTotal() {
        return getText(total);
    }

    public void clickFinish() {
        click(finishBtn);
    }

    public void clickCancel() {
        click(cancelBtn);
    }
}

