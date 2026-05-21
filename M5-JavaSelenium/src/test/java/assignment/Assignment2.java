package assignment;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Assignment2 
{

	public static void main(String[] args)
	{
		WebDriver driver;
		driver = new EdgeDriver();
		
		driver.manage().window().setPosition(new Point(12,20));
		System.out.println("(X, Y) ==> ");
		driver.manage().window().setSize(new Dimension(250, 200));
		
		driver = new ChromeDriver();
		driver.manage().window().setPosition(new Point(150,140));
		driver.manage().window().setSize(new Dimension(300, 200));
	}

}
