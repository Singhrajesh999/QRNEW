package pages;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

public class LoginPage extends BasePage {

	By SignInPageTxtElement=By.xpath("//div[text()='Sign In']");
	By logoElement=By.className("logo");
	By invalidEmailTxtElement=By.xpath("//div[contains(@class,'helpMotion')]");
	By alertMsgTxt=By.xpath("//div//span[contains(@class,'ant-alert-message')]");
	By userEmailField=By.xpath("//input[@formcontrolname='email']");
	By userPasswordField=By.xpath("//input[@id='loginPassword']");
	By loginBtn=By.xpath("//button//strong[contains(text(),'Log In')]");
	By listView=By.xpath("//i[contains(@class,'fe-list')]");
	By gridView=By.xpath("//i[contains(@class,'fe-grid')]");
	By gotItBtn=By.xpath("//span[@class='add-new']");
	By toastMsg=By.xpath("//div[contains(@class,'ant-notification-notice-description')]");

	//******************UNIT ACTIONS*******************//

	/**
	 * @param driver
	 * @param userEmail
	 */
	public void enterUserEmail(RemoteWebDriver driver,String userEmail) {
//		waitForElementVisibility(driver, userEmailField);
		enterData(driver, userEmailField, userEmail);
	}

	public void clickChangeToListView(RemoteWebDriver driver) {
		hardWait(1000);
		if(getWebElements(driver, listView).size()>0) {
			if(checkIfElementIsClickable(driver, listView,5)) {
				click(driver, listView);
			}
		}
	}

	public void loginIntoApp(RemoteWebDriver driver,String userEmail,String password) {
		enterUserEmail(driver, userEmail);
		enterPassword(driver, password);
		ClickOnSubmitBtn(driver);
		closeNotificationPopup(driver);
		hardWait(3000);
		clickChangeToListView(driver);
	}

	public void closeNotificationPopup(RemoteWebDriver driver) {	
		hardWait(2000);
		if(getWebElements(driver,gotItBtn).size()>0) {
			if(checkIfElementIsClickable(driver,gotItBtn,5)) {
				click(driver,gotItBtn);
			}
		}
	}

	/**
	 * @param driver
	 * @param password
	 */
	public void enterPassword(RemoteWebDriver driver,String password) {
		waitForElementVisibility(driver, userPasswordField);
		hardWait(1000);
		enterData(driver, userPasswordField, password);
	}


	/**
	 * @param driver
	 */
	public void ClickOnSubmitBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, loginBtn);
		waitForElementClickability(driver,loginBtn);
		click(driver, loginBtn);
	}

	//*********************GET METHODS*****************************//

	/**
	 * @param driver
	 * @return
	 */
	public String getFormHeading(RemoteWebDriver driver) {
		waitForElementVisibility(driver, SignInPageTxtElement);
		return getText(driver, SignInPageTxtElement);
	}

	public String getValidationMsg(RemoteWebDriver driver) {
		waitForElementVisibility(driver, invalidEmailTxtElement);
		return getText(driver, invalidEmailTxtElement);

	}

	public String getAlertErrorMsg(RemoteWebDriver driver) {
		waitForElementVisibility(driver, alertMsgTxt);
		return getText(driver, alertMsgTxt);
	}

	public List<String> getAllFieldsErrorMsgs(RemoteWebDriver driver) {
		List<WebElement> allMessages = getWebElements(driver,invalidEmailTxtElement);
		ArrayList<String> options = new ArrayList<String>();
		for(WebElement messages :allMessages) {
			String text = getTextElement(driver, messages);
			options.add(text);
		}
		return options;
	}

	//***********************BOOLEAN METHODS***************************//

	/**Used For Verifying Logo is Displayed.
	 * @param driver
	 * @return
	 */
	public boolean IsLogoDisplayed(RemoteWebDriver driver)
	{
		waitForElementVisibility(driver, logoElement);
		return isElementPresent(driver, logoElement);
	}



}
