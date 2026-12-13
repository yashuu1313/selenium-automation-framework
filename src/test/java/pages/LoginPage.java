package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

	//locators
	private final By usernameField = By.xpath("//input[@id='user-name']");
	private final By passwordField = By.xpath("//input[@id='password']");
	private final By loginButton =   By.xpath("//input[@id='login-button']");
	private final By errorMessage =  By.cssSelector("[data-test='error']");
	
	//constructor
	public LoginPage(WebDriver driver) {
		super(driver);
	}
	
	//Actions
	 public void login(String username, String password) {
		 typee(usernameField, username);
		 typee(passwordField,password);
		 Click(loginButton);
		 
	 }

	 public String getErrorMessage() {
		 return getText(errorMessage);
	 }
}
