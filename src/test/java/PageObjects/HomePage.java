package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

	WebDriver driver;
	
	public HomePage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy (xpath="//a[normalize-space()='Add/Remove Elements']")
	WebElement addElement;
	
	
	
	public void clickAddRemoveElemnet()
	{
		addElement.click();
	}
}

