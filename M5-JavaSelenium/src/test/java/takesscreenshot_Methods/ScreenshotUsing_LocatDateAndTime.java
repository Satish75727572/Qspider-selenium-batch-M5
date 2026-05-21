package takesscreenshot_Methods;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenshotUsing_LocatDateAndTime {

	public static void main(String[] args) throws InterruptedException, IOException 
	{
		//To fetch the current Date and Time convert it into String format  
		String dateTime = LocalDateTime.now().toString();
		
		//To replace the ":" to "-" because ":" gives java.io.FileNotFoundException
		String date = dateTime.replace(":", "-");
		
		//Launch the Empty Chrome Browser and Maximized it.
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
				
		//Go to the Demo Web shop application.
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(4000);
				
		//To Type cast the reference of WebDriver into TekeScreenshot.
		TakesScreenshot ts = (TakesScreenshot)driver;
				
		//To take screenshot and store it temporarily,
		File src = ts.getScreenshotAs(OutputType.FILE);
				
		//To specify where to store the screenshot, with that name and what file extension.
		File dest = new File("./screenshots/DWshop."+date+".jpeg");
				
		//To copy and Pest the screenshot in specified location and it will throw the IOException(Input Output Exception).
		FileHandler.copy(src, dest);
				
		Thread.sleep(1000);
				
		driver.quit();
	}

}
