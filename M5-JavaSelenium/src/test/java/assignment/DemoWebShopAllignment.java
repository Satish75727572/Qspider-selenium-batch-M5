package assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoWebShopAllignment {

	public static void main(String[] args) throws InterruptedException 
	{
		// TO check the Allignment 
		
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
		WebElement passTB = driver.findElement(By.id("Password"));
		
		Point emalLoc = emailTB.getLocation();
		Point passLoc = passTB.getLocation();
		
		Dimension emailS = emailTB.getSize();
		Dimension passS = passTB.getSize();
		
		int leftAllignmentDiff = emalLoc.getX()-passLoc.getX();
		
		if (leftAllignmentDiff > -5 && leftAllignmentDiff < 5) 
		{
			System.out.println("Left Allignment is Coeect....");
		}
		else
		{
			System.out.println("Left Allignment is NOT Coeect....");
		}
		
		int rigthAllignment = (emalLoc.getX()+emailS.getWidth())-(passLoc.getX()+passS.getWidth());
		
		if (rigthAllignment > -5 && rigthAllignment < 5) 
		{
			System.out.println("Rigth Allignment is Coeect....");
		}
		else
		{
			System.out.println("Rigth Allignment is NOT Coeect....");
		}
		
		int overlappingDiff = passLoc.getY()-(emalLoc.getY()+emailS.getHeight());
		
		if (overlappingDiff > 0) 
		{
			System.out.println("Elements are NOT OVERLAPPING....");
		}
		else
		{
			System.out.println("Elements are OVERLAPPING....");
		}
	
		driver.quit();
	}
}
