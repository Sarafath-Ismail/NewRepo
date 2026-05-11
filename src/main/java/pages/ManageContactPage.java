package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ManageContactPage {
	
	@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/list-contact' and @class='small-box-footer']")WebElement moreInfo;
	@FindBy(xpath="//a[@class='btn btn-sm btn btn-primary btncss']")WebElement action;
	@FindBy(xpath="//input[@id='phone']")WebElement Phone;
	@FindBy(xpath="//input[@id='email']") WebElement Email;
	@FindBy(xpath="//textarea[contains(@name,'address')]") WebElement Address;
	@FindBy(xpath="//textarea[contains(@name,'del_time')]") WebElement deliveryTime;
	@FindBy(xpath="//input[contains(@id,'del_limit')]") WebElement deliveryCharge;
	@FindBy(xpath="//button[@name='Update']")WebElement Update;
	//@FindBy(xpath="//div[@id='adddiv']")WebElement alert;
	@FindBy(xpath="//div[contains(@class,'alert-success')]")WebElement alert;
	
	private WebDriver driver;
	
	
	public ManageContactPage(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
		
	}
	public void clickOnMoreInfo() {
		
		moreInfo.click();
		
	}
	public void ckickOnAction() {
		
		action.click();
	}
	public void enterPhone() {
		
		Phone.clear();
		Phone.sendKeys("987654321");
	}
	public void clickOnEmail() {
		
		Email.clear();
		Email.sendKeys("raja@gmail.com");
	
	}
	public void clickOnAddress() {
		
		Address.clear();
		Address.sendKeys("Home, 34-Delhi");
	}
	public void clickOnDeliveryTime() {
		
		deliveryTime.clear();
		deliveryTime.sendKeys("12:00");
		
	}
	public void clickOnDeliveryCharge() {
		
		deliveryCharge.clear();
		deliveryCharge.sendKeys("100");
	}
	public void clickUpdate() {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.elementToBeClickable(Update));
	    Update.click();
		
	}
	public boolean isAlertDisplayed() {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(alert));
		return alert.isDisplayed();
	}


	

}
