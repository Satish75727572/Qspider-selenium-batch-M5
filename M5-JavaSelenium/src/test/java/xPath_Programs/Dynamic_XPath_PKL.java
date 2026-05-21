package xPath_Programs;

import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Dynamic_XPath_PKL 
{

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.prokabaddi.com/standings");
		Thread.sleep(3000);
		
		Scanner sc= new Scanner(System.in);
		System.out.print("Enter Team Name = ");
		String TeamName = sc.nextLine();
		
		String Matches = driver.findElement(By.xpath("//div[.='"+TeamName+"']/../../..//div[contains(@class,'matches-play')]")).getText();
		String MatchesWon =  driver.findElement(By.xpath("//div[.='"+TeamName+"']/../../..//div[contains(@class,'matches-won')]")).getText();
		String MatchesLost = driver.findElement(By.xpath("//div[.='"+TeamName+"']/../../..//div[contains(@class,'matches-lost')]")).getText();
		String TotalPoints = driver.findElement(By.xpath("//div[.='"+TeamName+"']/../../..//div[contains(@class,'points')]")).getText();
		String ScoreDiff = driver.findElement(By.xpath("//div[.='"+TeamName+"']/../../..//div[contains(@class,'score-diff')]")).getText();
		String TeamPosition = driver.findElement(By.xpath("//div[.='"+TeamName+"']/../../..//div[contains(@class,'position 12')]")).getText();
		
		System.out.println();
		
		System.out.println("Team Name = "+TeamName);
		System.out.println("======================================");
		System.out.println("Total Matches Won = "+MatchesWon);
		System.out.println("Total Matches Lost = "+MatchesLost);
		
		System.out.println("Score Difference = "+ScoreDiff);
		System.out.println("Total Points = "+ScoreDiff);
		System.out.println("Team Posotion = "+TeamPosition);
		
		driver.quit();	
	}
}