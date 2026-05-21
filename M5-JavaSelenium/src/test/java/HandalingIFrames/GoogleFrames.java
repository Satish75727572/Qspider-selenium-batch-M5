package HandalingIFrames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import utilityPack.HandlingFrames;

public class GoogleFrames {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		
		driver.get("https://google.co.in/");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//a[@aria-label='Google apps']")).click();
		Thread.sleep(2000);
		
		WebElement frameElement = driver.findElement(By.xpath("//iframe[@role='presentation']"));
		
		//driver.switchTo().frame(0); //To Switch the control to the frame using Index
		
		//driver.switchTo().frame("app"); //To Switch the control to the frame using Name and Id attribute values
			
		driver.switchTo().frame(frameElement);
		
		driver.findElement(By.xpath("//span[text()='Maps']")).click();
	}

}
