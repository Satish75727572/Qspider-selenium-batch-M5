package wedElement_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Clear_Method {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//a[text()='Log in']")).click();
		Thread.sleep(2000);
		
		WebElement email = driver.findElement(By.id("Email"));
		email.sendKeys("sawai12@gmail.com",Keys.CONTROL+"a");
		Thread.sleep(500);
		email.sendKeys(Keys.CONTROL+"c");
		Thread.sleep(500);
		email.sendKeys(Keys.TAB,Keys.CONTROL+"v");
		Thread.sleep(500);
		
		email.clear();
		Thread.sleep(2000);
		
		driver.quit();
		
		
	}

}
