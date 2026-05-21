package actionsClass_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.WheelInput.ScrollOrigin;

public class ScrollFromOrigin_Method {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
						
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(2000);
	
		//TO find The Start Origin of The Scrolling point
		WebElement pointButton = driver.findElement(By.xpath("//button[text()='Point Me']"));
		
		//TO specify the ScrollOrigin and get the reference of ScrollOrigin Class
		ScrollOrigin SOrigin = ScrollOrigin.fromElement(pointButton);
		
		//Object of Actions Class
		Actions act = new Actions(driver);
		
		//To scroll 2000Pix down word from the Scroll Origin
		act.scrollFromOrigin(SOrigin, 0, 2000).perform();
		
		act.pause(5000);
	}

}
