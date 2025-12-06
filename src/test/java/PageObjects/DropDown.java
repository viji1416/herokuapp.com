package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class DropDown extends BasePage {

	WebDriver driver;
	
	public DropDown(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//a[normalize-space()='Dropdown']")
	WebElement dropDownClick;
	
	@FindBy(xpath="//select[@id='dropdown']")
	WebElement selectDropdown;
	
	public void dropDownSelect()
	{
		dropDownClick.click();
	}
	public void dropDownField()
	{
		selectDropdown.click();
	}
	public void selectdropValues()
	{
		Select select =new Select(selectDropdown);
		select.selectByIndex(1);
	}
}
