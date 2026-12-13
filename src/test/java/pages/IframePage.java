package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class IframePage extends BasePage{
	private final By editorFrame = By.id("mce_0_ifr");
	private final By editorBody = By.id("tinymce");
	private final By heading = By.tagName("h3");
	
	public IframePage(WebDriver driver) {
		super(driver);
	}
	
	public void typeInEditor(String text) {
		switchToFrame(editorFrame); //go inside the frame
		type(editorBody,text);  //normal type() now works
		switchToMainPage();   // come back out
	}
	
	public String getEditorText() {
		switchToFrame(editorFrame);
		String text = getText(editorBody);
		switchToMainPage();
		return text;
	}
	
	public String getHeading() {
		return getText(heading); // this one lives on the main page
	}
}
