package ccs_selector;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Class_3 {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.easemytrip.com/");
		Thread.sleep(4000);
		
		driver.findElement(By.cssSelector("#ddate")).click();
		Thread.sleep(10000);
		
		driver.findElement(By.cssSelector("[id='trd_3_18/03/2026']")).click();
		
		driver.quit();
		
	}

}
