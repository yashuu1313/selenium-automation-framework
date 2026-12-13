package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class UploadPage extends BasePage {
	 private final By fileInput = By.id("file-upload");
	 private final By uploadButton = By.id("file-submit");
	 private final By heading = By.tagName("h3");
	 private final By fileName = By.id("uploaded-files");
	 
	 public UploadPage(WebDriver driver) {
	 super(driver);
 }
	 public void uploadFile(String filePath){
		 driver.findElement(fileInput).sendKeys(filePath);
		 click(uploadButton);
	 }
	 public String getHeading() {
		 return getText(heading);
	 }
	 public String getUploadedFileName() {
		 return getText(fileName);
	 }
}
