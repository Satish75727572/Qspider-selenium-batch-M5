package actionsClass_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ClickAndHold_And_Release_Methods {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
						
		//Go to the Myntra shop application.
		driver.get("https://demoapps.qspiders.com/ui/clickHold?sublist=0");
		Thread.sleep(5000);
		
		WebElement button = driver.findElement(By.id("circle"));

		Actions act = new Actions(driver);

		//To Click and Hold button and release it after 5000sec using 
		//act.clickAndHold(button).pause(5000).release().perform();
		
		//To Click and Hold button and release it after 5000sec using 
		act.moveToElement(button).pause(5000).release(button).perform();
		
		//driver.quit();
	}

}
