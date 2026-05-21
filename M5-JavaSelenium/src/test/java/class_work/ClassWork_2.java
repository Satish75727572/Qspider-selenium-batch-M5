package class_work;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClassWork_2 
{

	public static void main(String[] args) throws InterruptedException 
	{
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			
			driver.get("https://business.facebook.com/signup");
			Thread.sleep(8000);
			
			driver.findElement(By.name("firstname")).sendKeys("Satish");
			Thread.sleep(1000);
			
			driver.findElement(By.name("lastname")).sendKeys("Shelke");
			Thread.sleep(1000);
			
			driver.findElement(By.name("birthday_year")).sendKeys("2004");
			Thread.sleep(1000);
			
			driver.findElement(By.id("sex")).click();
			Thread.sleep(1000);
			
			driver.findElement(By.name("reg_email__")).sendKeys("8767120896");
			Thread.sleep(1000);
			
			driver.findElement(By.name("reg_passwd__")).sendKeys("Admin@123");
			Thread.sleep(1000);
			
			driver.findElement(By.name("websubmit")).click();			
	}

}
