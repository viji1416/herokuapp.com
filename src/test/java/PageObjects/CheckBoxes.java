package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckBoxes extends BasePage {
	
	WebDriver driver;
	
	public CheckBoxes(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//a[normalize-space()='Checkboxes']")
	WebElement checkboxSelect;
	
	@FindBy(xpath ="//h3[normalize-space()='Checkboxes']")
	WebElement title;
	
	@FindBy(xpath ="(//input[@type='checkbox'])[1]")
	WebElement checkboxFirst;
	
	@FindBy(xpath ="(//input[@type='checkbox'])[2]")
	WebElement checkboxSecond;
	
	public void clickCheckbox()
	{
		checkboxSelect.click();
	}
	
	public void titleMessage()
	{
		System.out.println("The title is :" +title.getText());
	}

	public void checkboxFirstSelect()
	{
		boolean first =checkboxFirst.isSelected();
		boolean second =checkboxSecond.isSelected();	
		System.out.println("The Firstresult is:" +first);
		System.out.println("The secondresult is:" +second);
		if (first==false)
		{
			checkboxFirst.click();
		}
		
	}
	
}
