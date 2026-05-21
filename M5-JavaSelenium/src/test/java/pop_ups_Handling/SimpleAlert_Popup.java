package pop_ups_Handling;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SimpleAlert_Popup {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); //To Declare Implicit Wait
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); //To Declare Explicit Wait
		
		driver.get("https://omayo.blogspot.com/"); //To Launch The Application
		
		driver.findElement(By.id("alert1")).click();
		Thread.sleep(1000);
		
		Alert simpleAlt = driver.switchTo().alert(); // To Switch the control to the Simple Alert pop-up
		
		String massageOnAltpopup = simpleAlt.getText(); //To get Text on the Alert pop-up 
		System.out.println("Massage on Pop-ip Is ===> "+massageOnAltpopup);
		
		simpleAlt.accept(); // To Click on OK button
//		simpleAlt.dismiss(); // To click on "Cancel" button, but In this case "OK" button is present
		Thread.sleep(1000);
		
		driver.quit(); //To close the Browser window
	}

}
