package pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {

	protected WebDriver driver; // browser initialize
	protected WebDriverWait wait;  // explicit wait 
	protected static final Logger log = LogManager.getLogger(BasePage.class);
	
	
	public BasePage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	}
	
	//clickWorkForLocators
	protected void click(By locator) {
		wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
	}
	//Sending text work 
	protected void type(By locator, String text) {
		WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		el.click();
		el.sendKeys(text);
	}
	
	//this return single text
	protected String getText(By locator) {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
	}
	
	//dropdown
	protected void selectByText(By locator, String text) {
		WebElement dropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        Select n = new Select(dropdown);
        n.selectByVisibleText(text);
	}
	//this return multiple text
	protected List<String> getAllTexts(By locator){
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
		List<String> texts = new ArrayList<>();
		for(WebElement el : driver.findElements(locator)) {
			texts.add(el.getText());
		}
		return texts;
	}
	//Iframe
	protected void switchToFrame(By locator) {
		//Dynamic iframe with explicit waits.
		// frameToBeAvailableAndSwitchToIt - this wait for the iframe to load and automatically switches to it. 
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(locator));
	}
	protected void switchToMainPage() {
		driver.switchTo().defaultContent();
	}
	
	//Multiple window handle
	protected void  switchToNewWindow(String originalWindow) {
		wait.until(ExpectedConditions.numberOfWindowsToBe(2));
		for(String handle : driver.getWindowHandles()) {
			if(!handle.equals(originalWindow)) {
				driver.switchTo().window(handle);
			}
		}
	}
	
	//log4j
	protected void Click(By locator) {
		log.info("Clicking on : " + locator);
		wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
	}
	protected void typee(By locator, String text) {
		log.info("Typing into : " + locator);
		WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		el.clear();
		el.sendKeys(text);
	}
	
	//scrollWorking
	protected void scrollToBottom() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
	}
	
	protected void scrollToElement(By locator) {
		WebElement el = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);",el);
	}
	
	protected void jsClick(By locator) {
		WebElement el = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();",el);
	}
	protected long getScrollPosition() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		 Object result = js.executeScript("return window.pageYOffset;");
//		 long position = Long.parseLong(result.toString());
		 return ((Number) result).longValue();
	}
}
