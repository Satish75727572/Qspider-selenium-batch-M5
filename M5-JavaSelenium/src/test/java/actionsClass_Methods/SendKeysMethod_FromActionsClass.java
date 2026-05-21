package actionsClass_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.WheelInput.ScrollOrigin;

public class SendKeysMethod_FromActionsClass {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
						
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//a[text()='Log in']")).click();
		Thread.sleep(2000);
		
		WebElement emailTextBox = driver.findElement(By.id("Email"));
		
		WebElement passwordTextBox = driver.findElement(By.id("Password"));
		
		WebElement loginbutton = driver.findElement(By.xpath("//input[@value='Log in']"));
		
		//Object of Actions Class
		Actions act = new Actions(driver);
		
		//To Send Inputs in Email text Box using SendKess() of Actions Class
		act.moveToElement(emailTextBox).sendKeys("tanmaysawai@gmail.com").perform();
		Thread.sleep(2000);
		
		//To Send input in Password Text Box using SendKess() of Actions Class
		act.pause(2000).sendKeys(passwordTextBox, "LordShiva@1234567890").perform();
		
		//To enter Login Button using SendKess() of Actions Class
		act.sendKeys(loginbutton,Keys.ENTER).perform();
		Thread.sleep(3000);
	}

}
