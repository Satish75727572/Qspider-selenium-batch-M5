package actionsClass_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ContaxtClick_Methods {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
						
		//Go to the Myntra shop application.
		driver.get("https://demoapps.qspiders.com/ui/button/buttonRight?sublist=1");
		Thread.sleep(2000);
		
		WebElement Rbutton = driver.findElement(By.id("btn_a"));
		//FUButton.click(); // Not able to click give, give exceptions 
		
		Actions act = new Actions(driver);
		
		//act.moveToElement(Rbutton).contextClick().pause(2000).perform(); //To right click action using contextClick() method
		
		act.contextClick(Rbutton).perform(); //To right click action using contextClick(WebElement) method
		
		WebElement no_options = driver.findElement(By.xpath("//div[text()='Yes']"));
		
		act.click(no_options).pause(2000).perform(); //To click the Options using click(Action Class) method
		
		WebElement massage = driver.findElement(By.xpath("//span[text()='You selected \"Yes\"']")); //To get the Massage after click the option
		
		System.out.println(massage.getText()); // To capture a Text of the massage
		
		Thread.sleep(2000);
		
		driver.quit();
	}

}
