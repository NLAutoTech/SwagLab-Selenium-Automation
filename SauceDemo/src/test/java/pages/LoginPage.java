package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
	  WebDriver driver;

	    //LOCATORS
	    private By username = By.id("user-name");
	    private By password = By.id("password");
	    private By loginButton = By.id("login-button");
	    private By ErrorMsg = By.cssSelector("[data-test='error']");

	    public LoginPage(WebDriver driver) {
	        super(driver);
	    }

	    public void enterUsername(String user) {
	        type(username, user);
	    }

	    public void enterPassword(String pass) {
	        type(password, pass);
	    }

	    public void clickLoginButton() {
	        click(loginButton);
	    }

	    public void login(String user, String pass) {
	        enterUsername(user);
	        enterPassword(pass);
	        clickLoginButton();
	    }

	    public String getErrorMessage() {
	        return getText(ErrorMsg);
	    }

	    public boolean isErrorDisplayed() {
	        return isVisible(ErrorMsg);
	    }
	    
}


