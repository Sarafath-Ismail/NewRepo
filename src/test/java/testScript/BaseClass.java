package testScript;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import retry.Retry;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import constant.Constant;
import utilities.ScreenShotUtility;
import utilities.WaitUtility;

public class BaseClass {
	
	public WebDriver driver; 
	public Properties properties;
	
	@BeforeMethod (alwaysRun=true)
	public void broswerInitialization() {
		
		try {
			
			properties = new Properties();
			FileInputStream fileinputstream=new FileInputStream(Constant.CONFIGFILE);
			properties.load(fileinputstream);
		}
		catch(Exception e){
			
			System.out.println(e);
			
		}
		driver=new ChromeDriver();
		//driver.navigate().to("https://groceryapp.uniqassosiates.com/admin/login");
		driver.get(properties.getProperty("url"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(WaitUtility.IMPLICITWAIT));
		driver.manage().window().maximize();
		
		}
	
	@AfterMethod (alwaysRun=true)
	
	public void browserQuit(ITestResult iTestResult) throws IOException {
		if (iTestResult.getStatus() == ITestResult.FAILURE) {
			ScreenShotUtility scrShot = new ScreenShotUtility(); // creating obj
			scrShot.getScreenShot(driver, iTestResult.getName());
		}

	}

}
