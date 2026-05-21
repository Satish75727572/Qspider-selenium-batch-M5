package actionsClass_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DrageAndDrop_Method1 {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
						
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(2000);
		
		WebElement dragesrc = driver.findElement(By.id("draggable")); //TO find dragebale element
		
		WebElement target = driver.findElement(By.id("droppable")); //TO find dropable element
		
		Actions act = new Actions(driver);
	
		act.dragAndDrop(dragesrc, target).perform(); //To perform Drag and Drop operation
		
		Thread.sleep(2000);
		
		driver.quit();

	}

}
