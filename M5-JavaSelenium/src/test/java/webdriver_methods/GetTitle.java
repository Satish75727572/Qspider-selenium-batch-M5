package webdriver_methods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetTitle {

	public static void main(String[] args) 
	{
		// getTitle() :- It is used to capture the Title of web Page
		//Return type = String
		// It is used to validate purpose
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.youtube.com/");
		
		String title = driver.getTitle();
		System.out.println("Title is:- "+title);
	}
}