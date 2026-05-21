package wedElement_Methods;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class getAttribute_Method {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		//Go to the Demo webs hop Web site
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		String email = "sawaitanmay1212@gmail.com";
		
		//Click Log in Link
		driver.findElement(By.xpath("//a[text()='Log in']")).click();
		Thread.sleep(1000);
		
		//Find Email Text Box
		WebElement emailTB = driver.findElement(By.id("Email"));
		emailTB.clear(); // Clear text box
		emailTB.sendKeys(email);// Pass value in Email text box
		Thread.sleep(1000);
		
		@Nullable
		String attribval = emailTB.getAttribute("value"); //Fetch value of the attribute name value 
		System.out.println(attribval); //print the value of the attribute name value 
		
		//To compare the value enter value with attribute value 
		if(email.equals(attribval))
		{
			System.out.println("Email Enterted Correctly");
		}
		else 
		{
			System.out.println("Email Not Enterted Correctly");
		}
		
		driver.quit();
	}

}
