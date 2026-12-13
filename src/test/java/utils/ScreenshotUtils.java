package utils;

import java.io.File;

//import java.io.File;
//import java.nio.file.Paths;
//import java.nio.file.StandardCopyOption;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtils{
	public static void takeScreenshot(WebDriver driver, String testName)  {
		
		try {
		 // convert(typecast) webdriver into Takesscreenshot
		 TakesScreenshot ts = (TakesScreenshot) driver;
		
		 //capture the screenshot and store it in a temporary source
		 File sourcefile = ts.getScreenshotAs(OutputType.FILE);
		
		 //create folder if it does not exist to store the screenshot
		 File folder = new File("screenshots");
		 if(!folder.exists()) {
			folder.mkdir();
		 }
		 // prepare the file name and destination path
		 String fileName = testName + "_" + System.currentTimeMillis() + ".png";
		 String fullPath = "screenshots/" + fileName;
		 File destinationFile = new File(fullPath);
		
		 //copy screenshot from sourcefile to destinationFile
		 FileUtils.copyFile(sourcefile, destinationFile);
	
		} catch(Exception e) {
			e.printStackTrace();
	  }
		
	}
}