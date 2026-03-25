package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

public class MyProfilePage extends BasePage {

	//*****************LOCATORS*****************//

	By userNameField=By.xpath("//input[@formcontrolname='changeName']");
	By emailIdText=By.xpath("//p[@class='ng-star-inserted']/span");
	By updateBtn=By.xpath("//div[@class='mt-2 ng-star-inserted']/button[@type='submit']");
	By newPasswordField=By.xpath("//input[@formcontrolname='newpassControl']");
	By confirmPasswordField=By.xpath("//input[@formcontrolname='confirmpassControl']");
	By invalidPwdLengthTxt=By.xpath("//div[text()=' Password must be at least 6 characters long. ']");
	By invalidPwdtxt=By.xpath("//div[text()=' Passwords do not match ']");
	By pwdChangedTxt=By.cssSelector("div.swal2-content");
	By okbtn=By.cssSelector("button.swal2-confirm");
	//	By emailCheckBox=By.xpath("//div[@class='mat-checkbox-frame']/../..");
	By emailCheckBox=By.xpath("//mat-checkbox[@formcontrolname='emailNotification']//label");
	By noNewProofCheckBox=By.xpath("//mat-checkbox[@formcontrolname='noNewProofTab']//label");
	By newTabProofCheckBox=By.xpath("//mat-checkbox[@formcontrolname='proofInNewTab']//label");
	By profileImage=By.xpath("//span[@class='account-info']");
	By profileSubMenu=By.xpath("//ul//li//a");
	By EditBtn=By.xpath("//p/i[contains(@class,'fe fe-edit')]");
	By currentPasswordField=By.xpath("//input[@formcontrolname='currentpassControl']");
	By SaveBtn=By.xpath("//button[@type='submit']");
	By billBoxHeadText=By.xpath("//h3[text()='Billing Address ']");
	By billBoxEditBtn=By.xpath("//div[@class='ant-card-body']//i");
	By billBoxDialogue=By.xpath("//textarea[@name='billingAdd']");
	By billBoxAlertMsg=By.xpath("//div[text()=' Address must be at least 20 characters long. ']");

	//*****************UNIT ACTIONS*************//

	public void enterUserName(RemoteWebDriver driver,String userName) {
		waitForElementVisibility(driver, userNameField);
		enterData(driver, userNameField, userName);
	}

	public void clickOnUpdateBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, updateBtn);
		click(driver, updateBtn);
	}
	
	public void clickOnSaveBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, SaveBtn);
		click(driver, SaveBtn);
	}

	public void clickOnNoNewTabCheckBox(RemoteWebDriver driver) {
		hardWait(2000);
		waitForElementVisibility(driver, noNewProofCheckBox);
		if(getWebElement(driver, noNewProofCheckBox).findElement(By.xpath("div/input")).getAttribute("aria-checked").equals("false"))
			click(driver, noNewProofCheckBox);
	}

	public void clickOnNewTabCheckbox(RemoteWebDriver driver) {
		hardWait(2000);
		waitForElementVisibility(driver, newTabProofCheckBox);
		if(getWebElement(driver, newTabProofCheckBox).findElement(By.xpath("div/input")).getAttribute("aria-checked").equals("false"))
			click(driver, newTabProofCheckBox);
	}

	/**
	 * @param driver
	 * @param newPassword
	 */
	public void enterNewPassword(RemoteWebDriver driver,String newPassword) {
		waitForElementVisibility(driver, newPasswordField);
		enterData(driver, newPasswordField, newPassword);
	}

	/**
	 * @param driver
	 * @param cPassword
	 */
	public void enterConfirmPassword(RemoteWebDriver driver,String cPassword) {
		waitForElementVisibility(driver, confirmPasswordField);
		enterData(driver, confirmPasswordField, cPassword);
	}

	/**
	 * @param driver
	 */
	public void clickOnOkBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, okbtn);
		click(driver, okbtn);
	}
	
	public void clickOnEditBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, EditBtn);
		click(driver, EditBtn);
	}
	
	
	/**Used for clicking on Profile Menu
	 * @param driver
	 * @param text
	 */
	public void SelectProfileSubMenuValue(RemoteWebDriver driver,String text) {
		hardWait(1000);
		waitForElementVisibility(driver, profileImage);
		click(driver, profileImage);
		List<WebElement> allValues=getWebElements(driver, profileSubMenu);
		waitForvisibilityOfAllElements(driver, allValues);
		for(WebElement value:allValues) {
			waitForElementVisibility(driver, value);
			if(value.getText().trim().equals(text)) {
				waitForElementClickability(driver, value);
				value.click();
				hardWait(2000);
				break;
			}
		}
	}

	public void clickMyProfile(RemoteWebDriver driver,String text) {
		hardWait(1000);
		List<WebElement> allValues=getWebElements(driver, profileSubMenu);
		waitForvisibilityOfAllElements(driver, allValues);
		for(WebElement value:allValues) {
			waitForElementVisibility(driver, value);
			if(value.getText().trim().equals(text)) {
				waitForElementClickability(driver, value);
				value.click();
				hardWait(2000);
				break;
			}
		}
	}


	//************GET METHODS***************//



	/**
	 * @param driver
	 * @return
	 */
	public String getEmailID(RemoteWebDriver driver) {
		waitForElementVisibility(driver, emailIdText);
		hardWait(1000);
		return getText(driver, emailIdText);
	}

	/**
	 * @param driver
	 * @return
	 */
	public String getInvalidPwdLengthMsg(RemoteWebDriver driver) {
		return getText(driver, invalidPwdLengthTxt);
	}
	
	public String getInvalidPwdMsg(RemoteWebDriver driver) {
		return getText(driver, invalidPwdtxt);
	}

	/**
	 * @param driver
	 * @return
	 */
	public String getPwdChangedMsg(RemoteWebDriver driver) {
		return getText(driver, pwdChangedTxt);
	}

	public String IsCheckBoxChecked(RemoteWebDriver driver) throws InterruptedException {
		String status=getWebElement(driver,emailCheckBox).findElement(By.xpath("div/input")).getAttribute("aria-checked");
		return status;
	}

	public void enterCurrentPassword(RemoteWebDriver driver, String loginpassword) {
		waitForElementVisibility(driver, currentPasswordField);
		enterData(driver, currentPasswordField, loginpassword);	
		
	}

	public String getBillingBoxHeading(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, pageLoader,20);
		hardWait(2000);
		return getText(driver, billBoxHeadText);
	}
	
	public void clickOnBillBoxEditBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, billBoxEditBtn);
		click(driver, billBoxEditBtn);
	}

	public void clickOnBillDialogueBox(RemoteWebDriver driver) {
		waitForElementVisibility(driver, billBoxDialogue);
		click(driver, billBoxDialogue);
	}
	
	public void enterbillingAdress(RemoteWebDriver driver,String billingAddress) {
		waitForElementVisibility(driver, billBoxDialogue);
		enterData(driver, billBoxDialogue, billingAddress);
	}
	
	public String getInvalidAddressMsg(RemoteWebDriver driver) {
		return getText(driver, billBoxAlertMsg);
	}
	
	
}
