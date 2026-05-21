package actionsClass_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DrageAndDrope_Metho2_Parctice {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
						
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(5000);
		
		//TO Find the Drag Me Button
		WebElement Drage = driver.findElement(By.xpath("//span[@style='left: 15%;']"));
		
		//TOcreate A Object of Actions class
		Actions act = new Actions(driver);
		
		//To move/drag element by 100Pix left
		act.dragAndDropBy(Drage, 100, 0).perform();
		
		// To pause the  execution for 3sec 
		act.pause(3000);
		
		//To move/drag element by -50Pix Right
		act.dragAndDropBy(Drage, -50, 0).perform();
		
		act.pause(3000);
		
		driver.quit();
		
	}

}
