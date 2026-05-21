package wedElement_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsSelected_Method {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(2000);
		
		//To find Hidden box
		driver.findElement(By.xpath("//a[text()='Hidden Elements & AJAX']")).click();
		Thread.sleep(2000);
		
		WebElement checkbox = driver.findElement(By.id("checkbox1"));
		
		boolean res1 = checkbox.isSelected();
		System.out.println("Is check box Selected ? : "+res1);
		
		if (!checkbox.isSelected()) 
		{
			checkbox.click();
		}
		
		//To print the result after selecting Check box
		System.out.println("Is check box Selected ? : "+checkbox.isSelected());
		
		Thread.sleep(1000);
		
		driver.quit();
	}

}
