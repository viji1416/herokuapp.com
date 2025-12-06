package testCases;


import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.ContextMenu;

public class TC005_ContextMenu extends BaseClass {

	@Test
	public void rightClick()
	{
		ContextMenu cm=new ContextMenu(driver);
		cm.contextMenuSelect();
		cm.actionclick();
		String alertText=cm.HandleAlertandGetText();
		System.out.println("Alert text is :" +alertText);
		
		Assert.assertEquals(alertText, "You selected a context menu");
		
	}
	

}
