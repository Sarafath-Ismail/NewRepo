package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ManageNewsPage {
	
	//@FindBy(xpath="(//a[starts-with(text(),'More info')])[7]") WebElement manageNewsMoreInfo;
	//@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/list-news' and @class='small-box-footer']")WebElement manageNewsMoreInfo;
	@FindBy(xpath="//a[contains(@onclick,'click_button(1)')]")WebElement newButton;
	@FindBy(xpath="//textarea[contains(@placeholder,'Enter the news')]")WebElement enterNews;
	@FindBy(xpath="//button[contains(@type,'submit')]")WebElement saveButton;
	@FindBy(xpath="//i[contains(@class,'icon fas fa-check')]")WebElement alert;
	
	public WebDriver driver;

	public ManageNewsPage (WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}
	/*public void clickOnManageNewsMoreInfo() {
		
		manageNewsMoreInfo.click();				//added in the Home Page to chain the methods
	}*/
	
	public ManageNewsPage clickOnNew() {
		
		newButton.click();
		return this;
	}
	public ManageNewsPage enterMsg(String Message) {
		
		enterNews.sendKeys(Message);
		//enterNews.sendKeys(Constant.MESSAGE); //separate Excel file created to call from Constant Page class
		return this;
	}
	public ManageNewsPage clickOnSave() {
		
		saveButton.click();
		return this;
	}
	public boolean isAlertDisplayed() {
		
		return alert.isDisplayed();
	}
	

}
