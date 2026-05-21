package javaScriptExecuter;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SendValueIn_Disabled_TextFiled {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//li[text()='Disabled']")).click();
		Thread.sleep(2000);
	
		//To Locate name Text Filed
		WebElement nametext = driver.findElement(By.id("name"));
		WebElement emailtext = driver.findElement(By.id("email"));
		WebElement passtext = driver.findElement(By.id("password"));
		
		//TO Down-casting the driver instance to JavascriptExecutor type
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		//TO Enter the data in Name Text Filed
		js.executeAsyncScript("arguments[0].value='Tanmay'", nametext);
		Thread.sleep(2000);
		
		js.executeAsyncScript("arguments[0].value='tanmay@gmail.com'", emailtext);
		Thread.sleep(2000);
		
		js.executeAsyncScript("arguments[0].value='password'", passtext);
		Thread.sleep(2000);
	}

}
