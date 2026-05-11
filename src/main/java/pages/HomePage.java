package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	@FindBy(xpath = "//a[@data-toggle='dropdown']")WebElement admin;
	@FindBy(xpath ="//a[contains(@href,'logout')]")WebElement logout;
	@FindBy(xpath="//button[@type='submit']")WebElement isVisible;
	@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/list-news' and @class='small-box-footer']")WebElement manageNewsMoreInfo;


	public WebDriver driver;

	public HomePage(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public ManageNewsPage clickOnManageNewsMoreInfo() {
		
		manageNewsMoreInfo.click();
		return new ManageNewsPage(driver);
	}
	
	
	
	
	
	public void clickAdmin() {

		admin.click();
	}

	public void clicklogout() {

		logout.click();
	}
	
	public boolean isLogoutPageVisible() {
		
		return isVisible.isDisplayed();
		
	}

}
