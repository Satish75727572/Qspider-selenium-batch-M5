package xPath_Programs;

import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Dynamic_Xpath_Using_Amazon {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Mobile");
		Thread.sleep(1000);
		
		driver.findElement(By.cssSelector("#nav-search-submit-button")).click();
		Thread.sleep(1000);
		
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the Product Name you want to enter = ");
		String ProName = sc.nextLine();
		
		driver.findElement(By.xpath("//a[starts-with(.,'"+ProName+"')]/../..//button[.='Add to cart']")).click();
	}

}
