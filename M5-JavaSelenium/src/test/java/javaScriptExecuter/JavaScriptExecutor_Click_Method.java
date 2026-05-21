package javaScriptExecuter;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class JavaScriptExecutor_Click_Method {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		driver.get("https://demoapps.qspiders.com/ui/button/buttonDisabled?sublist=4");
		Thread.sleep(2000);
	
		
		//To locate the disabled download button and store it in Variable 
		WebElement checkBox = driver.findElement(By.id("submitButton"));
		
		//TO Down-casting the driver instance to JavascriptExecutor type
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeAsyncScript("arguments[0].click()", checkBox); //To Click on Disabled Download Button
	}

}
