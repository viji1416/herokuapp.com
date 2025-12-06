package PageObjects;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class BrokenImage extends BasePage {

	public BrokenImage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//a[normalize-space()='Broken Images']")
	WebElement clickBrokenImageButton;
	
	 @FindBy(tagName = "img")
	    private List<WebElement> images;
	
	
	
	
	public void brokenImageSelect()
	{
		clickBrokenImageButton.click();
	}
	
	//Method to check for broken images
	public void checkBrokenImage()
	{
		int brokencount =0;
		for(WebElement img : images)
		{
			String src =img.getAttribute("src");
			System.out.println("Checking image src:" +src);
			
			if(src!=null || !src.isEmpty())
			{
				try
				{
					URL url = new URL(src);
                    HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                    connection.setRequestMethod("HEAD"); // Use HEAD to get only headers
                    connection.connect();
                    int responseCode = connection.getResponseCode();

                    if (responseCode >= 400) {
                        System.out.println("Broken image found: " + src + " (Response Code: " + responseCode + ")");
                    } else {
                        System.out.println("Working image: " + src + " (Response Code: " + responseCode + ")");
                    }
                } catch (IOException e) {
                    System.out.println("Invalid image URL or connection error: " + src + " - " + e.getMessage());
                }
				} else {
                    System.out.println("Image with empty or null src attribute found.");
                }
            }
			
		} 	
	
	}
	

