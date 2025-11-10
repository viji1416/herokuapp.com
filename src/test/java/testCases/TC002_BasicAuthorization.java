package testCases;

import org.testng.annotations.Test;

import PageObjects.BasicAuth;

public class TC002_BasicAuthorization extends BaseClass {

	@Test
	public void authorization()
	{
		BasicAuth ba =new BasicAuth(driver);
		ba.clickBasicAuthorization();
		
	}
}
