package testCases;

import org.testng.annotations.Test;

import PageObjects.DropDown;

public class TC_007_DropDown extends BaseClass {

	@Test
	public void dropDownDo()
	{
		DropDown drop=new DropDown(driver);
		drop.dropDownSelect();
		drop.dropDownField();
		drop.selectdropValues();
	}
}
