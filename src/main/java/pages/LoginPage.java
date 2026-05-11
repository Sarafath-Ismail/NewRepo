package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	//Using Axex Methods
	//@FindBy(xpath="//input[@name='username']//parent::div")WebElement UserName;
	//@FindBy(xpath="//input[@name='password']//following-sibling::div")WebElement Password;
	//@FindBy(xpath="(//button[@type='submit'])[1]")WebElement SignIn;
	
	@FindBy(xpath="//input[@name='username']")WebElement UserName;
    @FindBy(xpath="//input[@name='password']")WebElement Password;
    @FindBy(xpath="//button[@type='submit']")WebElement SignIn;
    @FindBy(xpath="//div[contains(@class,'alert-dismissible')]")WebElement alert;
    @FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/home']//parent::aside")WebElement Dashboard;
    @FindBy(xpath="(//a[contains(@class,'small-box-footer')])[2]")WebElement moreInfo;
    @FindBy(xpath="//a[@data-toggle='dropdown']")WebElement Admin;
    
	
	public WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
		
	}
	
	public LoginPage enterUserName(String userNameValue) {
		
		
		UserName.sendKeys(userNameValue);
		return this;
		
	}
	public LoginPage enterPassword(String passwordValue) {
		
		
		Password.sendKeys(passwordValue);
		return this;
		
	}
	public HomePage signIn() {
		
		SignIn.click();
		return new HomePage(driver);
		
	}
	public void dashBoard() {
		
		Dashboard.click();
		
	}
	public boolean isHomePageDisplayed() {
		
		return Dashboard.isDisplayed();

	}
	public void clickMoreInfo() {
		
		moreInfo.click();
	}
	public boolean isAlertDisplayed() {
		
		return alert.isDisplayed();
	}
}
