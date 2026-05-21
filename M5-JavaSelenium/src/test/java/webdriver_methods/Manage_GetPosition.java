package webdriver_methods;

import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Manage_GetPosition 
{

	public static void main(String[] args) 
	{
		//Launch the Browser
		WebDriver driver = new EdgeDriver();
		
		//Get the position of the browser
		Point pos = driver.manage().window().getPosition();
		System.out.println("(X, Y) ==> "+pos);
		System.out.println(" X ==> "+pos.getX());
		System.out.println(" Y ==> "+pos.getY());
		/*
		//Maximized the Window
		driver.manage().window().maximize();
		
		// Again Get the position of the browser
		pos = driver.manage().window().getPosition();
		System.out.println("(X, Y) ==> "+pos);
		System.out.println(" X ==> "+pos.getX());
		System.out.println(" Y ==> "+pos.getY());
	*/
	}
}