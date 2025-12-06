package testCases;

import org.testng.annotations.Test;

import PageObjects.BrokenImage;

public class TC003_BrokenImage extends BaseClass {

	@Test
	public void findBrokenImage ()
	{
		BrokenImage bi =new BrokenImage(driver);
		bi.brokenImageSelect();
		bi.checkBrokenImage();
		driver.navigate().back();
		
		
	}
}
