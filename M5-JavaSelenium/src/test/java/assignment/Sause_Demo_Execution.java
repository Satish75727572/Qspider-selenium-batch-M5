package assignment;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Sause_Demo_Execution {

	public static void main(String[] args) throws InterruptedException 
	{
		 //To Launch Browser in in-cognito mode and maximized the Window
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--incognito");
		WebDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        //To Navigate to SauceDemo
        driver.get("https://www.saucedemo.com/");

        //To Login with Valid Credentials
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce",Keys.ENTER);
        Thread.sleep(2000);

        //To Locate Facebook icon
        WebElement facebookicon = driver.findElement(By.xpath("//a[text()='Facebook']"));
        Thread.sleep(4000);
        
        //To Scroll to "Facebook" icon element
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(false);", facebookicon);
        Thread.sleep(2000);

        //To Click Facebook icon
        facebookicon.click();

        //To Get all window IDs
        Set<String> allWin = driver.getWindowHandles();

        //To Get Current Window ID
        String parentWindow = driver.getWindowHandle();

        for (String win : allWin) 
        {
            if (!win.equals(parentWindow)) 
            {
                driver.switchTo().window(win);
                Thread.sleep(5000);
                driver.close();
            }
        }
        //To Switch back to parent window
        driver.switchTo().window(parentWindow);
        Thread.sleep(2000);

        // TO Logout form Sause_Demo Account 
        driver.findElement(By.id("react-burger-menu-btn")).click();
        Thread.sleep(2000);

        driver.findElement(By.id("logout_sidebar_link")).click();
        
        //To CLose the WIndow
        driver.quit();
	}
}