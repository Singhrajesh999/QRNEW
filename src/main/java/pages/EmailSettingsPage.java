package pages;

import java.io.File;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.asserts.SoftAssert;

public class EmailSettingsPage extends BasePage {

	//****************LOCATORS************//

	By companyNameField=By.xpath("//nz-input-group/input[@type='text']");
	By smtpName=By.xpath("//input[@id='name']");
	By senderEmailField=By.xpath("//input[@formcontrolname='siteEmail']");
	By customCheckbox=By.xpath("//label[@formcontrolname='customSMTP']/../..//input");
	By smtpHostField=By.xpath("//input[@formcontrolname='smtpHost']");	
	By smtpUserField=By.xpath("//input[@formcontrolname='smtpUser']");	
	By smtpPwdField=By.xpath("//input[@formcontrolname='smtpPass']");
	By smtpPortField=By.xpath("//input[@formcontrolname='smtpPort']");
	By uploadlogoIcon=By.xpath("//label[@mattooltip='Upload logo']");	
	By testconnectionbtn=By.xpath("//button[text()=' Test SMTP Connection ']");
	By savebtn=By.xpath("//button[text()='Save']");
	By savesBtn=By.xpath("//button[@type='submit']");
	By smtpProtocolArrow=By.xpath("//nz-select[@formcontrolname]//nz-select-arrow");
	By smtpProtocolList=By.xpath("//nz-option-item");
	//	By smtpProtocolDropDown=By.cssSelector("select.form-control");
	By pageLoader=By.xpath("//mat-progress-spinner");
	By removeButton=By.xpath("//img[contains(@class,'ml-4 cursor-pointer deleteImage svg-color ng-star-inserted')]");
	By profileImage=By.xpath("//div[@id='img-priview']");
	By resetBtn=By.xpath("//button[text()='Reset']");
	By smtpHeader=By.xpath("//div[@role='tab' and text()=' SMTP Settings ']");
	//By emailGroupHeader=By.xpath("//div[@role='tab' and text()=' Email Groups ']");
	By newGroupBtn=By.xpath("//div/button[text()=' New Group ']");
	By groupNameField=By.xpath("//input[@formcontrolname='name']");
	By emailField= By.xpath("//mat-chip-list//input");
	By addGroupHeading=By.xpath("//div[text()='Add Group']");
	By groupDescriptionField=By.xpath("//textarea[@formcontrolname='description']");
	By okBtn= By.xpath("//button[contains(@class,'ant-btn') and text()='OK']");
	By deleteBtn=By.xpath("//span[@class='cursor-pointer']/i[@class='fe fe-trash']");
	


	//**********************UNIT ACTIONS********************//

	public void enterCompanyName(RemoteWebDriver driver,String companyName) {
		waitForElementInVisibility(driver, pageLoader,10);
		waitForElementVisibility(driver, companyNameField);
		enterData(driver, companyNameField, companyName);
	}

	public void enterSenderEmail(RemoteWebDriver driver,String senderEmail) {
		waitForElementVisibility(driver, senderEmailField);
		enterData(driver, senderEmailField, senderEmail);
	}

	public void enterSmtpHost(RemoteWebDriver driver,String smtpHost) {
		waitForElementVisibility(driver, smtpHostField);
		enterData(driver, smtpHostField, smtpHost);
	}
	
