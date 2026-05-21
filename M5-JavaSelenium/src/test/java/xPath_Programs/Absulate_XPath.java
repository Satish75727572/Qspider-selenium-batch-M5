package xPath_Programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Absulate_XPath 
{

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.zomato.com/pune/delivery");
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("/html/body/div[1]/div/div[7]/div/section/section/section/section/section[4]/div/div/div/a/p")).click();
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("/html/body/div[1]/div/div[8]/div/div[3]/div/div/a[2]/div[1]/h4")).click();
		Thread.sleep(2000);
		
		driver.quit();
	}

}
