package pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



public class BasePage {
	protected WebDriver driver;
    protected WebDriverWait wait;

    private By cartBadge = By.className("shopping_cart_badge");

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected WebElement waitForVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void type(By locator, String text) {
        WebElement element = waitForVisible(locator);
        element.clear();
        element.sendKeys(text);
    }

    protected String getText(By locator) {
        return waitForVisible(locator).getText();
    }

    // Reads whatever is on the page right now. Returns an empty list if nothing matches.
    protected List<String> getTexts(By locator) {
        List<String> texts = new ArrayList<>();
        for (WebElement e : driver.findElements(locator)) {
            texts.add(e.getText());
        }
        return texts;
    }

    // True if the element shows up within 2 seconds, false if not. Never throws.
    protected boolean isVisible(By locator) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(2))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    protected void waitForUrlContains(String part) {
        wait.until(ExpectedConditions.urlContains(part));
    }

    // The cart badge is in the header on every screen after login, so it lives here.
    public int getCartCount() {
        if (isVisible(cartBadge)) {
            return Integer.parseInt(driver.findElement(cartBadge).getText());
        }
        return 0;
    }
    protected void waitForUrlNotContains(String part) {
        wait.until(ExpectedConditions.not(ExpectedConditions.urlContains(part)));
    }

	
	
	
}
