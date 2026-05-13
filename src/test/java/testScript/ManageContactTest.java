package testScript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;
import retry.Retry;
import pages.LoginPage;
import pages.ManageContactPage;
import utilities.ExcelUtility;
import utilities.JavaScriptExecutorUtility;

public class ManageContactTest extends BaseClass {
	
	@Test (groups={"regression"})
	public void updateContactbyUser() throws IOException {
		

		String userNameValue = ExcelUtility.getStringData(1, 0, "loginpage");
		String passwordValue = ExcelUtility.getStringData(1, 1, "loginpage");
		LoginPage login = new LoginPage(driver);
		login.enterUserName(userNameValue);
		login.enterPassword(passwordValue);
		login.signIn();
		
		ManageContactPage manage=new ManageContactPage(driver);
		manage.clickOnMoreInfo();
		manage.ckickOnAction();
		manage.enterPhone();
		manage.clickOnEmail();
		manage.clickOnAddress();
		manage.clickOnDeliveryTime();
		manage.clickOnDeliveryCharge();

		manage.clickUpdate();
	   // JavaScriptExecutorUtility.clickElementByJS(driver, manage.Update());
		
		boolean alert=manage.isAlertDisplayed();
		Assert.assertTrue(alert);
		
	}
	
	
	

}
