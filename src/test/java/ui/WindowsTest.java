package ui;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.WindowsPage;
import utils.ConfigReader;

public class WindowsTest extends BaseTest {

	@Test
	public void newWindowOpensAndWeCanComeBack() {
		WindowsPage page = new WindowsPage(driver);
		page.clickHere();
		page.goToNewWindow();
		Assert.assertEquals(page.getHeading(), "New Window");
		
		page.backToOriginalWindow();
		Assert.assertEquals(page.getHeading(),"Opening a new window");
	}
	
	@BeforeMethod
	public void openSite() {
		driver.get(ConfigReader.get("url2"));
		WebElement window = driver.findElement(By.xpath("//a[normalize-space()='Multiple Windows']"));
		window.click();
	}	
}