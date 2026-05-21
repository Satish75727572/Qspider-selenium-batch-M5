package pop_ups_Handling;

import java.time.Duration;
import java.time.LocalDateTime;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ToHandelCalenderPop_Up {

	public static void main(String[] args) throws InterruptedException 
	{		LocalDateTime systemDateTime = LocalDateTime.now();
	
	String monthName = systemDateTime.getMonth().toString();
	
	String month = monthName.charAt(0)+monthName.substring(1).toLowerCase();
	
	int day = systemDateTime.getDayOfMonth();
	
	int year = systemDateTime.getYear();
	
	String monthYear = month+" "+year;
	
	WebDriver driver = new FirefoxDriver();
	driver.manage().window().maximize();
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15)); //To Declare Implicit Wait
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15)); //To Declare Explicit Wait
	
	driver.get("https://www.makemytrip.com/");
	Thread.sleep(4000);
	
	driver.findElement(By.xpath("//span[@data-cy='closeModal']")).click();
	Thread.sleep(3000);
	
//	driver.findElement(By.xpath("//div[@class='tp-dt-header-icon']")).click();
//	Thread.sleep(2000);
	
	driver.findElement(By.xpath("//span[.='Departure']")).click();
	Thread.sleep(2000);
	
	driver.findElement(By.xpath("//div[text()='"+monthYear+"']/../..//p[text()='"+day+"']")).click();
	Thread.sleep(2000);
		driver.quit();
	}

}
