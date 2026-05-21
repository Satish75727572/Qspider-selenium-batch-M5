package xPath_Programs;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_By_Axes_flipcart {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.flipkart.com/");
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//span[@role='button']")).click();
		
		driver.findElement(By.xpath("//input[@name='q']")).sendKeys("mobile under 5000",Keys.ENTER);
		Thread.sleep(4000);
		
		driver.findElement(By.xpath("//div[text()='Peace Mini 5 (Gold, 32 GB)']/ancestor::div[@data-id='MOBHJK2VRTKDS5GM']//*[name()='svg']")).click();
		Thread.sleep(2000);
		
		driver.quit();
	}

}
