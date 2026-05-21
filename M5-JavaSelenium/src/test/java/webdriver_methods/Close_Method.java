package webdriver_methods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Close_Method 
{

	public static void main(String[] args) 
	{
		//Launch Browser	
		WebDriver driver = new ChromeDriver();
			
		//Close Browser
		driver.close();
	}

}
