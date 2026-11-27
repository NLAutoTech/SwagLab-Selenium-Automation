package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import dataProvider.LoginData;
import pages.LoginPage;

public class LoginTest extends BaseTest{
    LoginPage lp;

    @BeforeMethod
    public void initPages() {
        lp = new LoginPage(driver);
    }
	 @Test
  public void openSite() {
      Assert.assertEquals(driver.getTitle(), "Swag Labs");
	 }
	 
    @Test(dataProvider = "loginData", dataProviderClass = LoginData.class)
    public void negativeLoginTest(String user, String pass, String expectedError) {
        lp.login(user, pass);
        Assert.assertEquals(lp.getErrorMessage(), expectedError);
    }
    
    @Test(dataProvider = "positiveLogin", dataProviderClass = LoginData.class)
    public void positiveLoginTest(String user, String pass) {
    	lp.login(user, pass);
    }
}




