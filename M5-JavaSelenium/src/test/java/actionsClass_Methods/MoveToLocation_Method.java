package actionsClass_Methods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MoveToLocation_Method {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
						
		//Go to the Myntra shop application.
		driver.get("https://www.myntra.com/");
		Thread.sleep(2000);
		
		Actions act = new Actions(driver); //To create object of Actions class
		
		act.moveToLocation(600, 40).perform(); //To move to the GENZ nav Bar
		Thread.sleep(2000);
		
		act.moveToLocation(280, 40).perform(); //To move to the Women nav Bar
		Thread.sleep(2000);
		
		act.moveToLocation(430, 40).perform(); //To move to the Home nav Bar
		Thread.sleep(2000);
		
		driver.quit();

	}

}
