package testCases;

import org.testng.annotations.Test;

import PageObjects.BasicAuth;

public class TC002_BasicAuthorization extends BaseClass {

	@Test
	public void authorization() throws InterruptedException
	{
		BasicAuth ba =new BasicAuth(driver);
		ba.clickBasicAuthorization();
		ba.handleAlertIfPresent();
		ba.successTextMsg();
		Thread.sleep(1000);
		driver.close();
	}
}
