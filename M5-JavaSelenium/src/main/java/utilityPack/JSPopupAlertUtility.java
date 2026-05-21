package utilityPack;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;

public class JSPopupAlertUtility {
	public void acceptAlert(WebDriver driver) {
	    Alert ac = driver.switchTo().alert();
	    ac.accept();
	}
	
	public void dismissAlert(WebDriver driver) {
	    Alert ds = driver.switchTo().alert();
	    ds.dismiss();
	}
	
	public String getAlertText(WebDriver driver) {
	    return driver.switchTo().alert().getText();
	}
	
	public void sendTextToAlert(WebDriver driver, String text) {
	    Alert ST = driver.switchTo().alert();
	    ST.sendKeys(text);
	}


}
