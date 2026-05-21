package xPath_Programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Relative_Xpath_surrounding {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.flipkart.com/");
		Thread.sleep(500);
		
		driver.findElement(By.name("q")).sendKeys("mobile");
		Thread.sleep(2000);
		
		driver.findElement(By.cssSelector("[type='submit']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//div[.='IQOO Z10X 5G (Ultramarine, 128 GB)']/../../..//div[@class='ybaCDx']")).click();
		Thread.sleep(5000);
		
		
		
		

	}

}
