package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.remote.RemoteWebDriver;

public class UpgradeStoragePage extends BasePage {

	//*************LOCATORS**********//
	
	By upgradeStorageLink=By.cssSelector("div.storage a");
	By upgradeStorageCheckBox=By.cssSelector("div.mat-radio-container");
	By buyNowBtn=By.xpath("//span[text()='Buy Now']");
	By cancelBtn=By.xpath("//span[text()='Cancel']");
	By upgradeStoragePageText=By.xpath("//div[@id='show-result']//following::div[1]");
	
	
	//*******************UNIT ACTIONS********************//
	
	/**
	 * @param driver
	 */
	public void clickOnUpgradeStorageLink(RemoteWebDriver driver) {
		waitForElementVisibility(driver, upgradeStorageLink);
		click(driver, upgradeStorageLink);
	}
	

	/**
	 * @param driver
	 */
	public void clickOnUpgradeStorageCheckBox(RemoteWebDriver driver) {
		waitForElementVisibility(driver, upgradeStorageCheckBox);
		click(driver, upgradeStorageCheckBox);
	}
	

	/**
	 * @param driver
	 */
	public void clickOnBuyNowBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, buyNowBtn);
		waitForElementClickability(driver, buyNowBtn);
		click(driver, buyNowBtn);
	}
	
	
	/**
	 * @param driver
	 */
	public void clickOnCancelBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, cancelBtn);
		waitForElementClickability(driver, cancelBtn);
		click(driver, cancelBtn);
	}
	
	//***************GET METHODS**************//
	
	public String getPageText(RemoteWebDriver driver) {
		waitForElementVisibility(driver, upgradeStoragePageText);
		return  getText(driver, upgradeStoragePageText);
	}
	
}
