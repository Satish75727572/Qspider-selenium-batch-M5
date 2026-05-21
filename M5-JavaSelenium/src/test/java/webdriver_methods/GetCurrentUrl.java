package webdriver_methods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class GetCurrentUrl {

	public static void main(String[] args) 
	{
		// getCurrentUrl() ;- It is used to capture the url of current web page
		// return type :-  String
		//It is used for validation purpose
		
		WebDriver driver = new EdgeDriver();
		driver.get("https://www.flipkart.com/");
		
		String url = driver.getCurrentUrl();
		System.out.println("Current URL is : "+url);
	}

}
