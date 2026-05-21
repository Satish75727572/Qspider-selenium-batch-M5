package webdriver_methods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Quit_Method {

	public static void main(String[] args) 
	{
		
		WebDriver driver = new ChromeDriver();
		
		//quit
		driver.quit();

	}

}
