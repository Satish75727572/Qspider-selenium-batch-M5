package wedElement_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class getLocation_Method {

	public static void main(String[] args) throws Exception 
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
		
		//To get location of the email Text Box
		Point location = emailTB.getLocation();
		
		//To get height of the email Text Box
		int xaxix = location.getX();
		
		//To get Width of the email Text Box
		int yaxix = location.getY();
		
		//To fetch x-axix of Location 
		System.out.println("X-axix of Email Text Box = "+xaxix);
		
		//To fetch y-axix of Location
		System.out.println("X-axix of Email Text Box = "+yaxix);
		
		driver.quit();
	}

}
