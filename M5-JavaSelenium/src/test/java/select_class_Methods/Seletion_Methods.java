package select_class_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Seletion_Methods {

	public static void main(String[] args) throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://omayo.blogspot.com/");
		Thread.sleep(3000);
		
		WebElement dropdown1 = driver.findElement(By.id("drop1"));
		
		//Create the object of select class and specify which drop down to handle
		Select selec = new Select(dropdown1);
		
		//To select option index 
		selec.selectByIndex(4);
		Thread.sleep(2000);
		
		//To select option by value of "Value" attribute
		selec.selectByValue("jkl");
		Thread.sleep(2000);
		
		//To select option by Visible Text 
		selec.selectByVisibleText("doc 2");
		Thread.sleep(2000);
		
		//selec.deselectByIndex(4); //Throws an unsupportedOperationException Exceptions
		
		driver.quit();

	}

}
