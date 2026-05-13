package testScript;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.io.IOException;
import retry.Retry;
import org.openqa.selenium.Alert;
import org.testng.Assert;
import org.testng.annotations.Test;

import pages.HomePage;
import pages.LoginPage;
import utilities.ExcelUtility;
public class LoginTest extends BaseClass {
	
	HomePage homepage; 
	@Test (priority=1,groups={"regression"},retryAnalyzer=retry.Retry.class)
	public void verifyUserAbletoLoginwithValidCredintials() throws IOException {

		String userNameValue = ExcelUtility.getStringData(1, 0, "loginpage");
		String passwordValue = ExcelUtility.getStringData(1, 1, "loginpage");

		LoginPage login = new LoginPage(driver);
		login.enterUserName(userNameValue).enterPassword(passwordValue);
		//login.enterPassword(passwordValue);
		homepage=login.signIn();
		login.dashBoard();
		login.clickMoreInfo();
		
	}
@Test (priority=2, groups={"regression"})
	public void verifyUserAbletoLoginInvalidCredentialsSet1() throws IOException {

		String userNameValue = ExcelUtility.getStringData(2, 0, "loginpage");
		String passwordValue = ExcelUtility.getStringData(2, 1, "loginpage");

		LoginPage login = new LoginPage(driver);
		login.enterUserName(userNameValue);
		login.enterPassword(passwordValue);
		login.signIn();
		boolean alert=login.isAlertDisplayed();
		Assert.assertTrue(alert);
	}
	@Test(priority=3, groups={"regression"}) 
	public void vverifyUserAbletoLoginInvalidCredentialsSet2() throws IOException {

		String userNameValue = ExcelUtility.getStringData(3, 0, "loginpage");
		String passwordValue = ExcelUtility.getStringData(3, 1, "loginpage");

		LoginPage login = new LoginPage(driver);
		login.enterUserName(userNameValue);
		login.enterPassword(passwordValue);
		login.signIn();
		boolean alert=login.isAlertDisplayed();
		Assert.assertTrue(alert);
	}
	@Test (priority=4, groups={"regression"})
	public void verifyUserAbletoLoginInvalidCredentialsSet3() throws IOException {

		String userNameValue = ExcelUtility.getStringData(4, 0, "loginpage");
		String passwordValue = ExcelUtility.getStringData(4, 1, "loginpage");

		LoginPage login = new LoginPage(driver);
		login.enterUserName(userNameValue);
		login.enterPassword(passwordValue);
		login.signIn();
		boolean alert=login.isAlertDisplayed();
		Assert.assertTrue(alert);
	}
	@Test (priority=5, groups={"regression"})
	public void verifyUserAbletoLoginInvalidCredentialsSet4() throws IOException {

		String userNameValue = ExcelUtility.getStringData(5, 0, "loginpage");
		String passwordValue = ExcelUtility.getStringData(5, 1, "loginpage");

		LoginPage login = new LoginPage(driver);
		login.enterUserName(userNameValue);
		login.enterPassword(passwordValue);
		login.signIn();
		boolean alert=login.isAlertDisplayed();
		AssertJUnit.assertTrue(alert);
	}
	
	
}
