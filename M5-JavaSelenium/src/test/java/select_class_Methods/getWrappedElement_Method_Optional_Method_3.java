package select_class_Methods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class getWrappedElement_Method_Optional_Method_3 {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(3000);
		
		WebElement animalDD = driver.findElement(By.id("animals"));
		
		Select sel = new Select(animalDD);
		
		//To Verify the Drop down is Multi-select or Not
		if (sel.isMultiple()) {
			System.out.println("Animal Drop Down is Multi-Selet Drop Down");
		}
		else{
			System.out.println("Animal Drop Down is Not Multi-Selet Drop Down");
		}
		
		System.out.println();
		List<WebElement> allOptions = sel.getOptions(); //To fetch all option from Drop Down
		System.out.println("===================== All Options Preaent in Drop Down Are (Using allOptions() Method) : ==================================");
		
		for (WebElement op1 : allOptions) {
			System.out.println(op1.getText()); //To Print all option from Drop Down
			Thread.sleep(500);
		}
		
		System.out.println();
		System.out.println("===================== All Options Preaent in Drop Down Are (Using getWrappedElement() Method) : ==================================");
		WebElement allops = sel.getWrappedElement(); //To fetch all option from Drop Down
		System.out.println(allops.getText()); //To Print all option from Drop Down
		
		
		Thread.sleep(3000);
		
		driver.quit();
	}
}