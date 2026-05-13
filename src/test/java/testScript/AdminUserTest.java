package testScript;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;


import pages.AdminUserPage;
import pages.LoginPage;
import retry.Retry;
import utilities.ExcelUtility;

public class AdminUserTest extends BaseClass {
	
	@Test (groups={"regression"},description="Test Case for User Registration in Admin Page")
	public void userAbletoRegister() throws IOException {
		
		String userNameValue = ExcelUtility.getStringData(1, 0, "loginpage");
		String passwordValue = ExcelUtility.getStringData(1, 1, "loginpage");
		

		LoginPage login = new LoginPage(driver);
		login.enterUserName(userNameValue);
		login.enterPassword(passwordValue);
		login.signIn();
		
		AdminUserPage adminuserpage=new AdminUserPage(driver);
		adminuserpage.clickonMoreInfo();
		adminuserpage.clickonNew();
		
		String admin=ExcelUtility.getStringData(0, 0, "admin");
		adminuserpage.enterUserNameandPassword();
	
		adminuserpage.userTypeDropDown("admin");
		adminuserpage.clickonSave();
		Assert.assertTrue(adminuserpage.isAlterMsgDisplayed());
			
	}

}
