package testCases;

import org.testng.annotations.Test;

import PageObjects.CheckBoxes;

public class TC004_CheckBoxes extends BaseClass{

	@Test
	public void checkBoxclick()
	{
		CheckBoxes cb =new CheckBoxes(driver);
		cb.clickCheckbox();
		cb.titleMessage();
		cb.checkboxFirstSelect();
	}
}
