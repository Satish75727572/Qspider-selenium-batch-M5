package assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Script {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver=new ChromeDriver();
	    driver.manage().window().maximize();
	    
	    driver.get("https://www.flipkart.com/");
	    Thread.sleep(1000);
	    
	    try 
	    {
	    	driver.findElement(By.xpath("//span[@class='b3wTlE']")).click();
		} 
	    catch (Exception e) 
	    {
			// TODO: handle exception
		}
	    
	    //Find Search box and Enter Value and press enter
	    driver.findElement(By.name("q")).sendKeys("Shoes",Keys.ENTER);
	    Thread.sleep(500);
	}

}
