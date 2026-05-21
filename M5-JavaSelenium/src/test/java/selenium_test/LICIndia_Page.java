package selenium_test;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LICIndia_Page 
{
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		driver.get("https://licindia.in/web/guest/home");
		
		driver.findElement(By.id("closePopupBtn")).click();
		
		WebElement languageDD = driver.findElement(By.xpath("//select[@class='form-control']"));
		
		Select sel = new Select(languageDD);
		
		sel.selectByIndex(0); 

        wait.until(ExpectedConditions.alertIsPresent());

        Alert simpleAlt = driver.switchTo().alert();

        String messageOnAltpopup = simpleAlt.getText();
        System.out.println("Message on Popup Is ===> " + messageOnAltpopup);

        simpleAlt.accept();		
	}
}