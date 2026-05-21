package xPath_Programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_By_Axes_DemoWebShop {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(4000);
		
		driver.findElement(By.xpath("//a[contains(text(),'Electronics')]")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.linkText("Cell phones")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//a[text()='Smartphone']/ancestor::div[@class='details']//descendant::input[@value='Add to cart']")).click();
		Thread.sleep(2000);
		
		//driver.findElement(By.xpath("//a[@class='ico-cart']")).click();
		//Thread.sleep(2000);
		
		driver.quit();
		

	}

}
