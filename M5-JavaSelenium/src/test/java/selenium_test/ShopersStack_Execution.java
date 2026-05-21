package selenium_test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


//Not executed in the Selenium test.
public class ShopersStack_Execution {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		driver.get("https://www.shoppersstack.com/products_page/57");
		
		driver.findElement(By.id("Check Delivery")).sendKeys("442001");
		
		WebElement checkbutton = driver.findElement(By.id("Check"));
		
		wait.until(ExpectedConditions.elementToBeClickable(checkbutton));
		checkbutton.click();
		
		Thread.sleep(3000);
		
		driver.quit();
	}
}