package testScript;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.Test;
import retry.Retry;
import pages.HomePage;
import pages.LoginPage;
import pages.ManageNewsPage;
import utilities.ExcelUtility;

public class ManageNewsTest extends BaseClass {
	
	HomePage homepage;
	ManageNewsPage newspage;
	@Test (groups={"regression"})
	public void userAbletoEnterNews() throws IOException {

			String userNameValue = ExcelUtility.getStringData(1, 0, "loginpage");
			String passwordValue = ExcelUtility.getStringData(1, 1, "loginpage");
			

			LoginPage login = new LoginPage(driver);
			login.enterUserName(userNameValue).enterPassword(passwordValue);
			//login.enterPassword(passwordValue);
			homepage=login.signIn();
			
			//ManageNewsPage managenewspage=new ManageNewsPage(driver);
			
			String news=ExcelUtility.getStringData(0, 0, "message");
			
			newspage=homepage.clickOnManageNewsMoreInfo();
			newspage.clickOnNew().enterMsg(news).clickOnSave();
			
			//managenewspage.enterMsg(news);
			//managenewspage.clickOnSave();
			boolean alertMsg=newspage.isAlertDisplayed();
			Assert.assertTrue(alertMsg);		
			
	}
}
