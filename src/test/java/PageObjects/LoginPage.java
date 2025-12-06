package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

	WebDriver driver;
	
	public LoginPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//a[normalize-space()='Form Authentication']")
	WebElement clickForm;
	
	@FindBy(xpath="//input[@id='username']")
	WebElement enterUname;
	
	@FindBy(xpath="//input[@id='password']")
	WebElement enterPwd;
	
	@FindBy(xpath="//button[@type='submit']")
	WebElement submit;
	
	@FindBy(xpath="//div[@id='flash']")
	WebElement successMsg;
	
	
	public void selectFormAuthentication()
	{
		clickForm.click();
	}
	
	public void username(String text)
	{
		enterUname.sendKeys(text);
	}
	
	public void password(String pass)
	{
		enterPwd.sendKeys(pass);
	}
	
	public void clickSubmit()
	{
		submit.click();
	}
	public void sucess()
	{
		System.out.println("The Success msg is" +successMsg.getText());
	}
}