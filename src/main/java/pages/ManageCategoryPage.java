package pages;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import constant.Constant;

public class ManageCategoryPage {
	
	@FindBy(xpath="//a[@href='https://groceryapp.uniqassosiates.com/admin/list-category' and @class='small-box-footer']")WebElement moreInfo;
	@FindBy(xpath="//a[@onclick='click_button(1)']")WebElement newButton;
	@FindBy(xpath="//input[@id='category']")WebElement enterCategory;
	@FindBy(xpath="//li[@id='134-selectable']") WebElement selectGroup;
	@FindBy(xpath="//input[@id='main_img']")WebElement upload;
	@FindBy(xpath="//input[@name='top_menu' and @value='yes']")WebElement radioBtnYes;
	@FindBy(xpath="//button[contains(@name,'create')]")WebElement save;
	@FindBy(xpath="//div[contains(@class,'alert-success')]")WebElement alert;
	
	public WebDriver driver;
	
	
	public ManageCategoryPage(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	public void clickonMoreInfo() {
		
		moreInfo.click();
	}
	public void clickonNew() {
		
		newButton.click();
	}
	public void clickonCategory(String category) {
		
	    enterCategory.sendKeys(category);

	}
	public void clickonUpload(String image) {
		
		upload.sendKeys(image);
	}
	public void clickonGroup() {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	    
	    // Wait for element visible first
	    wait.until(ExpectedConditions.visibilityOf(selectGroup));

	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].click();", selectGroup);
	    
	}
	public void selection() {
		
		if(radioBtnYes.isSelected())
		{
			System.out.println("Yes button Selected");
		}
		else {
			radioBtnYes.click();
		}
	}
	public void clickonSave() {
	   /* WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].scrollIntoView(true);", save);

	    wait.until(ExpectedConditions.elementToBeClickable(save));
	    save.click();
		*/
		
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	    JavascriptExecutor js = (JavascriptExecutor) driver;

	    // Scroll properly to center
	    js.executeScript("arguments[0].scrollIntoView({block: 'center'});", save);

	    // Wait until clickable
	    wait.until(ExpectedConditions.elementToBeClickable(save));

	    try {
	        save.click();
	    } catch (Exception e) {
	        // fallback if intercepted
	        js.executeScript("arguments[0].click();", save);
	    }
	}
	public boolean isAlerMsgDisplayed() {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.visibilityOf(alert));
		
		return alert.isDisplayed();
	
		
	}
		
}
	
	
