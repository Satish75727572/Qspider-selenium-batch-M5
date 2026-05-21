package ccs_selector;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Class_2 
{

	public static void main(String[] args) throws InterruptedException 
	{
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.amazon.in/");
		Thread.sleep(4000);
		
		driver.findElement(By.cssSelector("input[placeholder='Search Amazon.in']")).sendKeys("Mens Shoes");
		Thread.sleep(2000);
		
		driver.findElement(By.cssSelector("input[value='Go']")).click();
		
		driver.quit();	
				
	}
}