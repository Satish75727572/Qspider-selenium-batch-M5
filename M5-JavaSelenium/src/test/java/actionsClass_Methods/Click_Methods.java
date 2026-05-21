package actionsClass_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Click_Methods {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
						
		//Go to the Myntra shop application.
		driver.get("https://omayo.blogspot.com/");
		Thread.sleep(2000);
		
		WebElement FUButton = driver.findElement(By.id("uploadfile"));
		//FUButton.click(); // Not able to click give, give exceptions 
		
		Actions act = new Actions(driver);
		
		//act.click(FUButton).perform(); //To click on File Upload button
		
		act.moveToElement(FUButton).click().perform(); //To mover cursor to the File Upload button and click on it
		
	}

}
