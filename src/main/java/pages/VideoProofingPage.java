package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

public class VideoProofingPage extends BasePage {

	//***************LOCATORS*************//	
	By downloadBtn=By.xpath("//button[contains(@class,'download-btn')]");
	By approveBtn=By.xpath("//button[contains(@class,'approve-btn')]");
	By reworkBtn=By.xpath("//button[contains(@class,'rework-btn')]");
	By startReviewingBtn=By.xpath("//mat-dialog-container//button[text()='Start Reviewing']");
	By loaderElement=By.cssSelector("div.loading-text");	
	By stickNoteIcon=By.id("annoStickyIcon");
	By rectangleCommentIcon=By.id("annoRectIcon");
	By freeHandIcon=By.id("annoFreehandIcon");
	By arrowIcon=By.id("annoFreehandIcon");
	By strikethruIcon=By.id("annoStrikethruIcon");
	By HighlightTextIcon=By.id("annoHighlightIcon");
	By yesBtn=By.xpath("//mat-dialog-container//button[text()='Yes']");
	By nameField=By.xpath("//mat-dialog-container//input");
	By flashMsg=By.xpath("//notifier-notification");
	By logoImage=By.xpath("//a[contains(@class,'custom-logo')]");
	By docNameTxt=By.xpath("//span[@class='docName']");
	By screenModeSlider=By.xpath("(//span[contains(@class,'slider round')])[last()]");
	By languageDropdown=By.xpath("(//a[contains(@class,'dropdown-toggle')])[last()]");
	By loginAlertBox=By.xpath("(//div[contains(@class,'modal-dialog')])[last()]");
	By loginAlertBoxBodyTxt=By.xpath("(//div[contains(@class,'modal-body')])[last()]");
	By proofingLoader=By.xpath("//mat-progress-spinner");
	By loginAlertBoxOKBtn=By.xpath("//qr-check-login-dialog//button");

	public void enterAnonymousName(RemoteWebDriver driver,String name) {
		waitForElementInVisibility(driver, loaderElement,10);
		waitForElementVisibility(driver, nameField);
		hardWait(4000);
		enterData(driver, nameField, name);
	}


	/**
	 * @param driver
	 */
	public void clickOnDownloadBtn(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, loaderElement,10);
		waitForElementClickability(driver, downloadBtn);
		waitForElementVisibility(driver, downloadBtn);
		hardWait(4000);
		click(driver, downloadBtn);
	}

	/**
	 * @param driver
	 */
	public void clickOnStartReviewingBtn(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, loaderElement,10);
		waitForElementVisibility(driver, startReviewingBtn);
		hardWait(3000);
		click(driver, startReviewingBtn);
	}

	public void selectValueFromDownloadDropDown(RemoteWebDriver driver,String expValue) {
		waitForElementInVisibility(driver, loaderElement,10);
		click(driver, downloadBtn);
		hardWait(2000);
		List<WebElement> ele=getWebElements(driver, By.xpath("//div[@class='dropdown-menu show']//a"));
		for(WebElement e:ele) {
			if(e.getText().trim().equals(expValue)) {
				e.click();
				hardWait(4000);
			}
		}
	}

	/**
	 * @param driver
	 */
	public void clickOnApproveBtn(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, loaderElement,10);
		waitForElementClickability(driver, approveBtn);
		waitForElementVisibility(driver, approveBtn);
		hardWait(4000);
		click(driver, approveBtn);
	}


	/**
	 * @param driver
	 */
	public void clickOnReworkBtn(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, loaderElement,10);
		waitForElementClickability(driver, reworkBtn);
		waitForElementVisibility(driver, reworkBtn);
		click(driver, reworkBtn);
	}

	/**
	 * @param driver
	 */
	public void clickOnYesBtn(RemoteWebDriver driver) {
		waitForElementClickability(driver, yesBtn);
		waitForElementVisibility(driver, yesBtn);
		click(driver, yesBtn);
	}

	/**
	 * @param driver
	 */
	public void clickOnAlertBoxOKBtn(RemoteWebDriver driver) {
		waitForElementClickability(driver, loginAlertBoxOKBtn);
		waitForElementVisibility(driver, loginAlertBoxOKBtn);
		click(driver, loginAlertBoxOKBtn);
	}



	//********************* Boolean Methods************************//


	public boolean IsStickyNoteIconDisplayed(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, loaderElement,10);
		//hardWait(3000);
		boolean result= checkIfElementIsClickable(driver, stickNoteIcon,5);
		return result;
	}

	public boolean IsCommentIconDisplayed(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, loaderElement,10);
//		hardWait(3000);
		boolean result= checkIfElementIsClickable(driver, rectangleCommentIcon,5);
		return result;
	}

	public boolean IsDownloadBtnDisplayed(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, loaderElement,10);
		hardWait(2000);
		boolean result= checkIfElementIsClickable(driver, downloadBtn,5);
		return result;
	}

	public boolean IsFreeHandToolDisplayed(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, loaderElement,10);
		hardWait(1000);
		boolean result= checkIfElementIsClickable(driver, freeHandIcon,5);
		return result;
	}

	public boolean IsArrowIconDisplayed(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, loaderElement,10);
		hardWait(1000);
		boolean result= checkIfElementIsClickable(driver, arrowIcon,5);
		return result;
	}

	public boolean IsStrikeThruIconDisplayed(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, loaderElement,10);
		hardWait(1000);
		boolean result= checkIfElementIsClickable(driver, strikethruIcon,5);
		return result;
	}

	public boolean IsHighLightTextIconDisplayed(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, loaderElement,10);
		hardWait(3000);
		boolean result= checkIfElementIsClickable(driver, HighlightTextIcon,5);
		return result;
	}

	public boolean IsStartRevieweingBtnDisplayed(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, loaderElement,10);
		hardWait(3000);
		boolean result= checkIfElementIsClickable(driver, startReviewingBtn,5);
		return result;
	}

	public boolean IsLogoDisplayed(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, loaderElement,10);
		hardWait(3000);
		boolean result= checkIfElementIsClickable(driver, logoImage,5);
		return result;
	}

	public boolean IsScreenModeSliderDisplayed(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, loaderElement,10);
		hardWait(2000);
		boolean result= checkIfElementIsClickable(driver, screenModeSlider,5);
		return result;
	}

	public boolean IsLanguageDropdownDisplayed(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, loaderElement,10);
		hardWait(1000);
		boolean result= checkIfElementIsClickable(driver, languageDropdown,5);
		return result;
	}

	public boolean IsLoginAlertBoxDisplayed(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, loaderElement,10);
		boolean result= checkIfElementIsClickable(driver, loginAlertBox,5);
		return result;
	}

	public boolean IsProofingLoaderDisplayed(RemoteWebDriver driver) {
		WebElement ele=getWebElement(driver, proofingLoader);
		boolean result= checkIfElementIsDisplayed(driver,ele);
		return result;
	}

	//****************************Get Methods******************//

	public String getNotificationMsgOnPreviewWindow(RemoteWebDriver driver) {
		waitForElementVisibility(driver,flashMsg);
		return getText(driver,flashMsg);
	}

	public String getFileNameOnProofingWindow(RemoteWebDriver driver) {
		waitForElementVisibility(driver,docNameTxt);
		return getText(driver,docNameTxt);
	}

	public String getLoginAlertBoxBodyText(RemoteWebDriver driver) {
		hardWait(5000);
		waitForElementVisibility(driver,loginAlertBoxBodyTxt);
		return getText(driver,loginAlertBoxBodyTxt);
	}

}
