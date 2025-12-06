package PageObjects;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasicAuth extends BasePage {
	
	
	
	public BasicAuth(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath ="//a[normalize-space()='Basic Auth']")
	WebElement clickBasicAuth;
	
	@FindBy(xpath="//p[contains(text(),'Congratulations! You must have the proper credenti')]")
	WebElement basicAuthText;
	
	
	public void clickBasicAuthorization()
	{
		clickBasicAuth.click();
	}

	public void handleAlertIfPresent() {
		
		String username ="admin";
		String password ="admin";
		
		String URL = "https://" + username + ":" + password + "@the-internet.herokuapp.com/basic_auth";
	       driver.get(URL);
}
	public void successTextMsg()
	{
		System.out.println("The Text is :" +basicAuthText.getText());
	}
	

	
}
