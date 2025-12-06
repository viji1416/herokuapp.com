package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class DragandDrop extends BasePage {

	WebDriver driver;
	
	public DragandDrop(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
	}
	
	@FindBy(xpath ="//a[normalize-space()='Drag and Drop']")
	WebElement drapanddropClick;
	
	@FindBy(xpath="//div[@id='column-a']")
	WebElement dragdrop1;
	
	@FindBy(xpath="//div[@id='column-b']")
	WebElement dragdrop2;
	
	public void dragdropSelect()
	{
		drapanddropClick.click();
	}
	public void dodraganddrop()
	{
		Actions action =new Actions(driver);
		action.dragAndDrop(dragdrop1, dragdrop2).build().perform();
	}
	
}
