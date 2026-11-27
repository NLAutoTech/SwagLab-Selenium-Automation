package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckOutStepOnePage extends BasePage {
    public CheckOutStepOnePage(WebDriver driver) {
    	super(driver);
    }
    private By firstName = By.id("first-name");
    private By lastName = By.id("last-name");
    private By zipCode = By.id("postal-code");
    private By cancelBtn = By.id("cancel");
    private By continueBtn = By.id("continue");
    private By errorMsg = By.cssSelector("[data-test='error']");
    
    public void enterFirstName(String first) {
    	type(firstName, first);
    }
    public void enterLastName(String last) {
    	type(lastName, last);
    }
    public void enterPostalCode(String zip) {
    	type(zipCode, zip);
    }
    public void fillDetails(String first, String last, String zip) {
        enterFirstName(first);
        enterLastName(last);
        enterPostalCode(zip);	
    }
    // Use when the details are valid: waits for the next screen
    public void clickContinue() {
        click(continueBtn);
        waitForUrlContains("checkout-step-two");
    }

    // Use when you expect a validation error: stays on this screen
    public void clickContinueExpectingError() {
        click(continueBtn);
    }

    public String getErrorMessage() {
        return getText(errorMsg);
    }

    public void clickCancel() {
        click(cancelBtn);
        waitForUrlContains("cart");
    }
    
    
}


