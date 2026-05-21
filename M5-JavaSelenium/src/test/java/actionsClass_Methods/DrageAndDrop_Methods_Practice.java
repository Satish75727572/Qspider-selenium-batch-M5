package actionsClass_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DrageAndDrop_Methods_Practice {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
						
		//Go to the Myntra shop application.
		driver.get("https://demoapps.qspiders.com/ui/dragDrop/dragToCorrect?sublist=2");
		Thread.sleep(5000);
		
		WebElement MCharger = driver.findElement(By.xpath("//div[text()='Mobile Charger']"));
		
		WebElement MCover = driver.findElement(By.xpath("//div[text()='Mobile Cover']"));
		
		WebElement LapCharger = driver.findElement(By.xpath("//div[text()='Laptop Charger']"));
		
		WebElement LapCover = driver.findElement(By.xpath("//div[text()='Laptop Cover']"));
		
		WebElement MobileADropdZone = driver.findElement(By.xpath("//div[text()='Mobile Accessories']"));
		
		WebElement LaptopADropZone = driver.findElement(By.xpath("//div[text()='Laptop Accessories']"));
		
		Actions act = new Actions(driver);
		
		act.dragAndDrop(MCharger, MobileADropdZone).perform();
		act.pause(1000);
		
		act.dragAndDrop(MCover, MobileADropdZone).perform();
		act.pause(1000);
		
		act.dragAndDrop(LapCover, LaptopADropZone).perform();
		act.pause(1000);
		
		act.dragAndDrop(LapCharger, LaptopADropZone).perform();
		
		Thread.sleep(1000);
		
		driver.quit();
	}

}
