 package listeners;
 
 
import org.testng.ITestListener;
import org.testng.ITestResult;
import base.BaseTest;
import utils.ScreenshotUtils;


//extending basetest gives access to both driver and log 
public class TestListener extends BaseTest implements ITestListener{
	
	@Override
	public void onTestFailure(ITestResult result) {
		 //get the exact name of the test method that failed
		 String failedTestName = result.getName();
		 // record the failure in your log4j2 file
		 log.error("Test failed : " + failedTestName);
		 
		 // call screenshotutil to snap the photo
		 ScreenshotUtils.takeScreenshot(driver, failedTestName);
	
		 //confirm in the log file that the screenshot was saved
		 log.info("screenshot saved for : " + failedTestName);
	}
}