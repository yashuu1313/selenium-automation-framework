package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AlertsPage extends BasePage {
	//locators
	private final By alertButton = By.xpath("//button[@onclick='jsAlert()']");
	private final By confirmButton = By.xpath("//button[text()='Click for JS Confirm']");
	private final By promptButton = By.xpath("//button[@onclick='jsPrompt()']");
	private final By result = By.id("result");	

	public AlertsPage(WebDriver driver) {
		super(driver);
	}
	   //Actions
	
	//working
	private Alert waitForAlert() {
		return wait.until(ExpectedConditions.alertIsPresent());
	}
	public void clickAlertButton() {
		click(alertButton);
	}
	//working
	 public void clickConfirmButton() {
		 click(confirmButton);
	 }
	 public void clickPromptButton() {
		 click(promptButton);
	 }
	 public void acceptAlert() {
		 waitForAlert().accept();
	 }
	 //working
	 public void dismissAlert() {
		 waitForAlert().dismiss();
	 }
	 public void typeInAlert(String text) {
		 waitForAlert().sendKeys(text);
	 }
	 public String getResult() {
	 return getText(result);
	 }
}
