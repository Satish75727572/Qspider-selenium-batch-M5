package xPath_Programs;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class Relative_XPath_P7 
{

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		// 1) Navigate to Blinkit
		 driver.get("https://www.blinkit.com/");
		 Thread.sleep(3000);

		
		 // 2) Enter Location (Modify XPath after inspecting actual DOM)
		 driver.findElement(By.xpath("(//input[@type='text'])[1]")).sendKeys("pune");
		 Thread.sleep(2000);

		 // Select first suggestion
		 driver.findElement(By.xpath("(//div[contains(@class,'LocationSearchList')]//div)[1]")).click();
		 Thread.sleep(5000);
		 
		 driver.findElement(By.xpath("(//div[.='ADD'])[last()-1]")).click();
		Thread.sleep(2000);
		 
		// 5) Add 4th product to cart
		//driver.findElement(By.xpath("(//div[.='ADD'])[4]")).click();
		//Thread.sleep(2000);
		
		driver.quit();

	}
}
