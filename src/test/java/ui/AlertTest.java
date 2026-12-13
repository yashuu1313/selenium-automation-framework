package ui;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
//import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.AlertsPage;
//import utils.ConfigReader;
import utils.ConfigReader;


	public class AlertTest extends BaseTest {
		
	public void openAlertsPage() { // used class as a data type so that it 
//		AlertsPage page = new AlertsPage(driver);//		
		driver.get(ConfigReader.get("url2"));
		WebElement s = driver.findElement(By.xpath("//a[normalize-space()='JavaScript Alerts']"));
		s.click();
		
	}
	@Test
	public void simpleAlertCanBeAccepted() {
		 openAlertsPage();
		AlertsPage page =  new AlertsPage(driver);
		page.clickAlertButton();
		page.acceptAlert();
		Assert.assertEquals(page.getResult(),"You successfully clicked an alert");
	}
	
	@Test
	public void confirmCanBeDismissed() {
		 openAlertsPage();
		AlertsPage page = new AlertsPage(driver);
		page.clickConfirmButton();
		page.dismissAlert();
		Assert.assertEquals(page.getResult(), "You clicked: Cancel");
	}
	
	@Test
	public void promptAcceptsTypesText() {
		 openAlertsPage();
		AlertsPage page =new AlertsPage(driver);
		page.clickPromptButton();
		page.typeInAlert("Yash vyas");
		page.acceptAlert();
		Assert.assertEquals(page.getResult(),"You entered: Yash vyas");
	}
}
