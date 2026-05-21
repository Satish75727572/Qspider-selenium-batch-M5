package javaScriptExecuter;

import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ScrollTo_Method {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		driver.get("https://doodles.google/");
		Thread.sleep(2000);
		
		//TO Down-casting the driver instance to JavascriptExecutor type
		JavascriptExecutor js = (JavascriptExecutor)driver;
		 
		//To Scrolling 500 units/pixel down-word
		js.executeScript("window.scrollTo(0,500)");
		Thread.sleep(2000);
		//To Scrolling 900 units/pixel down-word
		js.executeScript("window.scrollTo(0,900)");
		Thread.sleep(2000);
	}

}
