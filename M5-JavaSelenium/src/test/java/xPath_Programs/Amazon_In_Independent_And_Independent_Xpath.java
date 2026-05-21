package xPath_Programs;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazon_In_Independent_And_Independent_Xpath {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.amazon.in/");
		Thread.sleep(4000);
		
		driver.findElement(By.cssSelector("#twotabsearchtextbox")).sendKeys("iphone 17 pro Max",Keys.ENTER);
		Thread.sleep(2000);
		
//		driver.findElement(By.cssSelector("#nav-search-submit-button")).click();
//		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//span[contains(text(),'iPhone 17 Pro Max 256 GB') and contains(text(),'Cosmic Orange')]/../../../..//button['Add to cart']")).click();
		Thread.sleep(4000);
		
		driver.quit();
	}

}
