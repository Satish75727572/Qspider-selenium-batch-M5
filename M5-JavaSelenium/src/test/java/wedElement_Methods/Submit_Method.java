package wedElement_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Submit_Method {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		//Go to the demo Web shop web site
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		
		//Click on Log In link
		driver.findElement(By.xpath("//a[text()='Log in']")).click();
		Thread.sleep(1000);
		
		//Send Value to the Email Text box
		WebElement emailTB = driver.findElement(By.id("Email"));
		emailTB.clear();
		emailTB.sendKeys("sawaitanmay1212@gmail.com");
		Thread.sleep(1000);
		
		//Send Value to to Password Text box
		WebElement passTB = driver.findElement(By.id("Password"));
		passTB.clear();
		passTB.sendKeys("Pass@1234567890");
		Thread.sleep(1000);
		
		//Locate the Log in button
		WebElement loginButton = driver.findElement(By.xpath("//input[@value='Log in']"));
		loginButton.submit();  //Click on Log in button using submit() method
		Thread.sleep(3000);
		
		driver.quit();
	}

}
