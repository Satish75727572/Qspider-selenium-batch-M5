package assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameAssignment {

	public static void main(String[] args) throws InterruptedException 
	{
		 // To Launch Browser and Maximized the Window
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // To Navigate to URL
        driver.get("https://demo.automationtesting.in/Frames.html");

        // To Click on Single IFrame button
        driver.findElement(By.xpath("//a[contains(text(),'Single Iframe')]")).click();

        // To Switch to Single Frame
        WebElement singleFrame = driver.findElement(By.xpath("//iframe[@id='singleframe']"));
        driver.switchTo().frame(singleFrame);
        

        //To enter text
        WebElement textBox = driver.findElement(By.xpath("//input[@type='text']"));
        textBox.sendKeys("Tanmay");
        Thread.sleep(2000);
        
        // To Switch back to main page
        driver.switchTo().defaultContent();

        // To Click on Nested IFrame button
        driver.findElement(By.xpath("//a[contains(text(),'Iframe with in an Iframe')]")).click();
        
        // To Click on "Iframe with in an Iframe" button
        driver.findElement(By.linkText("Iframe with in an Iframe")).click();
        
        //To Handle Nested Frames
        driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@src='MultipleFrames.html']")));
        driver.switchTo().frame(driver.findElement(By.xpath("//h5[text()='Nested iFrames']/..//iframe[@src='SingleFrame.html']")));


        // To Enter text in inner frame text box
        WebElement innerTextBox = driver.findElement(By.xpath("//input[@type='text']"));
        innerTextBox.sendKeys("Sawai");
        
        // To Come back to outer frame
        driver.switchTo().parentFrame();
        	
        // To Fetch text from outer frame
        WebElement headerText = driver.findElement(By.xpath("//h5[text()='Nested iFrames']"));
        System.out.println("Outer Frame Text: " + headerText.getText());
        
        // Close browser
        //driver.quit();
	}

}
