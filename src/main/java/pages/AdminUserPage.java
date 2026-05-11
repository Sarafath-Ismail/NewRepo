package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.FakerUtility;
import utilities.PageUtility;

public class AdminUserPage {
	
	@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/list-admin' and @class='small-box-footer']")WebElement moreInfo;
	@FindBy(xpath="//a[contains(@onclick,'click_button(1)')]")WebElement newButton;
	@FindBy(xpath="//input[contains(@name,'username')]")WebElement UserName;
	@FindBy(xpath="//input[contains(@id,'password')]")WebElement Password;
	@FindBy(xpath="//select[contains(@id,'user_type')]")WebElement userType;
	@FindBy(xpath="//button[contains(@name,'Create')]")WebElement save;
	@FindBy(xpath="//div[contains(@class,'alert-dismissible')]")WebElement Alert;
	
	
	public WebDriver driver; // global declaration

	public AdminUserPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this); 
	}
	public void clickonMoreInfo() {
		
		moreInfo.click();
	}
	public void clickonNew() {
		
		newButton.click();
	}
	/*public void enterUserName(String admin) {
		
		UserName.sendKeys(admin);
		
	}
	public void enterPassword(String admin) {
		
		Password.sendKeys(admin);
	}*/
	public AdminUserPage enterUserNameandPassword() {
		
		FakerUtility fakerutility=new FakerUtility();
		String username=fakerutility.GenerateUserName();
		String password=fakerutility.GeneratePassword();
		UserName.sendKeys(username);
		Password.sendKeys(password);
		return this;
	}
	
	public void userTypeDropDown(String Value) {

		PageUtility obj = new PageUtility();
		obj.selectbyValue(userType, Value);
	}
	
	public void clickonSave() {
		
		save.click();
	}
	public boolean isAlterMsgDisplayed() {
		
		return Alert.isDisplayed();
	}
}


