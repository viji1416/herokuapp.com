package testCases;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import PageObjects.AddRemoveElements;
import PageObjects.HomePage;

public class TC001_AddRemoveElements extends BaseClass {


	@Test
	public void linkPage()
	{
		
		
		HomePage hp=new HomePage(driver);
		hp.clickAddRemoveElemnet();
		
		AddRemoveElements ad=new AddRemoveElements(driver);
		ad.clickAddButton();
		ad.clickDeleteButton();
		driver.navigate().back();
	}
}
