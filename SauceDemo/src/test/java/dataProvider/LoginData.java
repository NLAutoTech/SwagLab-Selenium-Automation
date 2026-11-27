package dataProvider;

import org.testng.annotations.DataProvider;

import utils.ExcelReader;

public class LoginData {
	private static final String FILE = "src/test/resources/testdata.xlsx";

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        return ExcelReader.getData(FILE, "LoginData");
    }
    @DataProvider(name = "positiveLogin")
    public Object[][] getValidLoginData() {
        return ExcelReader.getData(FILE, "PositiveTest");
    }
    @DataProvider(name = "checkoutData")
    public Object[][] getCheckoutData() {
        return ExcelReader.getData(FILE, "CheckoutData");
    }


}
