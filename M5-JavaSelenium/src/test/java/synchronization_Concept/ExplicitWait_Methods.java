package synchronization_Concept;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWait_Methods {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15)); //To Declare Implicit Wait
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15)); //To Declare Explicit Wait
		
		driver.get("https://omayo.blogspot.com/"); //To Launch The Application
		
		driver.findElement(By.xpath("//button[text()='Check this']")).click(); //To Click on "Check this" button
		
		WebElement MrCheckBox = driver.findElement(By.xpath("//input[@id='dte']")); //To find the Check box to be Clicked
		
		//To apply explicit wait and make script wait until the check box is become click able.  
		wait.until(ExpectedConditions.elementToBeClickable(MrCheckBox)).click();
	}

}
