package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {
	//locator
	private final By firstItemName = By.className("inventory_item_name");
	//constructor
		public CartPage(WebDriver driver) {
			super(driver);
}
		//action
		public String getFirstItemName() {
			return getText(firstItemName);
		}
}
