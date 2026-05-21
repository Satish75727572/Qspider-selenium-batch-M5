package wedElement_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class getCssValue_Method {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		//Go to the Demo webs hop Web site
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		
		
		//Click Log in Link
		driver.findElement(By.xpath("//a[text()='Log in']")).click();
		Thread.sleep(1000);
		
		//Find Email Text Box
		WebElement emailTB = driver.findElement(By.id("Email"));
		emailTB.clear(); // Clear text box
		emailTB.sendKeys("Tanmay",Keys.ENTER);// Pass value in Email text box
		Thread.sleep(1000);
		
		//To Find the error massage 
		WebElement errorMag = driver.findElement(By.xpath("//span[@for='Email']"));
		
		//To fetch the color of the massage
		String errorMsgColor = errorMag.getCssValue("Color");
		
		//Print the color of massage in From RGB format
		System.out.println("Color of Error Massage is = "+errorMsgColor);
		
		Thread.sleep(1000);
		
		driver.quit();
	}
}