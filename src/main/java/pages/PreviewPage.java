package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

public class PreviewPage extends BasePage {

	//***************LOCATORS*************//

	By downloadBtn=By.xpath("//button[contains(@class,'download-btn')]");
	By approveBtn=By.xpath("//span[text()='Approve']");
	By rejectBtn=By.xpath("//span[text()='Rework']");
	By approveRejectSection=By.xpath("//span[contains(@class,'totalApproveReject')]");
	By approveRejectList=By.xpath("//div[contains(@class,'userApproveRejectList')]//p[not(@class='noApprove')]");
	By fileName=By.xpath("//span[@class='title']");
	By loaderElement=By.cssSelector("div.loading-text");	
	By stickNoteIcon=By.id("annoStickyIcon");
	//By rectangleCommentIcon=By.xpath("//img[@title='Draw rectangle']");
	By rectangleCommentIcon=By.id("annoRectIcon");
	By nameField=By.xpath("//mat-dialog-container//input");
	By submitBtn=By.xpath("//mat-dialog-container//button[text()='Start Reviewing']");
	By activityContainerList=By.xpath("//div[@class='activity-tag']");
	By handToolIcon=By.xpath("//li[@id='handTool']");
	By highlightIcon=By.xpath("//li[@id='annoHighlightIcon']");
	By strikeThruIcon=By.xpath("//li[@id='annoStrikethruIcon']");	
	By reloadIcon=By.xpath("//div[@class='ctrl-right']//mat-icon[@ng-reflect-message='Reload']");
	By fullScreenIcon=By.id("btnFullScreen");
	By downloadDropdown=By.xpath("//select[@id='download']");
	By qrCodeIcon=By.xpath("//li[@id='qrCodeIcon']");
	By portraitModeIcon=By.xpath("//mat-icon[@ng-reflect-message='Mobile View (Portrait)']");
	By landscapeModeIcon=By.xpath("//mat-icon[@ng-reflect-message='Mobile View (Landscape)']");
	By desktopModeIcon=By.xpath("//mat-icon[@ng-reflect-message='Desktop View']");
	By versionNoText=By.id("currentVersion");
	By closeProofingBtn=By.xpath("//button[@title='Close']");
	By notificationMsgText=By.xpath("//p[contains(@class,'notifier__notification-message ng-star-inserted')]");
	By yesBtn=By.xpath("//button[text()='Yes']");
	By switchDeviceBtn=By.xpath("//button[@id='switchDevice']");
	By htmlDesktopModeIcon=By.xpath("//button[@title='Desktop view']");
	By htmlMobilePortrait=By.xpath("//button[@title='Mobile Portrait View']");
	By htmlMobileLandscape=By.xpath("//button[@title='Mobile Landscape View']");
	By htmlTabletPortrait=By.xpath("//button[@title='Tablet Portrait View']");
	By htmlTabletLandscape=By.xpath("//button[@title='Tablet Landscape View']");
	
	


	//*****************UNIT ACTIONS****************//
	
	public void selectValueFromDownloadDropDown(RemoteWebDriver driver,String value) {
		waitForElementInVisibility(driver, loaderElement,10);
		hardWait(3000);
		dropdownSelectByValue(driver, downloadDropdown, value);
	}

	public void enterAnonymousName(RemoteWebDriver driver,String name) {
		waitForElementInVisibility(driver, loaderElement,10);
		waitForElementVisibility(driver, nameField);
		hardWait(8000);
		enterData(driver, nameField, name);
	}

	public void clickOnStartReviewingBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, submitBtn);
		click(driver, submitBtn);
	}
	
	public void clickOnSwitchDeviceBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, switchDeviceBtn);
		click(driver, switchDeviceBtn);
	}
	
	public void clickOnCloseProofBtn(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, loaderElement,10);
//		waitForElementVisibility(driver, closeProofingBtn);
//		waitForElementClickability(driver, closeProofingBtn);

		Boolean Status=checkIfElementIsClickable(driver, closeProofingBtn,5);
		System.out.println("Button Is"+Status);
		click(driver, closeProofingBtn);
	}

	/**
	 * @param driver
	 */
