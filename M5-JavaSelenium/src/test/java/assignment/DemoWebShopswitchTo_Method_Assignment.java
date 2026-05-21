package assignment;

import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoWebShopswitchTo_Method_Assignment {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		driver.findElement(By.xpath("//a[text()='Facebook']")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//a[text()='Twitter']")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//a[text()='YouTube']")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//a[text()='Google+']")).click();
		Thread.sleep(1000);

		//T0 of Cuttent windown which is open
		String mainWindow = driver.getWindowHandle();
		
		//T0 get all Window ID 
		Set<String> allwindows = driver.getWindowHandles();
		for (String id : allwindows) 
		{
			driver.switchTo().window(id); //To switch to all tabs
			@Nullable
			String acttitle = driver.getTitle(); // To get title of Window
			
			//To 
			if (acttitle.contains("Google")) 
			{
				driver.close();
				break;
			}
		}
	}
}