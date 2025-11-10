package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class BasicAuth extends BasePage {
	
	public BasicAuth(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath ="//a[normalize-space()='Basic Auth']")
	WebElement clickBasicAuth;
	
	
	public void clickBasicAuthorization()
	{
		clickBasicAuth.click();
	}

}
