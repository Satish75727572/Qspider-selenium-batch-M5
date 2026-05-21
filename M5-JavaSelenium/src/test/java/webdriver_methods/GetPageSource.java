package webdriver_methods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetPageSource 
{

	public static void main(String[] args) 
	{
		//It is used to capture the page source of current webpagr
		//Return Type: String
		//It is also used for validation parpous but latest recomanded
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.youtube.com/");
		
		String page = driver.getPageSource();
		System.out.println("Page Source Code is : "+page);
		

	}

}
