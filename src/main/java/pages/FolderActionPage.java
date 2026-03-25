package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class FolderActionPage extends BasePage {

	//*******************LOCATORS******************//
	By createBtn=By.xpath("//button[text()='Create']");
	By folderList=By.xpath("//table//tbody//td[contains(@class,'text-ellipsis')]");
	By myDocumentLink=By.className("node-name");
	By newFolderLink=By.xpath("//li[contains(text(),'New Folder')]");
	By pageLoader=By.xpath("//mat-progress-spinner");
	By notefield=By.xpath("//textarea[@formcontrolname='note']");
	By shareBtn=By.xpath("//span[text()='Share']");
	By doneBtn=By.xpath("//button[text()='Done']");
	By invitePeopleField=By.xpath("//input[@role='combobox']");
	By disableDownloadCheckBox=By.xpath("//label[@formcontrolname='download']");
	By invitePeopleheading=By.xpath("//h3[@class='mat-subheader']");
	By shareContainerIncludeList=By.xpath("//div[contains(@class,'share-right')]//mat-chip//span");
	By shareActionArrow=By.xpath("//nz-select[@formcontrolname='shareAction']");
	By shareActionlist=By.xpath("//nz-option-item");
	By allowCommentCheckBox=By.xpath("//label[@formcontrolname='anybody']");
	By copyLinkText=By.xpath("//input[@id='shareCopyUrl']");
	By inviteeNames=By.xpath("//p[contains(@class,'shareSection')]");
	By crossIcon=By.xpath("//section//mat-list-item//button[2]");
	By saveChangesButton=By.xpath("//section[contains(@class,'btn-group')]//button[last()]");
	By cancelBtn=By.xpath("//span[contains(text(),'Cancel')]");
	By shareListArrowIcon=By.xpath("//section//button[contains(@class,'commentBtn')]");
	By foldersListing=By.xpath("//mat-list-item[contains(@class,'moveList')]//p");
	By OkButton=By.xpath("//div[contains(@class,'ant-modal')]//button[last()]");
	By alertBoxOkBtn=By.xpath("//button[text()='OK']");

	//*****************UNIT ACTIONS*****************//

	/**
	 * @param driver
	 * @param inviteeName
	 */
	public void enterInviteeName(RemoteWebDriver driver,String inviteeName) {
		waitforLinksVisiblity(driver);
		waitForElementVisibility(driver, invitePeopleField);
		enterData(driver, invitePeopleField, inviteeName);
	}

	/**
	 * @param driver
	 * @param inviteeName
	 */
	public void enterMultipleInviteeName(RemoteWebDriver driver,String inviteeName1,String inviteeName2) {
		waitforLinksVisiblity(driver);
		waitForElementVisibility(driver, invitePeopleField);
		enterData(driver, invitePeopleField, inviteeName1);
		clickOninvitePeopleHeading(driver);
		enterData(driver, invitePeopleField, inviteeName2);
	}

	/**
	 * @param driver
	 * @param sharedNote
	 */
	public void enterSharedNote(RemoteWebDriver driver,String sharedNote) {
		waitForElementVisibility(driver, notefield);
		enterData(driver, notefield, sharedNote);
	}

	/**
	 * @param driver
	 */
	public void clickOnShareBtn(RemoteWebDriver driver) {
		hardWait(1000);
		waitForElementVisibility(driver, shareBtn);
		click(driver, shareBtn);
	}


	/**
	 * @param driver
	 */
	public void clickOnCancelBtn(RemoteWebDriver driver) {	
		hardWait(1000);
		if(getWebElements(driver, cancelBtn).size()>0) {
			if(checkIfElementIsClickable(driver, cancelBtn,5)) {
				click(driver, cancelBtn);
			}
		}
	}

	public void clickOnAllowCommentCheckBox(RemoteWebDriver driver) {
		scrollToElement(driver, allowCommentCheckBox);
		waitForElementVisibility(driver, allowCommentCheckBox);
		click(driver, allowCommentCheckBox);
	}


	/**
	 * @param driver
	 */
	public void clickOnDoneBtn(RemoteWebDriver driver) {
		hardWait(1000);
		if(getWebElements(driver, alertBoxOkBtn).size()>0) {
			if(checkIfElementIsClickable(driver, alertBoxOkBtn,5)) {
				click(driver, alertBoxOkBtn);
			}
		}
		waitForElementVisibility(driver, doneBtn);
		click(driver, doneBtn);
	}


	/**
	 * @param driver
	 */
	public void clickOnSaveChangesBtn(RemoteWebDriver driver) {
		hardWait(1000);
		waitForElementVisibility(driver, saveChangesButton);
		click(driver, saveChangesButton);
	}


	/**
	 * @param driver
	 */
	public void clickOninvitePeopleHeading(RemoteWebDriver driver) {
		waitForElementVisibility(driver, invitePeopleheading);
		click(driver, invitePeopleheading);
	}

	/**
	 * @param driver
	 * @throws InterruptedException 
	 */
	public void clickOnDisableDownloadCheckBox(RemoteWebDriver driver){
		scrollToElement(driver, disableDownloadCheckBox);
		waitForElementVisibility(driver, disableDownloadCheckBox);
//		boolean isCheckBoxChecked=getCheckBoxStatus(driver,By.xpath("//label[@formcontrolname='download']//span[@class='ant-checkbox']"));
		
		click(driver, disableDownloadCheckBox);
	}

	public void SelectShareAction(RemoteWebDriver driver,String exptext) {
		hardWait(2000);
		click(driver, shareActionArrow);
		hardWait(1000);
		List<WebElement> allValues=getWebElements(driver, shareActionlist);
		waitForvisibilityOfAllElements(driver, allValues);
		for(WebElement value:allValues) {
			waitForElementVisibility(driver, value);
			if(value.getText().trim().equals(exptext)) {
				waitForElementClickability(driver, value);
				value.click();
				break;
			}
		}
	}
	
	public void changeSharePermission(RemoteWebDriver driver,String exptext) {
		hardWait(2000);
		click(driver, shareListArrowIcon);
		hardWait(1000);
		List<WebElement> allValues=getWebElements(driver,By.xpath("//div[contains(@class,'ant-dropdown')]//ul//li"));
		waitForvisibilityOfAllElements(driver, allValues);
		for(WebElement value:allValues) {
			waitForElementVisibility(driver, value);
			if(value.getText().trim().equals(exptext)) {
				waitForElementClickability(driver, value);
				value.click();
				break;
			}
		}
	}

	public void removeInviteeNameFromList(RemoteWebDriver driver,String expectedInviteeName) {
		hardWait(3000);
		List<WebElement> allValues=getWebElements(driver, inviteeNames);
		waitForvisibilityOfAllElements(driver, allValues);
		for(WebElement value:allValues) {
			waitForElementVisibility(driver, value);
			if(value.getText().trim().equals(expectedInviteeName)) {
				hardWait(1000);
				value.findElement(By.xpath("//button[@nztype='link']")).click();
				break;
			}
		}
	}

	public void removeInviteeNameFromWorkSpaceSharePopup(RemoteWebDriver driver,String expectedInviteeName) {
		hardWait(3000);
		List<WebElement> allValues=getWebElements(driver, inviteeNames);
		waitForvisibilityOfAllElements(driver, allValues);
		for(WebElement value:allValues) {
			waitForElementVisibility(driver, value);
			if(value.getText().trim().equals(expectedInviteeName)) {
				hardWait(1000);
				value.findElement(By.xpath("//section//mat-list-item//button")).click();
				break;
			}
		}
	}

	public void waitforLinksVisiblity(RemoteWebDriver driver)
	{
		hardWait(2000);
		if(getWebElements(driver, shareContainerIncludeList).size()>0) {
			if(checkIfElementIsClickable(driver, shareContainerIncludeList)) {
				for(WebElement linkElement : getWebElements(driver, shareContainerIncludeList)) {
					try {
						waitForElementVisibility(driver, linkElement);
					} catch (Exception e) {
						// TODO: handle exception
					}
				}
			}
		}
	}

	public String getShareLinkText(RemoteWebDriver driver) {
		hardWait(4000);
		scrollToElement(driver, copyLinkText);
		waitForElementVisibility(driver, copyLinkText);
		WebElement element=getWebElement(driver, copyLinkText);
		String textBoxValue=element.getAttribute("value");
		return textBoxValue;
	}

	/**
	 * @param driver
	 */
	public void clickOnCreateBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, createBtn);
		click(driver, createBtn);
	}

	/**
	 * @param driver
	 */
	public void clickOnOKBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, OkButton);
