package selenium_test;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Flipkart_ProdutPrice_Exe {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.xpath("//span[@role='button']")).click();
		driver.findElement(By.name("q")).sendKeys("Mobiles",Keys.ENTER);
		
		driver.findElement(By.xpath("//div[@class='WoGl7t']//select[@class='hbnjE2']//option[@value='15000']"));
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@class='WoGl7t']//select[@class='hbnjE2']//option[@value='20000']"));

		
//		WebElement minprice = driver.findElement(By.xpath("//div[contains(@style,'translateX(0px)')]"));
//		
//		
//		//WebElement maxprice = driver.findElement(By.xpath("(//div[contains(@style,'translateX')])[2]"));
//		
//		Actions act = new Actions(driver);
//		
//		//To Scroll up to 15000/- RS
//		act.dragAndDropBy(minprice, 100, 0).perform();
//		Thread.sleep(2000);
//		
//		
//		driver.findElement(By.xpath("//div[@class='WoGl7t']//select[@class='hbnjE2']//option[@value='20000']"));
//		//To Scroll up to 20000/- RS
//		//act.dragAndDropBy(maxprice, -100, 0).perform();
		Thread.sleep(3000);

		List<WebElement> productprices = driver.findElements(By.xpath("//div[@class='hZ3P6w DeU9vF']"));
		for (int i = 0;i<productprices.size();i++) 
		{
			String mprice = productprices.get(i).getText();
			System.out.println("Product Price ==> "+mprice);
		}
		driver.quit();
	}
}