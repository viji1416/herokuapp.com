package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class FileDownload extends BasePage{

	WebDriver driver;
	
	public FileDownload(WebDriver driver)
	{
		super(driver);
		
	}
	
	@FindBy(xpath="//a[normalize-space()='File Download']")
	WebElement clickFileDownload;
	
	@FindBy(xpath="//a[normalize-space()='Screenshot_2025-11-16_at_9.23.28_PM.png']")
	WebElement firstFile;
	
	public void selectDownload()
	{
		clickFileDownload.click();
	}
	
	public void clickFirstFile()
	{
		firstFile.click();
	}
	
	
}
