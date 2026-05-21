package webdriver_methods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Manage_Window_Maximize_Minimize_FullScreen {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Launch the Web browse
		//window() return type is window <I>
		WebDriver driver = new  ChromeDriver();
		driver.manage().window().maximize(); //Method Chaining Concept.  
		
		//Navigate to google application
		driver.get("https://www.google.com");
		
		//Maximize the Browser window
		driver.manage().window().maximize();
		
		//Minimize the window
		driver.manage().window().minimize();
		
		//FullScren of the Window Screen
		driver.manage().window().maximize();
		driver.manage().window().fullscreen();
	}

}