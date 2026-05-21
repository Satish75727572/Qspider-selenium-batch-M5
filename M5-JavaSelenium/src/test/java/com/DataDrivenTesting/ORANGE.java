package com.DataDrivenTesting;
import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
	public class ORANGE {

	    public static void main(String[] args) throws Exception {

	        // Load properties file (use relative path)
	        FileInputStream fis = new FileInputStream("C:\\Users\\Hp\\OneDrive\\Desktop\\OrangeHRM.properties");

	        Properties prop = new Properties();
	        prop.load(fis);

	        String uname = prop.getProperty("UserName");
	        String pass = prop.getProperty("Password");
	        String url = prop.getProperty("Url");

	        fis.close(); // ✅ Close resource

	        // Launch browser
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        // Apply implicit wait (optional, keep minimal)
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

	        // Open URL
	        driver.get(url);

	        // Explicit wait
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	        // Wait and enter username
	        WebElement username = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[name='username']"))
	        );
	        username.sendKeys(uname);

	        // Wait and enter password
	        WebElement password = wait.until(
	                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[name='password']"))
	        );
	        password.sendKeys(pass);

	        // Click login button (better than ENTER)
	        WebElement loginBtn = wait.until(
	                ExpectedConditions.elementToBeClickable(By.cssSelector("button[type='submit']"))
	        );
	        loginBtn.click();

	        // Optional: wait for dashboard
	        wait.until(ExpectedConditions.urlContains("dashboard"));

	        // Close browser
	        driver.quit();
	    }	    
}
