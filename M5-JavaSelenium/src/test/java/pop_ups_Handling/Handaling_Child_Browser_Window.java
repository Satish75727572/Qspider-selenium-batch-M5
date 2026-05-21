package pop_ups_Handling;

import java.time.Duration;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Handaling_Child_Browser_Window {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		driver.get("https://omayo.blogspot.com/");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//a[text()='Open a popup window']")).click(); //To Click on Open a popup window Link
		Thread.sleep(2000);
		
		Set<String> allWindowIDs = driver.getWindowHandles(); //To get all Window Ids
		
		String windowTitle = "New Window";// To store excepted widow title
		
		for (String win : allWindowIDs) 
		{
			driver.switchTo().window(win); //To Switch the control to the window
			
			@Nullable
			String actualtitle = driver.getTitle(); // To Fetch the Title of Current window after switching the control
			if(windowTitle.equals(allWindowIDs)) //To Compare the Titles 
			{
				break;//T break The Loop
			}
		}
		
		driver.close(); //To Close the Child Browser Window
		
		driver.quit(); //To Close the Parent Window
	}

}
