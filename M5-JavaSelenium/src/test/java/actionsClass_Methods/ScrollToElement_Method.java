package actionsClass_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ScrollToElement_Method {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
						
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(2000);
		
		//To file Copy Text Button
		WebElement copyTB = driver.findElement(By.xpath("//button[text()='Copy Text']"));
		
//		//Object of Actions Class
		Actions act = new Actions(driver);
//		
//		//To scroll the page till Copy Text Button is Visible
		act.scrollToElement(copyTB).perform();
	}

}
