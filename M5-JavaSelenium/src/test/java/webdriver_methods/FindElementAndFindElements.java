package webdriver_methods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementAndFindElements {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("OnePlus",Keys.ENTER);
		Thread.sleep(2000);
		
		List<WebElement> addbuttons = driver.findElements(By.xpath("//button[text()='Add to cart']"));
		
		for (WebElement WE : addbuttons) 
		{
			if (WE.isDisplayed() && WE.isEnabled()) 
			{
				WE.click();
				Thread.sleep(2000);
			}
			
		}
		
		Thread.sleep(2000);
		
		driver.quit();
	}

}
