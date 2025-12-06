package testCases;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import PageObjects.FileDownload;


public class TC009_FileDownload extends BaseClass {
	
	private FileDownload downloadPage;
    private String downloadDir = System.getProperty("user.dir");

    @BeforeMethod
    public void setup()
    {
    	Map<String,Object> prefs=new HashMap<>();
		prefs.put("download.default_directory", downloadDir);
		prefs.put("download.prompt_for_download", false);
		
		//prefs.put("plugins.always_open_pdf_externally", true);
		
		ChromeOptions options =new ChromeOptions();
		options.setExperimentalOption("prefs", prefs);
		//FileDownload fd =new FileDownload(driver);
		downloadPage =new FileDownload(driver);
		//new File(downloadDir).mkdirs(); //Make sure download directory exists
    }

   
	@Test
	public void download()
	{
		downloadPage.selectDownload();
		downloadPage.clickFirstFile();
		
	
		
	}
}
