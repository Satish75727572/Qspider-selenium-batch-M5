package ccs_selector;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class YouTube_com_Using_Advance_Sysntax 
{

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.youtube.com/");
		Thread.sleep(5000);
		
		driver.findElement(By.cssSelector("input[class*='yt-searchbox-input']")).sendKeys("Meditation Mantra");
		Thread.sleep(1000);
		
		driver.findElement(By.cssSelector("button[class*='SearchButtonDark']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.cssSelector("a[title^='Om 108 Times']")).click();
		Thread.sleep(15000);
		
		try
		{
			driver.findElement(By.cssSelector("button[class*='skip-ad-button']")).click();
		}catch (Exception e) 
		{
			// TODO: handle exception
		}
		
		Thread.sleep(5000);
		
		driver.quit();
		
		
		
	}

}
