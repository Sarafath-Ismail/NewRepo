package utilities;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class PageUtility {
	
	
public void selectbyValue(WebElement elementName, String Value) {
		
		Select obj=new Select(elementName);
		obj.selectByValue(Value);
		
		
	}


}
