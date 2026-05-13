package testScript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;
import retry.Retry;
import pages.HomePage;
import pages.LoginPage;
import utilities.ExcelUtility;


public class HomeTest extends BaseClass{
	
	@Test (groups={"regression"})
	public void verifyIfUserAbletoLogout() throws IOException {
	
	String userNameValue = ExcelUtility.getStringData(1, 0, "loginpage");
	String passwordValue = ExcelUtility.getStringData(1, 1, "loginpage");

	LoginPage login = new LoginPage(driver);
	login.enterUserName(userNameValue);
	login.enterPassword(passwordValue);
	login.signIn();
	
	HomePage logout=new HomePage(driver);
	logout.clickAdmin();
	logout.clicklogout();
	
	boolean homepage=logout.isLogoutPageVisible();
	Assert.assertTrue(homepage);
	}
}
