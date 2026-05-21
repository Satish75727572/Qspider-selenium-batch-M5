package xPath_Programs;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Relative_XPath_P5 
{

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://qspiders.com/course/7");
		Thread.sleep(3000);
		
		String CourseContain = driver.findElement(By.xpath("//div[starts-with(. ,' Course Content')]")).getText();
		System.out.println(CourseContain);
	}

}
