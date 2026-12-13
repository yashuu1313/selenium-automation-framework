package ui;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.ScrollPage;
import utils.ConfigReader;

public class ScrollTest extends BaseTest{

	@BeforeMethod
	public void openSIte() {
		driver.get(ConfigReader.get("url2") );
		WebElement e = driver.findElement(By.xpath("//a[normalize-space()='Large & Deep DOM']"));
		e.click();
	}
	@Test
	public void dcanScrollToBottom() {
		ScrollPage page = new ScrollPage(driver);
		Assert.assertEquals(page.getPosition(),0,"Page should start at the top");
		page.scrollDown();
		Assert.assertTrue(page.getPosition() > 0 , "page did not scroll");
	}
}
