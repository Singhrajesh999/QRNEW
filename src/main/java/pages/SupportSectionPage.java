package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.remote.RemoteWebDriver;

public class SupportSectionPage extends BasePage {

	//************LOCATORS**************//
	By supportfeedback=By.xpath("//span[text()='Support / Feedback']");
	By subjectField=By.xpath("//input[@formcontrolname='subject']");
	By commentField=By.xpath("//textarea[@formcontrolname='comment']");
	By sendBtn=By.xpath("//button[text()='Send']");
	By resetBtn=By.xpath("//button[@type='reset']");

	//***********UNIT ACTIONS*********//

	/**
	 * @param driver
	 */
	public void clickonfeedbackSuppot(RemoteWebDriver driver) {
		checkIfElementIsClickable(driver,supportfeedback);
		waitForElementVisibility(driver, supportfeedback);
		click(driver, supportfeedback);
	}

	/**
	 * @param driver
	 * @param subject
	 */
	public void enterSubject(RemoteWebDriver driver,String subject) {
		hardWait(2000);
		waitForElementVisibility(driver, subjectField);
		enterData(driver, subjectField, subject);
	}

	/**
	 * @param driver
	 * @param comment
	 */
	public void enterComment(RemoteWebDriver driver,String comment) {
		waitForElementVisibility(driver, commentField);
		enterData(driver, commentField, comment);
	}

	/**
	 * @param driver
	 */
	public void clickOnSendBtn(RemoteWebDriver driver) {
		checkIfElementIsClickable(driver, sendBtn);
		waitForElementVisibility(driver, sendBtn);
		click(driver, sendBtn);
	}

	/**
	 * @param driver
	 */
	public void clickOnResetBtn(RemoteWebDriver driver) {
		checkIfElementIsClickable(driver, sendBtn);
		waitForElementVisibility(driver, sendBtn);
		click(driver, resetBtn);
	}


	//***************BOOLEAN METHODS**************//

	public boolean IsValuePresentInSubjectField(RemoteWebDriver driver,String subjectValue) {
		waitForElementVisibility(driver, subjectField);
		return IsValuePopulatedInField(driver, subjectField, subjectValue);
	}

	public boolean IsValuePresentInCommentField(RemoteWebDriver driver,String commentValue) {
		waitForElementVisibility(driver, commentField);
		return IsValuePopulatedInField(driver, commentField, commentValue);
	}
}
