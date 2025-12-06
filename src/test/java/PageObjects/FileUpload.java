package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class FileUpload extends BasePage {

	WebDriver driver;
	
	public FileUpload(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//a[normalize-space()='File Upload']")
	WebElement clickFileUpload;
	
	@FindBy(xpath="//input[@id='file-upload']")
	WebElement upload;
	
	@FindBy(xpath="//input[@id='file-submit']")
	WebElement submit;
	
	public void selectFileUpload()
	{
		clickFileUpload.click();
	}
	public void clickUpload()
	{
		String filepath="C:\\Automation\\Documents\\Driver Methods.docx";
		upload.sendKeys(filepath);
		
	}
	public void fileSubmit()
	{
		submit.click();
	}
}
