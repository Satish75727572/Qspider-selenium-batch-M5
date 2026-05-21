package assignment;

import java.net.http.WebSocket;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Assignment1 
{

	public static void main(String[] args) 
	{
		WebDriver driver;
		driver = new FirefoxDriver();
		driver.get("https://digital.idfcfirst.bank.in/apply/savings");
		String page = driver.getPageSource();
		System.out.println("Page Source Code is : "+page);
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		String url = driver.getCurrentUrl();
		
		driver = new EdgeDriver();
		driver.get("https://google.com/");
		String title = driver.getTitle();
		System.out.println("Title is:- "+title);
		
		driver = new ChromeDriver();
		String url1 = driver.getCurrentUrl();
		System.out.println(url1);
	}

}
