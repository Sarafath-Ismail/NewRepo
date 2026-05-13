package testScript;

import java.io.IOException;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;
import retry.Retry;
import pages.LoginPage;
import pages.ManageFooterPage;
import utilities.ExcelUtility;

public class ManageFooterTest extends BaseClass {
	
	@Test (groups={"regression"})
	public void userAbleToManageFooter() throws IOException {
		
		String userNameValue = ExcelUtility.getStringData(1, 0, "loginpage");
		String passwordValue = ExcelUtility.getStringData(1, 1, "loginpage");

		LoginPage login = new LoginPage(driver);
		login.enterUserName(userNameValue);
		login.enterPassword(passwordValue);
		login.signIn();
		
		ManageFooterPage manageFooter= new ManageFooterPage(driver);
		manageFooter.ClickOnManageFooterMoreInfo();
		manageFooter.ClickOnManageFooterActionButton();
		
			Faker faker = new Faker();

	        String address = faker.address().fullAddress();
	        String email = faker.internet().emailAddress();
	        String phone=faker.phoneNumber().cellPhone();

	     manageFooter.enterManageFooterAddress(address);
	     manageFooter.enterManageFooterEmail(email);
	     manageFooter.enterManageFooterPhone(phone);
	     manageFooter.clickOnManageFooterUpdateButton();
	     boolean alert=manageFooter.isAlterDisplayed();
	     Assert.assertTrue(alert);
		
		
		
	}
	

}
