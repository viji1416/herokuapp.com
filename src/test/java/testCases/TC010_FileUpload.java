package testCases;

import org.testng.annotations.Test;

import PageObjects.FileUpload;

public class TC010_FileUpload extends BaseClass {

	@Test
	public void selectFile ()
	{
		FileUpload fu=new FileUpload(driver);
		fu.selectFileUpload();
		fu.clickUpload();
		fu.fileSubmit();
}
}
