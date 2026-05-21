package webdriver_methods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetWindowHandle_Method {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		Thread.sleep(5000);
		
		String UniqueID = driver.getWindowHandle();
		System.out.println("Unique ID is = "+UniqueID);
		
		driver.quit();
	}
}