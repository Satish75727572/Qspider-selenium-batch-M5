package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Id_String 
{

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com/");
		Thread.sleep(3000);
		
		//id
		WebElement email = driver.findElement(By.id("_R_oiqjbjb9pb6amH1_"));
		email.sendKeys("satish@gmail.com");
		
		WebElement passward = driver.findElement(By.id("_R_oqqjbjb9pb6amH1_"));
		passward.sendKeys("Passwrd@123");
		
		driver.quit();

	}

}
