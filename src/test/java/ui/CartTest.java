package ui;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
//import pages.CartPage;
import pages.InventoryPage;
import pages.LoginPage;
import utils.ConfigReader;

public class CartTest extends BaseTest {
	@BeforeMethod(alwaysRun= true)
	public void openSite() {
		driver.get(ConfigReader.get("base.url"));		
	}
	
	@DataProvider(name = "products")
	public Object[][] products() {
	    return new Object[][] {
	        {"Sauce Labs Backpack"},
	        {"Sauce Labs Bike Light"},
	        {"Sauce Labs Bolt T-Shirt"},
	        {"Sauce Labs Fleece Jacket"},
	        {"Sauce Labs Onesie"},
	        {"Test.allTheThings() T-Shirt (Red)"}
	    };
	}

	@Test(dataProvider = "products",groups = {"smoke" , "regression"})
	public void addEachProductToCart(String productName) {
	    new LoginPage(driver).login(ConfigReader.get("username"), ConfigReader.get("password"));

	    InventoryPage inventoryPage = new InventoryPage(driver);
	    inventoryPage.addProductToCart(productName);

	    Assert.assertEquals(inventoryPage.getCartCount(), "1");

	    inventoryPage.openCart();
	    Assert.assertEquals(new CartPage(driver).getFirstItemName(), productName);
	}
	
}
