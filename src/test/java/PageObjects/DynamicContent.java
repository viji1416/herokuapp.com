package PageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DynamicContent extends BasePage{

	WebDriver driver;
	WebDriverWait wait ;
	
	public DynamicContent(WebDriver driver)
	{
		super(driver);
		wait =new WebDriverWait(driver,Duration.ofSeconds(10));
	}
	
	@FindBy(xpath="//a[normalize-space()='Dynamic Content']")
	WebElement clickDynamicContent;
	
	@FindBy(xpath="//a[normalize-space()='click here']")
	WebElement clickHere;
	
	public void selectDynamicContent()
	{
		clickDynamicContent.click();
	}
	
	public void clickhereButton()
	{
		clickHere.click();
	}
	
	public void waitDynamic()
	{
		
	}
	
}
