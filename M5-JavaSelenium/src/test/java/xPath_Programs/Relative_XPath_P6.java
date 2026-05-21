package xPath_Programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Relative_XPath_P6 {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.zepto.com/");
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//span[text()='Cafe']")).click();
		Thread.sleep(10000);
		
		driver.findElement(By.xpath("//div[.='Protinex Cold Coffee']")).click();
		Thread.sleep(5000);
		
		String proPrice = driver.findElement(By.xpath("//div[contains(@class,'u-flex WwbTC xs2VX')]")).getText();
		System.out.println("Produt Price ==> "+proPrice);
	}

}
