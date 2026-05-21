package xPath_Programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Relative_Xpath_P2 {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://paytm.com/");
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//span[text()='Mobile Recharge']")).click();
		Thread.sleep(5000);
		
		driver.quit();

	}

}
