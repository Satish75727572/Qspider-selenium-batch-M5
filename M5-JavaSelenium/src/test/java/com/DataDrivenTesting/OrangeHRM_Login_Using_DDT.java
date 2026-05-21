package com.DataDrivenTesting;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OrangeHRM_Login_Using_DDT {

	public static void main(String[] args) throws IOException, InterruptedException 
	{
		File f = new File("C:\\Users\\Hp\\OneDrive\\Desktop\\OrangeHRM.properties"); 
				
		FileInputStream fio = new FileInputStream(f);
				
		Properties prop = new Properties();
				
		prop.load(fio);
		
		String uname = prop.getProperty("UserName");
		String pass = prop.getProperty("Password");
		String url = prop.getProperty("Url");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		
		driver.get(url);
		
		driver.findElement(By.cssSelector("[name='username']")).sendKeys(uname);
		Thread.sleep(2000);
		
		driver.findElement(By.cssSelector("[name='password']")).sendKeys(pass,Keys.ENTER);
		Thread.sleep(2000);
		
	//	driver.quit();
		
		
	}

}
