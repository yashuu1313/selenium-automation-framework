package base;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
//import utils.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	
	//webDriver is an interface
	public static WebDriver driver;
	//log for java2
	public Logger log = LogManager.getLogger(this.getClass()); 
	
	@BeforeMethod(alwaysRun = true)
	public void setup() {
		log.info("Starting Browser");
		WebDriverManager.chromedriver().setup();
		
		ChromeOptions options = new ChromeOptions();
		Map<String,Object> prefs = new HashMap<>();
		prefs.put("download.default_directory", new File("downloads").getAbsolutePath());
		prefs.put("download.prompt_for_download", false);
		prefs.put("download.directory_upgrade", true);
		prefs.put("safebrowsing.enabled", true);
		options.setExperimentalOption("prefs", prefs);		
		
		driver = new ChromeDriver(options);
		driver.manage().window().maximize();

	}
	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		if(driver!= null) {
			driver.quit();		
			log.info("Closing browser");
		}
	}
	public WebDriver getDriver() {
		return driver;
	}
}