/*	public void clickOnDownloadBtn(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, loaderElement,10);
		waitForElementClickability(driver, downloadBtn);
//		waitForElementVisibility(driver, downloadBtn);
		hardWait(5000);
		click(driver, downloadBtn);
	}*/
	public void selectValueFromDownloadDropDown1(RemoteWebDriver driver,String expValue) {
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
		hardWait(2000);
		click(driver,yesBtn);
	}

	/**
	 * @param driver
	 * @return
	 */
	public String getApprovedBtnText(RemoteWebDriver driver) {
		return getText(driver, approveBtn);
	}

	/**
	 * @param driver
	 * @param expectedName
	 */
	public String clickOnApproveRejectSectionOnFile(RemoteWebDriver driver,String expectedFileName) {
		hardWait(2000);
		String str=null;
		List<WebElement> allfolderList=getWebElements(driver, fileName);
		waitForvisibilityOfAllElements(driver, allfolderList);
		for(WebElement list:allfolderList) {
			waitForElementVisibility(driver, list);
			if(list.getText().trim().contains(expectedFileName.replace(".", ",").split(",")[0])) {
				mouseHover(driver, approveRejectSection);
				hardWait(1000);
				str=getText(driver, approveRejectList);
				break;	

			}
		}
		return str;
	}

	/**
	 * @param driver
	 */
	public void clickOnRejectBtn(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, loaderElement,10);
		waitForElementVisibility(driver, rejectBtn);
		hardWait(7000);
		click(driver, rejectBtn);
		hardWait(2000);
		click(driver,yesBtn);
	}


	/**
	 * @param driver
	 */
	public void clickOnApproveRejectSection(RemoteWebDriver driver) {
		waitForElementVisibility(driver, approveRejectSection);
		click(driver, approveRejectSection);
	} 

	public String getApproveRejectList(RemoteWebDriver driver) {
		mouseHover(driver, approveRejectSection);
		hardWait(1000);
		String acceptRejectlist=getText(driver, approveRejectList);
		return acceptRejectlist;
	}
	
	
	public String getVersionNoFromProofingWindow(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, loaderElement,10);
		hardWait(3000);
		String versionNo=getText(driver, versionNoText);
		return versionNo;
	}

	public ArrayList<String> getApproveRejectListFromActivityContainer(RemoteWebDriver driver,List<String>expText){
		hardWait(1000);
		String text=null;
		int flag=0;
		List<WebElement> allvalues=getWebElements(driver, activityContainerList);
		waitForvisibilityOfAllElements(driver, allvalues);
		ArrayList<String> options = new ArrayList<>();
		for(WebElement value:allvalues) {
			if(value.getText().trim().contains(expText.get(flag))) {
				text=value.getText().trim();
				options.add(text);
				flag++;
			}
			if(flag==expText.size()) {
				break;
			}		
		}
		return options;
	}

	//*******************Boolean Methods********************//

	public boolean IsDownloadBtnDisplayed(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, loaderElement,10);
		hardWait(3000);
		return isElementPresent(driver, downloadBtn);
	}


	public boolean IsStickyNoteIconDisplayed(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, loaderElement,10);
		hardWait(9000);
		boolean result= checkIfElementIsClickable(driver, stickNoteIcon,5);
		return result;
	}

	public boolean IsCommentIconDisplayed(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, loaderElement,10);
		hardWait(9000);
		boolean result= checkIfElementIsClickable(driver, rectangleCommentIcon,5);
		return result;
	}
	
	public boolean IsStartRevieweingBtnDisplayed(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, loaderElement,10);
		hardWait(3000);
		WebElement ele=getWebElement(driver, submitBtn);
		boolean result=checkIfElementIsClickable(driver, ele,2);
		return result;
		
	}


	public boolean IsHandToolIconDisplayed(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, loaderElement,10);
		hardWait(3000);
		boolean result= checkIfElementIsClickable(driver, handToolIcon,5);
		return result;
	}
	
	public boolean IsHighlightedToolIconDisplayed(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, loaderElement,10);
		hardWait(3000);
		boolean result= checkIfElementIsClickable(driver, highlightIcon,5);
		return result;
	}
	
	public boolean IsStrikeThruIconDisplayed(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, loaderElement,10);
		hardWait(3000);
		boolean result= checkIfElementIsClickable(driver, strikeThruIcon,5);
		return result;
	}
	
	public boolean IsReloadIconDisplayed(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, loaderElement,10);
		hardWait(3000);
		boolean result= checkIfElementIsClickable(driver, reloadIcon,5);
		return result;
	}
	
	public boolean IsFullScreenIconDisplayed(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, loaderElement,10);
		hardWait(3000);
		boolean result= checkIfElementIsClickable(driver,fullScreenIcon,5);
		return result;
	}
	
	public boolean IsPortraitModeIconDisplayed(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, loaderElement,10);
		hardWait(3000);
		boolean result= checkIfElementIsClickable(driver,portraitModeIcon,5);
		return result;
	}
	
	public boolean IsLandScapeModeIconDisplayed(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, loaderElement,10);
		hardWait(3000);
		boolean result= checkIfElementIsClickable(driver,landscapeModeIcon,5);
		return result;
	}
	
	public boolean IsDesktopModeIconDisplayed(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, loaderElement,10);
		hardWait(3000);
		boolean result= checkIfElementIsClickable(driver,desktopModeIcon,5);
		return result;
	}
	
	//****************************Get Methods******************//
	
	public String getNotificationMsgOnPreviewWindow(RemoteWebDriver driver) {
		waitForElementVisibility(driver,notificationMsgText);
		return getText(driver,notificationMsgText);
	}
	
	public boolean IsHtmlMobilePortraitModeIconDisplayed(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, loaderElement,10);
		hardWait(3000);
		boolean result= checkIfElementIsClickable(driver,htmlMobilePortrait,5);
		return result;
	}
	
	public boolean IsHtmlTabletPortraitModeIconDisplayed(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, loaderElement,10);
		hardWait(3000);
		boolean result= checkIfElementIsClickable(driver,htmlTabletPortrait,5);
		return result;
	}
	
	public boolean IsHtmlMobileLandscapeModeIconDisplayed(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, loaderElement,10);
		hardWait(3000);
		boolean result= checkIfElementIsClickable(driver,htmlMobileLandscape,5);
		return result;
	}
	
	public boolean IsHtmlTabletLandscapeModeIconDisplayed(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, loaderElement,10);
		hardWait(3000);
		boolean result= checkIfElementIsClickable(driver,htmlTabletLandscape,5);
		return result;
	}
	
	public boolean IsHtmlDesktopModeIconDisplayed(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, loaderElement,10);
		hardWait(3000);
		boolean result= checkIfElementIsClickable(driver,htmlDesktopModeIcon,5);
		return result;
	}

}
