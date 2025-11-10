package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddRemoveElements extends BasePage {

	public AddRemoveElements(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//button[normalize-space()='Add Element']")
	WebElement addButton;
	
	@FindBy(xpath="//button[normalize-space()='Delete']")
	WebElement deleteButton;
	
	public void clickAddButton()
	{
		addButton.click();
	}
	
	public void clickDeleteButton()
	{
		deleteButton.click();
	}
	
}
