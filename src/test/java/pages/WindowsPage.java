package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class WindowsPage extends BasePage{

	private final By clickHereLink = By.linkText("Click Here");
	private final By heading = By.tagName("h3");
	private String originalWindow;
	//constructor
	public WindowsPage(WebDriver driver) {
		super(driver);
	}
	
	
	//remember originalwindow
	public void clickHere() {
		originalWindow = driver.getWindowHandle();
		click(clickHereLink);
	}
	//
	public void goToNewWindow() {
		switchToNewWindow(originalWindow);
	}
	//close and go back to original window
	public void backToOriginalWindow() {
		driver.close();
		driver.switchTo().window(originalWindow);
	}
	
	public String getHeading() {
		return getText(heading);
	}
}
