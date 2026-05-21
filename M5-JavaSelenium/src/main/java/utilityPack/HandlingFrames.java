package utilityPack;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HandlingFrames {
	public void switchToFrameUsingIndex(WebDriver driver, int index) {
	    driver.switchTo().frame(index);
	}
	
	public void switchToFrameUsingNameOrId(WebDriver driver, String nameOrId) {
	    driver.switchTo().frame(nameOrId);
	}
	
	public void switchToFrameUsingFrameElement(WebDriver driver, WebElement frameElement) {
	    driver.switchTo().frame(frameElement);
	}
	
	public void switchToDefault(WebDriver driver) {
	    driver.switchTo().defaultContent();
	}
	
	public void switchToParent(WebDriver driver) {
	    driver.switchTo().parentFrame();
	}
	

}
