package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.remote.RemoteWebDriver;

public class SignInWithGooglePage extends BasePage {

	//*************LOCATORS****************//

	By signInWithGoogleBtn = By.xpath("//button[@class='googleplus']");
	By googleSignInEmailField = By.xpath("//input[@type='email']");
	By emailNextBtn = By.cssSelector("div#identifierNext button");
	By PwdNextBtn=By.cssSelector("div#passwordNext button");
	By googleSignInPasswordField = By.xpath("//input[@type='password']");
	By googleTryAgainBtn=By.xpath("//div//span[text()='Try again']");

	//******************UNIT ACTIONS*************//

	public void clickOnSignInWithGoogleButton(RemoteWebDriver driver) {
		waitForElementVisibility(driver, signInWithGoogleBtn);
		click(driver, signInWithGoogleBtn);
	}

	public void enterEmailAddressInGoogle(RemoteWebDriver driver,String email) {
		waitForElementVisibility(driver, googleSignInEmailField);
		enterData(driver, googleSignInEmailField, email);
	}

	public void enterPasswordInGoogle(RemoteWebDriver driver,String password) {
		waitForElementVisibility(driver, googleSignInPasswordField);
		hardWait(3000);
		enterData(driver, googleSignInPasswordField, password);
	}

	public void clickOnEmailNextBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, emailNextBtn);
		click(driver, emailNextBtn);
	}

	public void clickOnPwdNextBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, PwdNextBtn);
		click(driver, PwdNextBtn);
	}

}
