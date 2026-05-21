package pop_ups_Handling;

import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ToHandleFileUpload_PopUp {

	public static void main(String[] args) throws InterruptedException, IOException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		driver.get("https://omayo.blogspot.com/");
		Thread.sleep(2000);
		
		//TO Find the "File Upload" Button
		WebElement uploadbutton = driver.findElement(By.id("uploadfile"));
		
		Actions act = new Actions(driver);
		
		act.click(uploadbutton).perform();
		
		Runtime.getRuntime().exec("./autoITPrograms/FileUploadDemo.exe");
	}

}
