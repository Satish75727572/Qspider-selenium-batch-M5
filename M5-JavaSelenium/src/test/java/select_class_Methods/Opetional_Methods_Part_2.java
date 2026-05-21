package select_class_Methods;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Opetional_Methods_Part_2 {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(3000);
		
		//To located the Drop Down
		WebElement animalDD = driver.findElement(By.id("animals")); 
		
		Select sel = new Select(animalDD);
		
		//To Verify the Drop down is Multi-select or Not
		if (sel.isMultiple()) {
			System.out.println("Animal Drop Down is Multi-Selet Drop Down");
		}
		else{
			System.out.println("Animal Drop Down is Not Multi-Selet Drop Down");
		}
		
		sel.selectByIndex(8); //To select "Rabit"
		Thread.sleep(1000);
		
		sel.selectByValue("fox"); //To select "FOX"
		Thread.sleep(1000);
		
		sel.selectByVisibleText("Deer"); //To select "Deer"
		Thread.sleep(1000);
		
		System.out.println("===================== First Seleted Options is ==================================");
		WebElement FSOptions = sel.getFirstSelectedOption(); //To fetch the First Selected option from Drop Down
		System.out.println("The First Selected Options is = " +FSOptions.getText()); //To print the First Selected option from Drop Down
		
		System.out.println();
		
		//
		System.out.println("===================== All Seleted Options Are : ==================================");
		List<WebElement> selectdOptions = sel.getAllSelectedOptions(); //To fetch all Selected option from Drop Down
		for (WebElement option : selectdOptions) {
			System.out.println(option.getText()); //To print all Selected option from Drop Down
			Thread.sleep(500);
		}
		
		System.out.println();
		
		List<WebElement> allOptions = sel.getOptions(); //To fetch all options from Drop Down
		System.out.println("===================== All Options Preaent in Drop Down Are : ==================================");
		for (WebElement op1 : allOptions) {
			System.out.println(op1.getText()); //To Print all options from Drop Down
			Thread.sleep(500);
		}
		
		System.out.println();
		allOptions.removeAll(selectdOptions); //To fetch all Un-seleted option from Drop Down
		System.out.println("===================== Un-Seleted Options Are :  ==================================");
		for (WebElement uncSeletOp : allOptions) {
			System.out.println(uncSeletOp.getText()); //To Print all Un-seleted option from Drop Down
			Thread.sleep(500);
		}
		
		driver.quit();
	}
}