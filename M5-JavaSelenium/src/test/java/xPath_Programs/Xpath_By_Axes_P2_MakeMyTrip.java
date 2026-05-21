package xPath_Programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Xpath_By_Axes_P2_MakeMyTrip {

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
		
		driver.findElement(By.xpath("//div[text()='April 2026']/ancestor::div[@class='DayPicker-Month']/descendant::p[text()='10']")).click();
		Thread.sleep(2000);
		
		driver.quit();
	}

}
