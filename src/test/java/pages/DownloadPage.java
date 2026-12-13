package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DownloadPage extends BasePage {
	private final By firstFileLink = By.cssSelector(".example a");
	
	public DownloadPage(WebDriver driver) {
		super(driver);
	}
	public String getFirstFileName() {
		return getText(firstFileLink);
	}
	public void clickFirstFile() {
		click(firstFileLink);
	}
}
