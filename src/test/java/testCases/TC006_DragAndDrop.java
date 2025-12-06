package testCases;


import org.testng.annotations.Test;

import PageObjects.DragandDrop;

public class TC006_DragAndDrop extends BaseClass {

	@Test

	public void DragDrop()

	{
		DragandDrop dd =new DragandDrop(driver);
		dd.dragdropSelect();
		dd.dodraganddrop();
		
}
}