	public void clickOnOkBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, okBtn);
		click(driver, okBtn);
	}

	public void enterSmtpUser(RemoteWebDriver driver,String smtpUser) {
		waitForElementVisibility(driver, smtpUserField);
		enterData(driver, smtpUserField, smtpUser);
	}

	public void enterSmtpPwd(RemoteWebDriver driver,String smtpPwd) {
		waitForElementVisibility(driver, smtpPwdField);
		enterData(driver, smtpPwdField, smtpPwd);
	}


	public void enterSmtpPort(RemoteWebDriver driver,String smtpPwd) {
		waitForElementVisibility(driver, smtpPortField);
		enterData(driver, smtpPortField, smtpPwd);
	}

	public void clickOnTestConnectionBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, testconnectionbtn);
		click(driver, testconnectionbtn);
	}

	public void clickOnSaveBtn(RemoteWebDriver driver) {
		scrollToElement(driver, savebtn);
		waitForElementVisibility(driver, savebtn);
		click(driver, savebtn);
	}
	
	public void clickOnSavesBtn(RemoteWebDriver driver) {
		scrollToElement(driver, savesBtn);
		waitForElementVisibility(driver, savesBtn);
		click(driver, savesBtn);
	}

	public void clickOnResetBtn(RemoteWebDriver driver) {
		scrollToElement(driver,resetBtn);
		waitForElementVisibility(driver,resetBtn);
		click(driver,resetBtn);
	}

	public void clickOnUploadLogoIcon(RemoteWebDriver driver) {
		waitForElementVisibility(driver, uploadlogoIcon);
		click(driver, uploadlogoIcon);
	}

	public void clickOnRemoveButton(RemoteWebDriver driver) {
//		mouseHover(driver,profileImage);
		click(driver, removeButton);
		click(driver,okBtn);
	}



	public void clickOnCustomSMTPCheckBox(RemoteWebDriver driver) throws InterruptedException {
	//	waitForElementVisibility(driver, customCheckbox);
		hardWait(4000);
		boolean isCheckBoxChecked=getCheckBoxStatus(driver,By.xpath("//label[@formcontrolname='customSMTP']/../..//input"));
		if(isCheckBoxChecked==false) {
		click(driver, customCheckbox);
		}
	}

	//	public void clickOnCustomSMTPCheckBox(RemoteWebDriver driver) {
	//		waitForElementClickability(driver, customCheckbox);
	//		waitForElementVisibility(driver, customCheckbox);
	//		hardWait(3000);
	//		if(getWebElement(driver, customCheckbox).findElement(By.xpath("input")).getAttribute("value").equals("false"))
	//			click(driver, customCheckbox);
	//	}

	public void clickOnMailSettingsHeaderTab(RemoteWebDriver driver,String tabName) {
		hardWait(2000);
		List<WebElement> allTabList=getWebElements(driver,By.xpath("//div[@class='ant-tabs-tab-btn']"));
		for(WebElement list:allTabList) {
			if(list.getText().trim().contains(tabName)) {
				list.click();
				hardWait(2000);
				break;		
			}
		}
	}


	public void selectSmtpProtocolType(RemoteWebDriver driver,String expName) {
		hardWait(2000);
		scrollToElement(driver, smtpProtocolArrow);
		waitForElementVisibility(driver, smtpProtocolArrow);
		click(driver,smtpProtocolArrow);
		List<WebElement> allList=getWebElements(driver, smtpProtocolList);
		waitForvisibilityOfAllElements(driver, allList);
		for(WebElement list:allList ) {
			waitForElementVisibility(driver, list);
			if(list.getText().trim().equals(expName)) {
				list.click();
				break;
			}
		}
	}

	//	public void selectSMTPProtocolType(RemoteWebDriver driver,String text) {
	//		dropdownSelectByText(driver, smtpProtocolList, text);
	//	}


	public void UploadLogo(RemoteWebDriver driver,String filePath,String fileName) {
		WebElement element= driver.findElement(By.xpath("//input[contains(@class,'cursor-pointer upload-file-box') and @type='file']"));
		element.sendKeys(filePath + File.separator + fileName);
		hardWait(3000);

	}
	
	public void clickOnSmtpHeader(RemoteWebDriver driver) {
		waitForElementVisibility(driver, smtpHeader);
		click(driver, smtpHeader);
	}
	
	public void enterSmtpName(RemoteWebDriver driver,String companyName) {
		waitForElementInVisibility(driver, pageLoader,10);
		waitForElementVisibility(driver, smtpName);
		enterData(driver, smtpName, companyName);
	}

	//****************BOOLEAN METHODS*****************//

	public boolean IsValuePresentInSMTPHostField(RemoteWebDriver driver,String value) {
		return IsValuePopulatedInField(driver, smtpHostField, value);
	}

	public boolean IsValuePresentInSMTPUserField(RemoteWebDriver driver,String value) {
		return IsValuePopulatedInField(driver, smtpUserField, value);
	}

	public boolean IsValuePresentInSMTPPwdField(RemoteWebDriver driver,String value) {
		return IsValuePopulatedInField(driver, smtpPwdField, value);
	}

	public boolean IsValuePresentInSMTPPortNo(RemoteWebDriver driver,String value) {
		return IsValuePopulatedInField(driver, smtpPortField, value);
	}


	public void VerifyIsEmailSettingsFormReset(RemoteWebDriver driver,SoftAssert softAssert,String hostName,String smtpUserName,String smtpPwd,String smtpPortNo) {
		scrollToElement(driver, savebtn);
		softAssert.assertFalse(IsValuePresentInSMTPHostField(driver, hostName),"Smtp Host field values are not reset");
		softAssert.assertFalse(IsValuePresentInSMTPUserField(driver,smtpUserName),"Smtp User field values are not reset");
		softAssert.assertFalse(IsValuePresentInSMTPPwdField(driver, smtpPwd),"Smtp Pwd field values are not reset");
		softAssert.assertFalse(IsValuePresentInSMTPPortNo(driver, smtpPortNo),"Smtp Port No field values are not reset");	
	}

