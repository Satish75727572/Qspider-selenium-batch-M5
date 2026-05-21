package actionsClass_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ScrollByAmmount_Method {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
						
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(2000);
	
	
		//Object of Actions Class
		Actions act = new Actions(driver);
		
		//To scroll the page till 2000Pix (Down words)
		act.scrollByAmount(0, 2000).perform();
		
		act.pause(3000);
		
		//To scroll the page till 1000Pix from exiting point (Down words)
		act.scrollByAmount(0, 1000).perform();
		
		act.pause(3000);
		
		//To scroll the page till 1000Pix from exiting point (Up words)
		act.scrollByAmount(0, -2000).perform();
	}

}
