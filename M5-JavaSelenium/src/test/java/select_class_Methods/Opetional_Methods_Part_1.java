package select_class_Methods;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Opetional_Methods_Part_1 {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://omayo.blogspot.com/");
		Thread.sleep(3000);
		
		WebElement carDD = driver.findElement(By.id("multiselect1"));
		
		Select sel = new Select(carDD);
		
		//To Verify the Drop down is Multi-select or Not
		if (sel.isMultiple()) {
			System.out.println("Car Drop Down is Multi-Selet Drop Down");
		}
		else{
			System.out.println("Car Drop Down is Not Multi-Selet Drop Down");
		}
		
		//TO fetch all options from theDrop Down
		 List<WebElement> allCars = sel.getOptions();
		 
		//TO elect the options one by one.
		 for (WebElement car : allCars) 
		 {
			String value = car.getAttribute("value"); // To Fetch the value of all option.
			sel.selectByValue(value); // To select all options by their value.
			Thread.sleep(1000);
		 }
		 
		 sel.deselectAll(); //TO de-select all the options at once.
		 Thread.sleep(2000);
		 
		 driver.quit();
	}

}
