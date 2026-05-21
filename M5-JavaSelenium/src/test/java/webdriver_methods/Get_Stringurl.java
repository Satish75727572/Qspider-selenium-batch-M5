package webdriver_methods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Get_Stringurl {

	public static void main(String[] args) 
	{
		//1.get(String URL) :-  It is used to a particular web application
		// It's return type is voidIf 
		//we do not pass fully qualified path path 
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		
	}

}
