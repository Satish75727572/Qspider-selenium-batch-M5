package actionsClass_Methods;

import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyBordActions1 {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
						
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		WebElement loginLink = driver.findElement(By.xpath("//a[text()='Log in']"));
		Thread.sleep(2000);
		
		//Object of Actions Class
		Actions act = new Actions(driver);
		
//		act.keyDown(Keys.CONTROL).click(loginLink).perform();
//		act.pause(2000).keyUp(Keys.CONTROL).perform();
		
		//To press the CONTROL Key and Click on Login Link Using KeyDown(Two Parameters) Method
		act.keyDown(loginLink, Keys.CONTROL).click().perform();
		
		//To release the CONTROL Key and Click on Login Link Using KeyUp(Two Parameters) Method
		act.pause(2000).keyDown(Keys.CONTROL).perform();
		
		Set<String> alltabs = driver.getWindowHandles();
		
		//Store the Excepted of Login Page Title 
		String exceptedLogTitle = "Demo Web Shop. Login";
		
		for (String id : alltabs) 
		{
			driver.switchTo().window(id); //To Switch each window
			
			String actualTitle = driver.getTitle(); //To get the Title of Current Wed Page 
			
			//To compare the Actual Tile with Excepted Log Title, if Yes The BBreak the Loop
			//if(actualTitle.contains(". Login") //It also works
			if(actualTitle.equals(exceptedLogTitle))
			{
				break;
			}
		}
		
		
		WebElement emailTextBox = driver.findElement(By.id("Email"));
		
		WebElement passwordTextBox = driver.findElement(By.id("Password"));
		
		//To find 
		WebElement loginbutton = driver.findElement(By.xpath("//input[@value='Log in']"));
		
		//To Send Inputs in Email text Box using SendKess() of Actions Class
		act.moveToElement(emailTextBox).sendKeys("tanmaysawai@gmail.com").perform();
		Thread.sleep(2000);
		
		//To Send input in Password Text Box using SendKess() of Actions Class
		act.pause(2000).sendKeys(passwordTextBox, "LordShiva@1234567890").perform();
		
		//To enter Login Button using SendKess() of Actions Class
		act.sendKeys(loginbutton,Keys.ENTER).perform();
		Thread.sleep(3000);
	}

}
