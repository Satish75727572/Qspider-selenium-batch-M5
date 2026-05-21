package webdriver_methods;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Manage_Window_Set_Size_Method 
{

	public static void main(String[] args) 
	{
		WebDriver driver = new EdgeDriver();
		driver.manage().window().setSize(new Dimension(1000, 1000));
		
		Dimension size = driver.manage().window().getSize();
		System.out.println("Dimention od the Window => "+size);
		System.out.println("Hight od the Window => "+size.getHeight());
		System.out.println("Width od the Window => "+size.getWidth());
		
		driver.manage().window().setPosition(new Point(100, 200));
		Point pos = driver.manage().window().getPosition();
		System.out.println("(X, Y) ==> "+pos);
		System.out.println(" X ==> "+pos.getX());
		System.out.println(" Y ==> "+pos.getY());
	}

}
