package actionsClass_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DrageAndDrop_Method2 
{

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
						
		driver.get("https://demoapps.qspiders.com/ui/dragDrop?sublist=0");
		Thread.sleep(5000);
		
		//TO Find the Drag Me Button
		WebElement drageMeButton = driver.findElement(By.xpath("//div[text()='Drag Me']"));
		
		//TOcreate A Object of Actions class
		Actions act = new Actions(driver);
		
		//To move/drag element by 250Pix left and 100 Top
		act.dragAndDropBy(drageMeButton, -250, -100).perform();
		
		// To pause the  execution for 3sec 
		act.pause(3000);
		
		//To move/drag element by 4000Pix Right and 200 bottom
		act.dragAndDropBy(drageMeButton, 450, 200).perform();
		
		act.pause(3000);
		
		//To quite a driver
		driver.quit();
	}
}