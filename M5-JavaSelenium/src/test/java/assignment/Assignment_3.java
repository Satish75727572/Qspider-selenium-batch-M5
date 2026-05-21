package assignment;

import java.net.MalformedURLException;
import java.net.URL;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_3 
{

	public static void main(String[] args) throws MalformedURLException, InterruptedException 
	{
		WebDriver driver;
		driver = new ChromeDriver();
		
		driver.navigate().to("https://www.amazon.in/");
		
		Thread.sleep(5000);
		
		//Capture title of Web Page
		@Nullable
		String tit = driver.getTitle();
		System.out.println("Title is => "+tit);
		
		//Get URL of web page
		@Nullable
		String url2 = driver.getCurrentUrl();
		System.out.println("URL is :=> "+url2);
		
		//Capture and print size of Web Page
		Dimension size = driver.manage().window().getSize();
		System.out.println("Dimention od the Window => "+size);
		System.out.println("Hight od the Window => "+size.getHeight());
		System.out.println("Width od the Window => "+size.getWidth());
		
		//Navigate to BMW India web page
		driver.navigate().to(new URL("https://www.bmw.in/en/index.html"));
		
		Thread.sleep(2000);
		
		//Capture title of Web Page
		@Nullable
		String title2 = driver.getTitle();
		System.out.println("Title is => "+title2);
		
		//Navigate back to amazon.in
		driver.navigate().back();
		
		//Navigate to udemy
		driver.navigate().to("https://www.udemy.com/");
		
		//Get URL of web page
		@Nullable
		String url3 = driver.getCurrentUrl();
		System.out.println("URL is :=> "+url3);
		
		//Maximized the Window browser window
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		
		//Close the Browser window
		driver.quit();
	}

}
