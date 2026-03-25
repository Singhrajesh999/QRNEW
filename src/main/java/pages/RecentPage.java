package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

public class RecentPage extends BasePage {
	
	//*****************LOCATORS***************//
	
	By renameTxtBox = By.xpath("//div//input[@placeholder='Enter new name']");
	By tickMarkIcon = By.xpath("//mat-icon[contains(@class,'p-sucess')]");
	By OkBtn = By.xpath("//button[contains(@class,'ant-btn ant-btn') and text()='OK']");
	By renamedMsg = By.xpath("//div[contains(@class,'ant-notification-notice-description')]");
	By addedToStarredMsg = By.xpath("//div[text()='Document added to starred.']");
	By firstElementOfTable = By.xpath("//tbody//td[1]");
	By OkButton = By.xpath("//span[text()='Ok']");
	


	//***********UNIT ACTIONS************//
	
	public String enterNewValueInRenameTextBox(RemoteWebDriver driver) {
		click(driver, renameTxtBox);
		String value = getValueFromAttribute(driver, renameTxtBox, "value");
		String newValue = "test" + value;
		enterData(driver, renameTxtBox, newValue);
		return newValue;
	}
	
	public void clickOnOkButtonFromRenameTextBox(RemoteWebDriver driver) {
		click(driver, OkBtn);
	}
	
	public void waitForFileRenamedToastMsg(RemoteWebDriver driver) {
		waitForElementVisibility(driver, renamedMsg);
		hardWait(1000);
	}
	
	public void waitForAddToStarredToastMsg(RemoteWebDriver driver) {
		waitForElementVisibility(driver, addedToStarredMsg);
		hardWait(1000);
	}
	
	public void waitForFirstElementOfTable(RemoteWebDriver driver) {
//		waitForElementVisibility(driver, firstElementOfTable);
		hardWait(3000);
	}
	
	public void clickOnOkBtnFromDeletionPopUp(RemoteWebDriver driver) {
		hardWait(1000);
		click(driver, OkBtn);
	}
	
	//*****************GET METHODS************//
	
	public int getTickMarkIconSize(RemoteWebDriver driver) {
		waitForElementVisibility(driver, tickMarkIcon);	
		hardWait(1000);
		List<WebElement> elements = getWebElements(driver, tickMarkIcon);	
		int size = elements.size();
		if(size == 0) {
			waitForElementVisibility(driver, tickMarkIcon);
			size = elements.size();
		}		
		return size;		
	}

}
