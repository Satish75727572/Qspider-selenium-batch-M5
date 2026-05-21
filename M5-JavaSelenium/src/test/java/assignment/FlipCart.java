package assignment;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlipCart 
{

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver=new ChromeDriver();
	    driver.manage().window().maximize();
	    
	    driver.get("https://www.flipkart.com/");
	    Thread.sleep(5000);
	    
	    try 
	    {
	    	driver.findElement(By.xpath("//span[@class='b3wTlE']")).click();
		} 
	    catch (Exception e) 
	    {
			// TODO: handle exception
		}
	    
	    //Find Search box and Enter Value and press enter
	    driver.findElement(By.name("q")).sendKeys("laptop",Keys.ENTER);
	    Thread.sleep(500);
	    
	    //TO click on Brand Section
	    driver.findElement(By.xpath("//div[text()='Brand']")).click();
	    Thread.sleep(1000);
	   
	    //To Select first HP's Check box 
	    driver.findElement(By.xpath("//div[text()='HP']/..//div[@class='ybaCDx']")).click();
	    Thread.sleep(1000);
	    
	    //To enter and then select Processor
	    driver.findElement(By.xpath("//input[@class='MocAag']")).sendKeys("i5");
	    driver.findElement(By.xpath("//div[text()='Core i5']/..//div[@class='ybaCDx']")).click();
	    Thread.sleep(1000);
	    
	    //To click on RAM Section and To locate and select *B Ram from RAM section
	    driver.findElement(By.xpath("//div[text()='RAM Capacity']")).click(); 
	    driver.findElement(By.xpath("//div[text()='8 GB']/..//div[@class='ybaCDx']")).click();
	    Thread.sleep(1000);
	    
	    //To Click on
	    driver.findElement(By.xpath("//div[text()='Operating System']")).click();
		driver.findElement(By.xpath("//div[text()='Windows 11']/..//div[@class='ybaCDx']")).click();
		Thread.sleep(1000);
	    
	    //TO find all Product Name on Page after apply filter 
	    List<WebElement> name = driver.findElements(By.xpath("//div[@class='RG5Slk']"));  
	    
	    //TO find all Product Price on Page after apply filter
	    List<WebElement> price =driver.findElements(By.xpath("//div[@class='hZ3P6w DeU9vF']"));
	    
	    //Initialize the count the Product
	    int SnNO = 1; 
	    //TO print Product name and Price along side by side
	    for(int i = 0; i < name.size(); i++,SnNO++) 
	    {
	        String Laptoptname = name.get(i).getText();
	        String Laptoptprice = price.get(i).getText();
	        System.out.println(SnNO+" => Product name: " +Laptoptname + " Product Price: " + Laptoptprice);
	    }	    
	}		     
}	  