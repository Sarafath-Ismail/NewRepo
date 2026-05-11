package utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenShotUtility {
	
	public void getScreenShot(WebDriver driver, String failedTestCase) throws IOException {
		
		//Coverting the Webdriver into the screenshot, selenium webdriver cannot take screenshot directly, 
		//so Typecast to take screenshot
		TakesScreenshot scrShot = (TakesScreenshot) driver; // TakesScreenshot capture the current situation of the
															// browser
		
		//captures the screenshot with help of getScreenshotAs & store it to as a FILE
		File screenShot = scrShot.getScreenshotAs(OutputType.FILE); 
		
		//creating the date & time
		String timeStamp = new SimpleDateFormat("dd_MM_yyyy_hh_mm_ss").format(new Date()); //
		
		//
		File f1 = new File(System.getProperty("user.dir") + "//outputScreenShot"); //// OutputScreenShot"-the screenshot
																					//// is generated in this folder ie
																				//// the location only
		if (!f1.exists()) {
			f1.mkdirs(); //create a folder if it doesn't exist	
		}
		
		//decided final screenshot path
		String destination = System.getProperty("user.dir") + "//outputScreenShot//" + failedTestCase + timeStamp + ".png";
		File finalDestination = new File(destination);
		FileHandler.copy(screenShot, finalDestination); // moving the files from final location using FileHandler.copy & now its saved in the folder from temporary
	}
}
