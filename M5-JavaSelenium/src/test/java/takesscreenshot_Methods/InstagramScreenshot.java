package takesscreenshot_Methods;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import com.google.common.io.Files;

public class InstagramScreenshot {

	public static void main(String[] args) throws InterruptedException, IOException {
		
		String dateTime = LocalDateTime.now().toString();
		
		//To replace the ":" to "-" because ":" gives java.io.FileNotFoundException
		String date = dateTime.replace(":", "-");
				
		//Launch the Empty Chrome Browser and Maximized it.
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
						
		//Go to the Demo Web shop application.
		driver.get("https://www.instagram.com/");
		Thread.sleep(2000);
		
		WebElement instagramTextBox = driver.findElement(By.name("email"));
		
		File src = instagramTextBox.getScreenshotAs(OutputType.FILE);
		
		File dist = new File("./screenshots/InstagramSS"+date+".jpeg");
		
		//FileHandler.copy(src, dist);
		
		FileHandler.copy(src, dist);
		
		driver.quit();

	}

}
