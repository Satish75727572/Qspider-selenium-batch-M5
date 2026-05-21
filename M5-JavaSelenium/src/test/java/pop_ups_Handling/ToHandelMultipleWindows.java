package pop_ups_Handling;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ToHandelMultipleWindows {

	public static void main(String[] args) throws InterruptedException, IOException 
	{
		//To fetch the current Date and Time convert it into String format  
		String dateTime = LocalDateTime.now().toString();
				
		//To replace the ":" to "-" because ":" gives java.io.FileNotFoundException
		String date = dateTime.replace(":", "-");
				
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		
		driver.get("https://demoapps.qspiders.com/ui/browser/multipleWindow?sublist=2");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//button[text()='Shop Now']")).click();
		
		String mainwindow = driver.getWindowHandle();
		
		String expextedWindowTitel = "Demoapps - High-Performance Laptop";
		
		Set<String> allwindow = driver.getWindowHandles();
		for (String winID : allwindow) 
		{
			driver.switchTo().window(winID);
			String actTite = driver.getTitle();
			
			if(actTite.equals(expextedWindowTitel))
			{
				break;
			}
		}
		
				
		driver.findElement(By.xpath("//button[text()='Add to Cart']")).click();
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//*[name()='svg']")).click(); //To handle a SVG tag 
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		
		File src = ts.getScreenshotAs(OutputType.FILE);
		
		File dest = new File("./screenshots/High"+date+".jpeg");
		
		FileHandler.copy(src, dest);
		
		driver.quit();
		
	}

}
