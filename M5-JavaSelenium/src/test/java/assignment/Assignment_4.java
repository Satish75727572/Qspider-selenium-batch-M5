package assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_4 {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
		Thread.sleep(5000);

		List<WebElement> link = driver.findElements(By.tagName("a"));
		System.out.println();
		System.out.println("Number of Links isn the web page : "+link.size());
		
		for (WebElement webElement : link) 
		{
			String text = webElement.getText();
			if (text.trim().isEmpty()) 
				continue;

			System.out.println(text);
		}
		
		for (WebElement webElement : link) 
		{
			if(webElement.getText().contains("Log in"))
			{
				webElement.click();
				break;
			}
			
		}		
	}
}