package testCases;

import org.testng.annotations.Test;

import PageObjects.Frames;

public class TC012_Frames extends BaseClass {

	@Test
	public void frame()
	{
		Frames f=new Frames(driver);
		f.click();
		f.nestedframe();
		f.frameOne();
		driver.navigate().back();
	}
}
