package ccs_selector;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazon_in_for_each_loop 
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
		
		for (WebElement webElement : titleList) 
		{
			System.out.println("Name ==> "+webElement.getText());
		}

		List<WebElement> priceList = driver.findElements(By.cssSelector("[class='a-price']"));
		
		for (WebElement webElement : priceList) 
		{
			System.out.println("Price ==> "+webElement.getText());
		}
		
		Thread.sleep(3000);
		
		driver.quit();

	}

}
