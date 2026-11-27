package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckOutCompletePage extends BasePage {
	public CheckOutCompletePage(WebDriver driver) {
        super(driver);
    }

    private By confirmationTitle =
            By.className("complete-header");

    private By confirmationMessage =
            By.className("complete-text");

    private By backHomeBtn = By.id("back-to-products");

    public String getConfirmationTitle() {
        return getText(confirmationTitle);
    }

    public String getConfirmationMessage() {
        return getText(confirmationMessage);
    }

    public void clickBackHome() {
        click(backHomeBtn);
    }
    private By generatePdfBtn =
    	    By.xpath("//button[normalize-space()='Generate PDF order']");

    	public void clickGeneratePdf() {
    	    click(generatePdfBtn);
    	}
}

