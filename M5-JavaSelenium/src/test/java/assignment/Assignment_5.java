package assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_5 {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.zomato.com/pune/delivery");
		Thread.sleep(5000);

		List<WebElement> link = driver.findElements(By.tagName("a"));
		System.out.println();
		System.out.println("Number of Links is in the web page is : "+link.size());
		
		for (WebElement webElement : link) 
		{
			if(webElement.getText().contains("Pizza"))
			{
				webElement.click();
				break;
			}
			
		}
		Thread.sleep(2000);
		
		List<WebElement> pizzapage = driver.findElements(By.tagName("a"));
		System.out.println("Number of Links present on Pizza Page : "+pizzapage.size());
		for (WebElement webElement : pizzapage) 
		{
			String text = webElement.getText();
			if (text.trim().isEmpty()) 
				continue;
			System.out.println(text);
		}
		
		for (WebElement webElement : pizzapage) 
		{
			if(webElement.getText().contains("Domino's Pizza"))
			{
				webElement.click();
				break;
			}
			
		}
		Thread.sleep(4000);
		
		driver.quit();
		
	}

}
