package testCases;

import org.testng.annotations.Test;

import PageObjects.LoginPage;

public class TC011_Login extends BaseClass {
	
	@Test
	public void authentication()

	{
		LoginPage lp=new LoginPage(driver);
		lp.selectFormAuthentication();
		lp.username("tomsmith");
		lp.password("SuperSecretPassword!");
		lp.clickSubmit();
		lp.sucess();
	}
	
}
