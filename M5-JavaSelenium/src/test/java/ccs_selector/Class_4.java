package ccs_selector;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Class_4 
{

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(3000);
		
		driver.findElement(By.cssSelector(".start")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.cssSelector("[id='Wikipedia1_wikipedia-search-input']")).sendKeys("English Language");
		Thread.sleep(1000);
		
		driver.findElement(By.cssSelector("input[class='wikipedia-search-button']")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.cssSelector("button[name='stop']")).click();
		Thread.sleep(1000);
		
		driver.quit();

	}

}
