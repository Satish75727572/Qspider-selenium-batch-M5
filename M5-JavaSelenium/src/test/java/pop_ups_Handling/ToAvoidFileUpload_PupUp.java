package pop_ups_Handling;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ToAvoidFileUpload_PupUp {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		driver.get("https://omayo.blogspot.com/");
		Thread.sleep(2000);
		
		//TO Find the "File Upload" Button
		WebElement uploadbutton = driver.findElement(By.id("uploadfile"));
		
		//To Upload the file using File Path
		uploadbutton.sendKeys("C:\\Users\\APPLE\\OneDrive\\Pictures\\project\\images.jfif");
		
		Thread.sleep(2000);
		
		driver.quit();
	}

}
