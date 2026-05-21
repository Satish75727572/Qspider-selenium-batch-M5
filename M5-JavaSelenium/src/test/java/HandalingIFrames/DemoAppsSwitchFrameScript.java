package HandalingIFrames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utilityPack.HandlingFrames;

public class DemoAppsSwitchFrameScript {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		
		driver.get("https://demoapps.qspiders.com/ui/browser/multipleWindow?sublist=2");
		Thread.sleep(2000);
		
		driver.get("https://demoapps.qspiders.com/ui/frames?sublist=0");
		Thread.sleep(1000);
		
		//wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(0)); //Using Explicit Wait Methods for Frames
		
		
		driver.switchTo().frame(0);
		Thread.sleep(2000);
		
		driver.findElement(By.id("username")).sendKeys("Satish");
		Thread.sleep(1000);
		
		//driver.switchTo().parentFrame(); //To switch the control to the outer frame
		
		driver.switchTo().defaultContent(); //To switch control out of all the frames 
		
		//To Click on "Nested iframe" link which is present on the main Web frame/Page
		driver.findElement(By.xpath("//a[text()='Nested iframe']")).click();
	}

}
