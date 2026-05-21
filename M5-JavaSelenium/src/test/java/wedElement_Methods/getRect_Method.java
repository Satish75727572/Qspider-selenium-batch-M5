package wedElement_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class getRect_Method {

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
		
		//To get  of the email Text Box
		Rectangle rect = emailTB.getRect();
		
		//To get height of the email Text Box
		int h = rect.getHeight();
		System.out.println("Height of Email Text Box = "+h);
		
		//To get Width of the email Text Box
		int w = rect.getWidth();
		System.out.println("Width of Email Text Box = "+w);
		
		System.out.println("======================================================");
		
		//To fetch x-axix of Location 
		int xaxix = rect.getX();
		System.out.println("X-axix of Email Text Box = "+xaxix);
		
		//To fetch y-axix of Location
		int yaxix = rect.getY();
		System.out.println("X-axix of Email Text Box = "+yaxix);
		
		driver.quit();
	}

}
