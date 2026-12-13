package ui;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.UploadPage;
import utils.ConfigReader;

public class UploadTest  extends BaseTest{

	@BeforeMethod
	public void openSite() {
		driver.get(ConfigReader.get("url2"));
		WebElement e = driver.findElement(By.xpath("//a[normalize-space()='File Upload']"));
		e.click();
	}
	@Test
	public void canUploadFile() {
		File file = new File("src/test/resources/sample.txt");
		UploadPage page = new UploadPage(driver);
		page.uploadFile(file.getAbsolutePath());
		
		Assert.assertEquals(page.getHeading(), "File Uploaded!");
		Assert.assertEquals(page.getUploadedFileName(), "sample.txt");
	}
}
