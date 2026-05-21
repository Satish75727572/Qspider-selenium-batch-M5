package javaScriptExecuter;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ScrollInToView_Method {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		driver.get("https://doodles.google/");
		Thread.sleep(2000);
		
		//To locate ele
		WebElement tagertElemrnt = driver.findElement(By.xpath("//h2[text()='Find your Doodle']"));
		
		//TO Down-casting the driver instance to JavascriptExecutor type
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		//Scrolling till the element is places at the down of the view port
		js.executeScript("arguments[0].scrollIntoView(false)", tagertElemrnt);
		Thread.sleep(2000);
		
		//Scrolling till the element is places at the top of the view port
		js.executeScript("arguments[0].scrollIntoView(true)", tagertElemrnt);
		Thread.sleep(2000);

	}

}
