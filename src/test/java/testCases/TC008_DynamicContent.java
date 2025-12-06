package testCases;

import org.testng.annotations.Test;

import PageObjects.DynamicContent;

public class TC008_DynamicContent extends BaseClass {

	@Test
	public void doDynamic()
	{
		DynamicContent dc=new DynamicContent(driver);
		dc.selectDynamicContent();
		dc.clickhereButton();
	}
}
