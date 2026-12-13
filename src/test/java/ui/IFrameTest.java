package ui;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

//import org.openqa.selenium.By;
//import org.openqa.selenium.WebElement;


import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.IframePage;
import utils.ConfigReader;

public class IFrameTest extends BaseTest{
	
@BeforeMethod
public void openSite() {
	driver.get(ConfigReader.get("url2"));
	WebElement frameclick = driver.findElement(By.xpath("//a[normalize-space()='Frames']"));
	frameclick.click();
	WebElement iframeclick = driver.findElement(By.xpath("//a[normalize-space()='iFrame']"));
	iframeclick.click();	
}

	@Test
	public void canTypeInsideIframe() {
	IframePage p = new IframePage(driver);
	p.typeInEditor("Hello iframe");
	Assert.assertEquals(p.getEditorText(), "Your content goes here.Hello iframe");
	Assert.assertTrue(p.getHeading().contains("iFrame"));
		}		
}
