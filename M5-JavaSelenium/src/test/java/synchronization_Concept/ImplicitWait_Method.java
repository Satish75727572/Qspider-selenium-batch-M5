package synchronization_Concept;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class ImplicitWait_Method {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20)); //To Decclre Inplicet Wait
		
		driver.get("https://www.shoppersstack.com/");
		
		driver.findElement(By.xpath("//a[@id='men']")).click();
			
	}

}
