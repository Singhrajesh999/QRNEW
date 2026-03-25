package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.remote.RemoteWebDriver;

public class TrashSectionPage extends BasePage{


	//************LOCATORS******************//

	By emptyBtn=By.xpath("//span[@class='mobile-view-icon-container']//button");
	By yesbtn=By.xpath("//div[contains(@class,'ant-modal-content')]//button[text()='OK']");
	By notrashMsg=By.xpath("//p[text()='There are no files or folders to permanently delete']");
	By sideBarEmptyBtn=By.xpath("//li//span//button[contains(text(),' Empty ')]");

	//****************UNIT ACTIONS*************//

	/**
	 * @param driver
	 */
	public void clickOnEmptyBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, emptyBtn);
		click(driver, emptyBtn);
	}

	/**
	 * @param driver
	 */
	public void clickOnYesBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, yesbtn);
		click(driver, yesbtn);
	}
	

	public void emptyTrashSection(RemoteWebDriver driver) {
		Boolean status= checkIfElementIsClickable(driver,sideBarEmptyBtn);
		System.out.println("Button is not clickable"+status);
		if(status==true) {
			click(driver, sideBarEmptyBtn);
			waitForElementVisibility(driver, yesbtn);
			click(driver, yesbtn);
			hardWait(2000);
		}
//		else{
//			pageRefresh(driver);
//			click(driver, sideBarEmptyBtn);
//			waitForElementVisibility(driver, yesbtn);
//			click(driver, yesbtn);
//			hardWait(2000);
//		}
	}


	public String getNoTrashFileMsg(RemoteWebDriver driver) {
		waitForElementVisibility(driver,notrashMsg);
		hardWait(2000);
		return getText(driver, notrashMsg);
	}

}
