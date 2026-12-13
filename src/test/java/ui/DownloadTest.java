package ui;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.DownloadPage;
import utils.ConfigReader;


public class DownloadTest extends BaseTest {

	@BeforeMethod
	public void openSite() {
		driver.get(ConfigReader.get("url2"));
		WebElement e = driver.findElement(By.xpath("//a[normalize-space()='File Download']"));
		e.click();
	}
	
	@Test
	public void canDownloadFile() {
	    DownloadPage page = new DownloadPage(driver);
	    //we are creating a download folder in our project to store files
	    File folder = new File("downloads");
	    folder.mkdirs();

	    // 1. Empty the folder first
	    File[] oldFiles = folder.listFiles();
	       if (oldFiles != null) {
	          for (File f : oldFiles) {
	            f.delete();
	        }
	    }

	    // 2. Click the download link
	     page.clickFirstFile();

	    // 3. Wait until one finished, non-empty file is in the folder
	        new WebDriverWait(driver, Duration.ofSeconds(15)).until(d -> {
	        File[] files = folder.listFiles();
	        if (files == null || files.length == 0) {
	            return false;
	        }
	        
	        for (File f : files) {
	            if (f.getName().endsWith(".crdownload") || f.length() == 0) {
	                return false;
	            }
	        }
	        return true;
	    });

	    // 4. Check the result
	    File[] downloaded = folder.listFiles();
	    Assert.assertEquals(downloaded.length, 1, "Expected exactly one downloaded file");
	    Assert.assertTrue(downloaded[0].length() > 0, "Downloaded file is empty");
	}
}
