package pages;

import org.openqa.selenium.WebDriver;

public class ScrollPage extends BasePage {
public ScrollPage(WebDriver driver) {
	super(driver);
}
public void scrollDown() {
	scrollToBottom();
}
public long getPosition() {
	return getScrollPosition();
}
}
