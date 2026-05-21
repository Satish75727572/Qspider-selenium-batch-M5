package wedElement_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class getSize_Method {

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
		
		//To get Size of the email Text Box
		Dimension size = emailTB.getSize();
		
		//To get height of the email Text Box
		int height = size.getHeight();
		
		//To get Width of the email Text Box
		int width = size.getWidth();
		
		//Print both Height and Width of Email of Email Text box
		System.out.println("Height is "+height+" pixel and Width is "+width+" pixel for the 'Text box' of 'Emai' Web Element");
		
		driver.quit();
	}

}
