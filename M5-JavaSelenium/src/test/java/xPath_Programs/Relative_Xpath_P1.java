package xPath_Programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Relative_Xpath_P1 
{

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://frameskraft.com/");
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//input[@type='search']")).sendKeys("Tedwoods Full Rim Round Acetate");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//button[@class='btn searchBtn']")).click();
		Thread.sleep(2000);
		
		driver.quit();

	}

}
