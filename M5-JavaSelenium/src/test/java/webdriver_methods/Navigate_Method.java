package webdriver_methods;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigate_Method 
{

	public static void main(String[] args) throws MalformedURLException 
	{
		//Launch the Web Browser maximized the browser
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		//Navigate to google.com application
		driver.get("https://www.google.com/");
		
		//Navigate().to(String URL) to amazon.in application
		driver.navigate().to("https://www.amazon.in/");
		
		//navigate().to(URL url)
		driver.navigate().to(new URL("https://www.flipkart.com/"));
		
		//navigate().back()
		driver.navigate().back();
		driver.navigate().back();
		
		//navigate().forward
		driver.navigate().forward();
		
		//navigate().refresh()
		driver.navigate().refresh();
		
		//Close the browser
		driver.close();
	}
}