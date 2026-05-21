package wedElement_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsEnabled_Method {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://omayo.blogspot.com/");
		Thread.sleep(2000);
		
		//To find Disabled Check box
		WebElement checkbox = driver.findElement(By.id("dte"));
		
		//To check whether the Check box is Enabled or Not
		System.out.println("Is checkbox is Enabled ? : "+checkbox.isEnabled());
		
		if (!checkbox.isEnabled()) 
		{
			//Click on "Check this" button and wait for 10 Seconds to Enabled the Check box 
			driver.findElement(By.xpath("//button[text()='Check this']")).click();
			Thread.sleep(10000);
		}
		
		//To check whether the Check box is Enabled or Not
		System.out.println("Is checkbox is Enabled ? : "+checkbox.isEnabled());
		
		//Click the check box after enabled the check box
		checkbox.click();
		
		//Wait for 1 second
		Thread.sleep(1000);
		
		//close the driver and browser
		driver.quit();
	}

}
