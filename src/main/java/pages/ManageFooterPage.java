package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.github.javafaker.Address;

public class ManageFooterPage {
	
	@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/list-footertext' and @class='small-box-footer']")WebElement manageFooterMoreInfo;
	@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/Footertext/edit?edit=1' and @class='btn btn-sm btn btn-primary btncss']")WebElement actionButton;
	@FindBy(xpath="//textarea[@id='content']")WebElement address;
	@FindBy(xpath="//input[@id='email']")WebElement emailId;
	@FindBy(xpath="//input[@id='phone']")WebElement phoneNumber;
	@FindBy(xpath="//button[@name='Update']")WebElement updateButton;
	@FindBy(xpath="//div[@class='alert alert-success alert-dismissible']")WebElement manageFooterAlert;
	
	public WebDriver driver;
	
	
	public ManageFooterPage(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	public void ClickOnManageFooterMoreInfo() {
		
		manageFooterMoreInfo.click();
	}
	public void ClickOnManageFooterActionButton() {
		
		actionButton.click();
	
	
	}
	public void enterManageFooterAddress(String Address) {
		
		address.click();
		address.clear();
		address.sendKeys(Address);
		
		
	}
	public void enterManageFooterEmail(String email) {
		
		emailId.click();
		emailId.clear();
		emailId.sendKeys(email);
	}
	
	public void enterManageFooterPhone(String phone) {
		
		phoneNumber.click();
		phoneNumber.clear();
		phoneNumber.sendKeys(phone);
	}
	public void clickOnManageFooterUpdateButton() {
		
		updateButton.click();
		
	}
	public boolean isAlterDisplayed() {
		
		return manageFooterAlert.isDisplayed();
	}

}
