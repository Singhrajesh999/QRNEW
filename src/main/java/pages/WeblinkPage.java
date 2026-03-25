package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

public class WeblinkPage extends BasePage {

	//***************LOCATORS**********************//		
	By weblinkdropDown=By.xpath("//span[@class='mat-option-text']");
	By arrowIcon=By.xpath("//mat-form-field//mat-select");
	By incrementVersionIcon=By.xpath("//span[@mattooltip='Increment Version']");
	By fileNameList=By.xpath("//span[@class='title']");
	By versionNoText=By.xpath("//td[@class='fileVersion']");



	//****************UNIT ACTIONS**********************//

	public void SelectWebLinkMenuValue(RemoteWebDriver driver,String text) {
		hardWait(2000);
		click(driver, arrowIcon);
		List<WebElement> allValues=getWebElements(driver, weblinkdropDown);
		waitForvisibilityOfAllElements(driver, allValues);
		hardWait(2000);
		for(WebElement value:allValues) {
			waitForElementVisibility(driver, value);
			if(value.getText().trim().equals(text)) {
				waitForElementClickability(driver, value);
				hardWait(1000);
				value.click();
				break;
			}
		}
	}
	

	public void incrementVersionOfWeblink(RemoteWebDriver driver,String expWebLinkName) {
		List<WebElement> allWeblinkList=getWebElements(driver, By.xpath("//table//tbody"));
		waitForvisibilityOfAllElements(driver, allWeblinkList);
		for(WebElement list:allWeblinkList) {
			if(list.findElement(By.xpath("//td[1]")).getText().trim().contains(expWebLinkName)) {
				list.findElement(By.xpath("//span[@mattooltip='Increment Version']")).click();
				break;	
			}		
		}
	}

	public String getVersionOfWebLink(RemoteWebDriver driver,String expWebLinkName) {
		String webLinkName=null;
		List<WebElement> allWeblinkList=getWebElements(driver, By.xpath("//table//tbody"));
		waitForvisibilityOfAllElements(driver, allWeblinkList);
		for(WebElement list:allWeblinkList) {
			if(list.findElement(By.xpath("//td[1]")).getText().trim().contains(expWebLinkName)) {
				webLinkName=getText(driver, versionNoText).trim();
				break;	
			}		
		}
		return webLinkName;
	}

}


