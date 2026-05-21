package assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class InpliciteAndExpliciteWaits_Assignment {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); //To Declare Implicit Wait
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); //To Declare Explicit Wait
		
		driver.get("https://the-internet.herokuapp.com"); //To Launch The Application
		
		driver.findElement(By.xpath("//a[text()='Dynamic Controls']")).click();
		
		driver.findElement(By.xpath("//button[text()='Enable']")).click();
		
		WebElement textbox = driver.findElement(By.xpath("//input[@type='text']"));
		
		wait.until(ExpectedConditions.elementToBeClickable(textbox)).sendKeys("Tanmay Sawai");
		
	}

}
