package testScript;

import java.io.IOException;
import java.time.Duration;
import retry.Retry;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import constant.Constant;
import pages.LoginPage;
import pages.ManageCategoryPage;
import utilities.ExcelUtility;
import utilities.JavaScriptExecutorUtility;

public class ManageCategoryTest extends BaseClass {
	
	@Test (groups={"regression"})
	public void userAbletoManageCategory() throws IOException, InterruptedException {
		
		String userNameValue = ExcelUtility.getStringData(1, 0, "loginpage");
		String passwordValue = ExcelUtility.getStringData(1, 1, "loginpage");

		LoginPage login = new LoginPage(driver);
		login.enterUserName(userNameValue);
		login.enterPassword(passwordValue);
		login.signIn();
		
		ManageCategoryPage manage=new ManageCategoryPage(driver);
		manage.clickonMoreInfo();
		manage.clickonNew();
		Thread.sleep(2000);
		
		manage.clickonCategory("Berry");
		manage.clickonUpload(Constant.IMAGE);
		manage.clickonGroup();
		manage.selection();
		
		manage.clickonSave();
		boolean alert=manage.isAlerMsgDisplayed();
		Assert.assertTrue(alert);
				
	}

}
