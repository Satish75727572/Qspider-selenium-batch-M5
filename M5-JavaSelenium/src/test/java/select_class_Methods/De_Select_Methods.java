package select_class_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class De_Select_Methods {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://omayo.blogspot.com/");
		Thread.sleep(3000);
		
		WebElement multiselectDrDo = driver.findElement(By.id("multiselect1"));
		
		Select multiselect = new Select(multiselectDrDo);
		
		//To select Multiple Options
		multiselect.selectByIndex(0);
		Thread.sleep(1000);
		
		multiselect.selectByValue("Hyundaix");
		Thread.sleep(1000);
		
		multiselect.selectByVisibleText("Swift");
		Thread.sleep(1000);
		
		//To De-select selected options.
		
		multiselect.deselectByIndex(2);
		Thread.sleep(1000);
		
		multiselect.deselectByValue("swiftx");
		Thread.sleep(1000);
		
		multiselect.deselectByVisibleText("Volvo");
		Thread.sleep(1000);
		
		//To select select Options
		multiselect.selectByIndex(0);
		Thread.sleep(1000);
		
		multiselect.selectByValue("Hyundaix");
		Thread.sleep(1000);
		
		multiselect.selectByVisibleText("Swift");
		Thread.sleep(1000);
		
		multiselect.selectByIndex(3);
		Thread.sleep(1000);
		
		//To de-select All
		multiselect.deselectAll();
		
		Thread.sleep(2000);
		
		driver.quit();
	}

}