//	public void clickOnEmailGroupHeaderTab(RemoteWebDriver driver, String string) {
//		waitForElementVisibility(driver, emailGroupHeader);
//		click(driver, emailGroupHeader);		
//	}
	
	public void clickOnNewGroupButton(RemoteWebDriver driver) {
		waitForElementVisibility(driver, newGroupBtn);
		click(driver, newGroupBtn);		
	}
	
	public void enterGroupName(RemoteWebDriver driver,String groupName) {
		waitForElementVisibility(driver, groupNameField);
		enterData(driver, groupNameField, groupName);
	}
	
	public void clickOnAddGroupHeading(RemoteWebDriver driver) {
		waitForElementVisibility(driver,addGroupHeading);
		click(driver, addGroupHeading);
		hardWait(1000);
	}
	
	public void enterUsersEmail(RemoteWebDriver driver,String user1,String user2) {
		waitForElementVisibility(driver, emailField);
		enterDataWithoutClearTextField(driver, emailField, user1);
		hardWait(1000);
		clickOnAddGroupHeading(driver);
		enterDataWithoutClearTextField(driver, emailField, user2);
		clickOnAddGroupHeading(driver);
	}
	public void enterGroupDescription(RemoteWebDriver driver,String groupDescription) {
		waitForElementVisibility(driver, groupDescriptionField);
		enterData(driver, groupDescriptionField, groupDescription);

	}
	
	public void clickOnEditGroupIcon(RemoteWebDriver driver,String expMailGroupName) {
		hardWait(2000);
		List<WebElement> allfolderList=getWebElements(driver, By.xpath("//table/tbody/tr[contains(@class,'ant-table-row')]"));
		waitForvisibilityOfAllElements(driver, allfolderList);
		for(WebElement list:allfolderList) {
			if(list.findElement(By.xpath("//tbody//tr[contains(@class,'ant-table-row')]")).getText().trim().contains(expMailGroupName))
		//    if(list.findElement(By.xpath("//td[text()='"+expMailGroupName+"']")).getText().trim().contains(expMailGroupName))
			{
				list.findElement(By.xpath("//i[contains(@class,'fe fe-edit')]")).click();
				break;		
			}
		}
	}
	
	public void clickOnDeleteGroupIcon(RemoteWebDriver driver,String expMailGroupName) {
		List<WebElement>allList=getWebElements(driver, By.xpath("//table/tbody/tr[contains(@class,'ant-table-row')]"));
		waitForvisibilityOfAllElements(driver, allList);
		for(WebElement list:allList) {
			if(list.findElement(By.xpath("//tbody//tr[contains(@class,'ant-table-row')]")).getText().trim().contains(expMailGroupName))
	//	    if(list.findElement(By.xpath("//td[text()='"+expMailGroupName+"']")).getText().trim().contains(expMailGroupName))
			{
				list.findElement(By.xpath("//span[@class='cursor-pointer']/i[@class='fe fe-trash']")).click();
				break;		
			}
		}
	}
	
	public void clickDeleteAllExistingMailGroup(RemoteWebDriver driver)
	{
		hardWait(2000);
		if(getWebElements(driver, deleteBtn).size()>0) {
			if(checkIfElementIsClickable(driver, deleteBtn)) {
				for (int i = 0; i < getWebElements(driver, deleteBtn).size(); i++) {
					waitForElementVisibility(driver, getWebElements(driver, deleteBtn).get(i));
					hardWait(2000);
					getWebElements(driver, deleteBtn).get(i).click();
					hardWait(1000);
					clickOnOkBtn(driver);
					
				}
			}
		}
	}


}
