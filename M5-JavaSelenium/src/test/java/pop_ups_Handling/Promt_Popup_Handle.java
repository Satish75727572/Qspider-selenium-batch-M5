package pop_ups_Handling;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Promt_Popup_Handle {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); //To Declare Implicit Wait
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); //To Declare Explicit Wait
		
		driver.get("https://the-internet.herokuapp.com"); //To Launch The Application
		
		driver.findElement(By.xpath("//a[text()='JavaScript Alerts']")).click();
		
		driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
		Thread.sleep(500);
		
		Alert simpleAlt = driver.switchTo().alert(); // To Switch the control to the Simple Alert pop-up
		simpleAlt.sendKeys("So, What the hell I suppose to do"); //TO send Text to the Text box of the Pop-up
		Thread.sleep(500);
		
		simpleAlt.accept(); // To Click on OK button
		
		//simpleAlt.dismiss(); // To click on "Cancel" button
		Thread.sleep(1000);
		
		driver.quit(); //To close the Browser window
	}

}