//		waitForElementClickability(driver, OkButton);
		click(driver, OkButton);
	}
//
//	/**Used for right click on particular folder and do the required action
//	 * @param driver
//	 * @param expectedName
//	 */
//	public void rightClickOnFolderName(RemoteWebDriver driver,String expectedName) {
//		waitForElementInVisibility(driver, pageLoader);
//		hardWait(3000);
//		Actions actions = new Actions(driver);
//		List<WebElement> allfolderList=getWebElements(driver, folderList);
//		waitForvisibilityOfAllElements(driver, allfolderList);
//		for(WebElement list:allfolderList) {
//			waitForElementVisibility(driver, list);
//			if(list.getText().trim().equals(expectedName)) {
//				hardWait(1000);
//				actions.contextClick(list).perform();
//				break;
//			}
//		}
//	}

	public void rightclickOnMyDocumentLinkAndClickOnNewFolder(RemoteWebDriver driver) {
		Actions actions = new Actions(driver);
		WebElement myDocumentLinks=getWebElement(driver, myDocumentLink);
		waitForElementVisibility(driver, myDocumentLinks);
		hardWait(1000);
		actions.contextClick(myDocumentLinks).perform();
		hardWait(3000);
		waitForElementInVisibility(driver, By.xpath("//div[contains(@class,'loader-text')]"),30);
		click(driver, newFolderLink);

	}

	/**
	 * @param driver
	 * @param expectedName
	 * @param softAssert
	 */
	public void openFolder(RemoteWebDriver driver,String expectedName) {
		waitForElementInVisibility(driver, pageLoader,10);
		hardWait(2500);
		Actions action= new Actions(driver);
		List<WebElement> allfolderList=getWebElements(driver, folderList);
		waitForvisibilityOfAllElements(driver, allfolderList);
		for(WebElement list:allfolderList) {
			waitForElementVisibility(driver, list);
			if(list.getText().trim().equals(expectedName)) {
				action.doubleClick(list).build().perform();
				hardWait(1000);
				waitForElementInVisibility(driver, pageLoader,10);
				break;
			}
		}
	}
	
	public void rightClickOnParticularFolderAndSelectOption(RemoteWebDriver driver,String expectedFolderName,String expectedOption) {
		waitForElementInVisibility(driver, pageLoader,10);
		hardWait(2000);
		Actions actions = new Actions(driver);
		List<WebElement> allfolderList=getWebElements(driver, folderList);
		waitForvisibilityOfAllElements(driver, allfolderList);
		for(WebElement list:allfolderList) {
			waitForElementVisibility(driver, list);
			if(list.getText().trim().equals(expectedFolderName)) {
				hardWait(1000);
				actions.contextClick(list).perform();
				hardWait(2000);
				List<WebElement> allValues=getWebElements(driver,By.xpath("//ul[contains(@class,'ant-dropdown')]//li"));
				waitForvisibilityOfAllElements(driver, allValues);
				for(WebElement value:allValues) {
					waitForElementVisibility(driver, value);
					if(value.getText().trim().equals(expectedOption)) {
						waitForElementClickability(driver, value);
						hardWait(2000);
						value.click();
						
						break;
					}
			}
		}
			break;

		}
	}
	
	public List<String> checkIfNewFolderCreatedOrNot(RemoteWebDriver driver,String expectedName) {
		hardWait(3000);
		List<WebElement> allfolderList=getWebElements(driver, folderList);
		List<String> options = new ArrayList<>();
		waitForvisibilityOfAllElements(driver, allfolderList);
		for(WebElement list:allfolderList) {
			waitForElementVisibility(driver, list);
			options.add(list.getText());
		}
		return options;
	}

	public void clickOnRequiredFolderAndMoveFile(RemoteWebDriver driver,String expectedFolderName) {
		hardWait(3000);
		List<WebElement> allFolderNames = getWebElements(driver, foldersListing);
		for(WebElement folderName : allFolderNames) {
			String name = folderName.getText().trim();
			if(name.equalsIgnoreCase(expectedFolderName)) {
				folderName.click();
				click(driver, OkButton);
				break;				
			}
		}
	}
	
	
	public void deleteUploadedFolder(RemoteWebDriver driver,String expectedFolderName,String expectedMenuValue) {
		rightClickOnParticularFolderAndSelectOption(driver, expectedFolderName, expectedMenuValue);
		clickOnOKBtn(driver);
		hardWait(2000);
	}

	//*******************************Get Methods*****************//

	/**Used to get Folder Name
	 * @param driver
	 * @param expectedName
	 */
	public String getFolderName(RemoteWebDriver driver,String expectedName) {	
		waitForElementInVisibility(driver,By.xpath("//div[contains(@class,'loader-text')]"),30);
		hardWait(3000);	
		String folderName=null;
		List<WebElement> allfolderList=getWebElements(driver, folderList);
		for(WebElement list:allfolderList) {
			if(list.getText().trim().equals(expectedName)) {
				folderName=list.getText().trim();
				break;
			}
		}
		return folderName;
	}


	public List<String> getAllFolderNames(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, pageLoader,20);
		hardWait(3000);
		List<WebElement> allfolderList=getWebElements(driver, folderList);
		List<String> options = new ArrayList<>();
		hardWait(2000);
		for(WebElement folderList : allfolderList) {
			String name = folderList.getText().trim();
			options.add(name);
		}
		return options;
	}


	/**
	 * @param driver
	 * @return
	 */
	public int getTotalCountOfFolders(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, pageLoader,10);
		List<WebElement> allFileLists=getWebElements(driver, folderList);
		int totalSize=allFileLists.size();
		return totalSize;

	}

}




