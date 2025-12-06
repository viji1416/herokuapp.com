package PageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Frames extends BasePage{

	WebDriver driver;
	
	public Frames(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
	}
	@FindBy(xpath="//a[normalize-space()='Frames']")
	WebElement clickFrames;
	
	@FindBy(xpath="//a[normalize-space()='Nested Frames']")
	WebElement clickNested;
	
	@FindBy(tagName="frame")
	List<WebElement> listFrames;
	
	
	public void click()
	{
		clickFrames.click();
	}
	public void nestedframe()
	{
		clickNested.click();
	}
	public void frameOne()
	{
		driver.switchTo().frame("frame-top");
		int totalnoofframes=listFrames.size();
		System.out.println("Total number of iFrames: " + totalnoofframes);
		
		for(WebElement list:listFrames)
		{
			String framename=list.getAttribute("name");
			System.out.println("Framename is " +framename);
		}
	}
}
