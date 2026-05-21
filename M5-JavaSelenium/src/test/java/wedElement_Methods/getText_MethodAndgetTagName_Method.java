package wedElement_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class getText_MethodAndgetTagName_Method 
{

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(5000);
		
		//Close the Log In Pop-up
		driver.findElement(By.xpath("//span[@role='button']")).click();
		Thread.sleep(2000);
		
		//Find search box Web Element
		WebElement searchBox = driver.findElement(By.xpath("//input[@name='q']"));
		
		
		//Find tag Name using getTagName()
		String tagName = searchBox.getTagName();
		System.out.println("Tag Name = "+tagName);
		
		//Find Search box and send keys and press ENTER using sendKeys()
		searchBox.sendKeys("best phones under 5000",Keys.ENTER);
		Thread.sleep(4000);
		
		//Find the price of product and fetch the price of product using getText() and print
		String priceOfProduct = driver.findElement(By.xpath("//div[contains(text(),'Nokia 2660 Flip 4G Volte Dual')]/../..//div[contains(@class,'hZ3P6w')]")).getText();
		System.out.println("Price Of Product = "+priceOfProduct);
		
		driver.quit();
	}

}
