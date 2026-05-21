package webdriver_methods;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Manage_Window_GetSize 
{

	public static void main(String[] args) 
	{
		//Launch the Web Browser
		WebDriver driver = new ChromeDriver();
		
		//Capture the size of Browser
		Dimension size = driver.manage().window().getSize();
		System.out.println("Dimention od the Window => "+size);
		System.out.println("Hight od the Window => "+size.getHeight());
		System.out.println("Width od the Window => "+size.getWidth());
		
		//Maximize the browser
		driver.manage().window().maximize();
		
		//Dimension after maximized window
		size = driver.manage().window().getSize();
		System.out.println("Dimention od the Window => "+size);
		System.out.println("Hight od the Window => "+size.getHeight());
		System.out.println("Width od the Window => "+size.getWidth());
	}

}