package ui;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import utils.ConfigReader;

public class SmokeTest extends BaseTest {
 
	@Test
	
	public void openSite() {
		driver.get(ConfigReader.get("base.url"));
	}
	public void verifyPageTitle() {
		Assert.assertEquals(driver.getTitle(), "Swag Labs");
	}
}
