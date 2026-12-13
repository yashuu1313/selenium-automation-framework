package ui;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
//import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.InventoryPage;
import pages.LoginPage;
import utils.ConfigReader;
//import utils.ConfigReader;

public class LoginTest extends BaseTest {
	
	// Table 1: users who SHOULD log in successfully
	@BeforeMethod(alwaysRun= true)
	public void openSite() {
		driver.get(ConfigReader.get("base.url"));		
	}
	
	@DataProvider(name = "validUsers")
	public Object[][] validUsers() {
	    return new Object[][] {
	        {"standard_user", "secret_sauce"},
	        {"problem_user", "secret_sauce"},
	        {"performance_glitch_user", "secret_sauce"},
	        {"error_user", "secret_sauce"},
	        {"visual_user", "secret_sauce"}
	    };
	}

	@Test(dataProvider = "validUsers", groups = {"smoke", "regression"})
	public void validUsersCanLogin(String username, String password) {
	    LoginPage lp =  new LoginPage(driver);
	    lp.login(username, password);
	    Assert.assertEquals(new InventoryPage(driver).getPageTitle(), "Products");
	}

	// Table 2: logins that SHOULD fail, with the error we expect
	@DataProvider(name = "invalidLogins")
	public Object[][] invalidLogins() {
	    return new Object[][] {
	        {"locked_out_user", "secret_sauce", "locked out"},
	        {"random_user", "wrong_pass", "do not match"},
	        {"standard_user", "wrong_pass", "do not match"},
	        {"", "secret_sauce", "Username is required"},
	        {"standard_user", "", "Password is required"}
	    };
	}

	@Test(dataProvider = "invalidLogins", groups = {"regression"})
	public void invalidLoginsShowError(String username, String password, String expectedError) {
	    LoginPage loginPage = new LoginPage(driver);
	    loginPage.login(username, password);
	    Assert.assertTrue(loginPage.getErrorMessage().contains(expectedError));
	}
}
