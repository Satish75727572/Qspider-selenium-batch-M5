package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PartialLinkText_Locator {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.amazon.in/");
		Thread.sleep(5000);
		
		driver.findElement(By.linkText("Mobiles")).click();
		
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Iphone 17 Pro");
		Thread.sleep(1000);
		
		driver.findElement(By.id("nav-search-submit-button")).click();
		//driver.findElement(By.partialLinkText("iphone 17")).click();
		driver.quit();

	}

}
