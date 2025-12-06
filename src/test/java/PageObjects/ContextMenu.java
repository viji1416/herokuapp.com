package PageObjects;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ContextMenu extends BasePage {

	 WebDriver driver;
	 WebDriverWait wait;
	
	public ContextMenu(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		this.wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	}
	@FindBy(xpath="//a[normalize-space()='Context Menu']")
	WebElement contextMenuClick;
	
	@FindBy(xpath="//div[@id='hot-spot']")
	WebElement hotSpot;
	
	public void contextMenuSelect()
	{
		contextMenuClick.click();
	}
	public void actionclick()
	{
		
		Actions actions =new Actions(driver);
		actions.contextClick(hotSpot).perform();
	}
	public String HandleAlertandGetText()
	{
		Alert alert =wait.until(ExpectedConditions.alertIsPresent());
		String alerttext=alert.getText();
		alert.accept();
		return alerttext;
	}
}

