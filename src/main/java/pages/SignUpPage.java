package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.remote.RemoteWebDriver;


public class SignUpPage extends BasePage {
	
	
	//*****************LOCATORS************************//
	
	By headerLoginBtn=By.xpath("//button//strong[text()='Log In']");
	By signUpLink=By.className("signup-link");
	By userNameField=By.xpath("//input[@formcontrolname='userName']");
	By userEmailField=By.xpath("//input[@formcontrolname='userEmail']");
	By userPasswordField=By.xpath("//input[@formcontrolname='userPassword']");
	By userCPasswordField=By.xpath("//input[@formcontrolname='confirmPassword']");
	By captchaCheckBox=By.xpath("//span[contains(@class,'recaptcha-checkbox')]");
	By SubmitBtn=By.xpath("//button[@type='submit']");
	By invalidErrorTxt=By.xpath("//div[contains(@class,'alert')]");
	
	

	
	
	//*******************UNIT ACTIONS*********************//
	
	
	
	/**
	 * @param driver
	 */
	public void ClickOnSignUpLink(RemoteWebDriver driver) {
		waitForElementVisibility(driver, signUpLink);
		click(driver, signUpLink);
	}
	
	
	
	/**
	 * @param driver
	 * @param userName Used As User Input
	 */
	public void enterUserName(RemoteWebDriver driver,String userName) {
		waitForElementVisibility(driver, userNameField);
		enterData(driver, userNameField, userName);
	}
	
	/**
	 * @param driver
	 * @param userEmail
	 */
	public void enterUserEmail(RemoteWebDriver driver,String userEmail) {
		enterData(driver, userEmailField, userEmail);
	}
	
	/**
	 * @param driver
	 * @param password
	 */
	public void enterPassword(RemoteWebDriver driver,String password) {
		enterData(driver, userPasswordField, password);
	}
	
	/**
	 * @param driver
	 * @param cPassword
	 */
	public void enterCPassword(RemoteWebDriver driver,String cPassword) {
		enterData(driver, userCPasswordField, cPassword);
	}
	
	/**
	 * @param driver
	 */
	public void ClickOnCaptchaCheckBox(RemoteWebDriver driver) {
		click(driver, captchaCheckBox);
	}
	
	/**
	 * @param driver
	 */
	public void ClickOnSubmitBtn(RemoteWebDriver driver) {
		click(driver, SubmitBtn);
	}
	
	/**
	 * @param driver
	 */
	public void ClickOnHeaderLoginBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, headerLoginBtn);
		click(driver, headerLoginBtn);
	}
	
//	/** Used for switching browser Window
//	 * @param driver
//	 * @param index
//	 */ 
//	public void SwitchtoAnotherWindow(RemoteWebDriver driver,int index) {
//		switchWindows(driver, index);
//	}
	
	
	//************GET METHODS******************//
	
	public String getInvalidPasswordErrorMsg(RemoteWebDriver driver) {
		return getText(driver, invalidErrorTxt);
		
	}

}
