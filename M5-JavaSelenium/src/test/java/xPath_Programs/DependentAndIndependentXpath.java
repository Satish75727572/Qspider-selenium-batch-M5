package xPath_Programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DependentAndIndependentXpath {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver =new FirefoxDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.makemytrip.com/");
		Thread.sleep(10000);

		driver.findElement(By.xpath("//span[@data-cy='closeModal']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//img[@alt='minimize']")).click();
		Thread.sleep(4000);
		
		driver.findElement(By.xpath("//span[text()='Departure']")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//div[text()='April 2026']/../..//p[text()='5']")).click();
		
	}

}
