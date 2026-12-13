package ui;

	import base.BaseTest;
	import java.util.ArrayList;
	import java.util.Collections;
	import java.util.List;
	import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
	import pages.InventoryPage;
	import pages.LoginPage;
	import utils.ConfigReader;

	public class SortTest extends BaseTest {
		@BeforeMethod(alwaysRun= true)
		public void openSite() {
			driver.get(ConfigReader.get("base.url"));		
		}
	    @Test(groups = {"regression"})
	    public void sortPriceLowToHigh() {
	        new LoginPage(driver).login(ConfigReader.get("username"), ConfigReader.get("password"));

	        InventoryPage inventoryPage = new InventoryPage(driver);
	        inventoryPage.sortBy("Price (low to high)");

	        List<Double> actual = inventoryPage.getAllPrices();
	        System.out.println("Prices on page: " + actual);
	        List<Double> expected = new ArrayList<>(actual);
	        Collections.sort(expected);

	        Assert.assertEquals(actual, expected);
	}
}
