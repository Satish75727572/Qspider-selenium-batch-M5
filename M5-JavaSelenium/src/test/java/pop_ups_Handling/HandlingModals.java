package pop_ups_Handling;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HandlingModals {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15)); //To Declare Implicit Wait
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15)); //To Declare Explicit Wait
		
		driver.get("https://www.makemytrip.com/");
		Thread.sleep(4000);
		
		driver.findElement(By.xpath("//span[@data-cy='closeModal']")).click();
		Thread.sleep(3000);
		
		
		
		driver.findElement(By.xpath("//span[@class='fltSwipCircle']")).click();
		Thread.sleep(2000);
		
		driver.quit();
	}

}
