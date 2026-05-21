package wedElement_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsDisplayed_Methof {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(2000);
		
		//To find Hidden box
		driver.findElement(By.xpath("//a[text()='Hidden Elements & AJAX']")).click();
		Thread.sleep(2000);
		
		WebElement inputBox2 = driver.findElement(By.id("input2"));
		
		//To check the whether is Text box is visible 
		boolean res = inputBox2.isDisplayed();
		
		System.out.println("Result of Funtion = "+res);// Print the result
		
		if (!inputBox2.isDisplayed()) 
		{
			driver.findElement(By.id("toggleInput")).click(); //to make it visible
		}
		
		inputBox2.sendKeys("Tanmay"); //Pass the input in text box
		
		Thread.sleep(1000);
		
		driver.quit();
	}
}
