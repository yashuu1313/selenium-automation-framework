package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage extends BasePage{
	//locator
	private final By pageTitle = By.xpath("//span[@class='title']");	
	private final By cartBadge = By.xpath(" //span[@class='shopping_cart_badge']");
	private final By cartLink = By.xpath("//a[@aria-label='Cart, 1 items'] ");
	private final By sortDropdown = By.cssSelector("[data-test='product-sort-container']");
	private final By productPrices = By.className("inventory_item_price");
	//constructor
	public InventoryPage(WebDriver driver) {
		super(driver);
	}
	
	//Action
	public String getPageTitle() {
		return getText(pageTitle);
	}
	public void addProductToCart(String productName) {
	    By addButton = By.xpath("//div[contains(@class,'inventory_item_name') and text()='" + productName
	            + "']/ancestor::div[@class='inventory_item']//button");
	    click(addButton);
	}
	
	public void sortBy(String option) {
		selectByText(sortDropdown, option);
	}
	public List<Double> getAllPrices(){
		List<Double> prices = new ArrayList<>();
		for(String text : getAllTexts(productPrices)) {
			prices.add(Double.parseDouble(text.replace("$", "")));
			
		}
		return prices;
	}
	
	public String getCartCount() {
		return getText(cartBadge);  
	}
	public void openCart() {
		click(cartLink);
	}
}
