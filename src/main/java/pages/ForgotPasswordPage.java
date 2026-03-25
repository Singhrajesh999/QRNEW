package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.remote.RemoteWebDriver;

public class ForgotPasswordPage extends BasePage {


	//******************LOCATORS********************//

	By forgotPasswordLink=By.xpath("//a[text()=' Forgot password? ']");
	By EmailField=By.xpath("//input[@formcontrolname='userEmail']");
	By sendBtn=By.xpath("//button[@type='submit']");
	By forgotlinkSentMsg=By.xpath("//div[contains(@class,'alert')]");
	By alertMsg=By.xpath("//span[contains(@class,'alert-message')]");
	By newPwdField=By.xpath("//input[@formcontrolname='userPassword']");	
	By newCPwdField=By.xpath("//input[@formcontrolname='confirmPassword']");
	By backToLoginBtn=By.xpath("//div[contains(@class,'alert')]/following::button");
	By pageHeadingTxt=By.xpath("//p[contains(@class,'heading')]");
	By validationTxtElement=By.xpath("//span[contains(@class,'help')]");
	//span[contains(@class,'help-block')]


	//********************UNIT ACTIONS*************************//

	/**
	 * @param driver
	 * @param email
	 */
	public void enterEmail(RemoteWebDriver driver,String email) {
		waitForElementVisibility(driver, EmailField);
		enterData(driver, EmailField, email);
	}

	/**
	 * @param driver
	 * @param newPwd
	 */
	public void enterNewPwd(RemoteWebDriver driver,String newPwd) {
		waitForElementVisibility(driver, newPwdField);
		enterData(driver, newPwdField, newPwd);
	}

	/**
	 * @param driver
	 * @param cPwd
	 */
	public void enterConfirmPwd(RemoteWebDriver driver,String cPwd) {
		waitForElementVisibility(driver, newCPwdField);
		enterData(driver, newCPwdField, cPwd);
	}


	/**
	 * @param driver
	 */
	public void clickOnSendBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, sendBtn);
		click(driver, sendBtn);
	}

	/**
	 * @param driver
	 */
	public void clickOnBackToLoginBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, backToLoginBtn);
		click(driver, backToLoginBtn);
	}

	/**
	 * @param driver
	 */
	public void clickOnForgotPwdLink(RemoteWebDriver driver) {
		waitForElementVisibility(driver, forgotPasswordLink);
		click(driver, forgotPasswordLink);
	}
	
	


	//***********************GET METHODS******************//

	public String getResetPwdLinkSentMsg(RemoteWebDriver driver) {
		waitForElementVisibility(driver, forgotlinkSentMsg);
		return getText(driver, forgotlinkSentMsg).split("address")[0].trim();
	}

	public String getPwdSuccesfullyChangedMsg(RemoteWebDriver driver) {
		waitForElementVisibility(driver, forgotlinkSentMsg);
		return getText(driver, forgotlinkSentMsg);
	}
	
	public String getValidationMsg(RemoteWebDriver driver) {
		waitForElementVisibility(driver, validationTxtElement);
		return getText(driver, validationTxtElement);
	}
	
	public String getAlertMsg(RemoteWebDriver driver) {
		waitForElementVisibility(driver, alertMsg);
		return getText(driver, alertMsg);
	}
	
	
	/**
	 * @param driver
	 * @return
	 */
	public String getFormHeading(RemoteWebDriver driver) {
		waitForElementVisibility(driver, pageHeadingTxt);
		return getText(driver, pageHeadingTxt);
	}
	

}
