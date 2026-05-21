package actionsClass_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MoverToElement_Method {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
						
		//Go to the Demo Web shop application.
		driver.get("https://www.myntra.com/");
		Thread.sleep(2000);
		
		//To Find Men Nav Bar
		WebElement menNavBar = driver.findElement(By.xpath("//div[@class='desktop-navLink']/child:: a[text()='Men']"));
		
		//Create a Object of Actions class
		Actions act = new Actions(driver);
		
		//To perform the Hover action on Man Nav Bar
		act.moveToElement(menNavBar).perform();
	}

}
