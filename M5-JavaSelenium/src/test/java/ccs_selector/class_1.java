package ccs_selector;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class class_1 {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.google.com/?zx=1771570132814&no_sw_cr=1");
		
		driver.findElement(By.cssSelector("textarea[aria-controls='Alh6id']")).sendKeys("Adidas Sport Shoes");
	}

}
