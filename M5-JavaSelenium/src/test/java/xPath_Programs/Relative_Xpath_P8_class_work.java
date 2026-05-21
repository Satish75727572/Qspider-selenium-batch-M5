package xPath_Programs;

import java.util.List;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Relative_Xpath_P8_class_work {

	public static void main(String[] args) throws InterruptedException 
	{
		Scanner sc = new Scanner(System.in);
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.amazon.in/");
		Thread.sleep(4000);
		
		System.out.print("Enter the Product Name = ");
		String product = sc.next();
		
		driver.findElement(By.cssSelector("#twotabsearchtextbox")).sendKeys(product);
		Thread.sleep(5000);
		
		driver.findElement(By.cssSelector("#nav-search-submit-button")).click();
		Thread.sleep(1000);
		
		List<WebElement> addedProduct = driver.findElements(By.xpath("(//button[.='Add to cart'])[position() <=5]"));
		Thread.sleep(1000);
		
		for (WebElement webElement : addedProduct) 
		{
			webElement.click();
			Thread.sleep(4000);
		}
		
		driver.quit();
		
	}

}
