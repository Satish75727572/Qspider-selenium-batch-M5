package ccs_selector;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazon_in_Print_All_Data_for_loop 
{

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.amazon.in/");
		Thread.sleep(4000);
		
		driver.findElement(By.cssSelector("#twotabsearchtextbox")).sendKeys("Mobile");
		Thread.sleep(1000);
		
		driver.findElement(By.cssSelector("#nav-search-submit-button")).click();
		Thread.sleep(1000);
		
		List<WebElement> titleList = driver.findElements(By.cssSelector("h2.a-text-normal.a-size-medium"));

		List<WebElement> priceList = driver.findElements(By.cssSelector("[class='a-price']"));

		for (int i = 0; i < titleList.size(); i++) 
		{
		 		    
		    System.out.println(" Product Name  = " + titleList.get(i).getText()+" && "+" Product Price = " + priceList.get(i).getText());
		    
		    System.out.println("------------------------------------------------------------------------------------------------------");
		}
		
		Thread.sleep(3000);
		
		driver.quit();
	}
}
