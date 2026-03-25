package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

public class TeamPage extends BasePage {


	//*******************LOCATORS********************//

	By newGroupBtn=By.xpath("//span[text()='New Group']");
	By groupNameField=By.xpath("//input[@formcontrolname='name']");
	By groupDescriptionField=By.xpath("//textarea[@formcontrolname='description']");
	By emailField= By.xpath("//mat-chip-list//input");
	By addGroupHeading=By.xpath("//h1[text()='Include']");
	By dialougeboxHeadingText=By.cssSelector("div[class*='modal-header']");
	By saveBtn=By.xpath("//button[contains(@class,'save-btn')]");
	By editBtn=By.xpath("//button[@mattooltip='Edit Group']");
	By editTeamBtn=By.xpath("//button[@mattooltip='Edit Team']");
	By deleteBtn=By.xpath("//button[@mattooltip='Delete group']");
	By deleteTeamBtn=By.xpath("//span[@class='cursor-pointer'] //i[contains(@class,'fe fe-trash')]");
	By okBtn=By.xpath("//button[contains(@class,'ant-btn-primary') and text()='OK']");
	By cancelBtn=By.xpath("//button[@type='button' and text()='Cancel']");
	By pageLoader=By.xpath("//mat-progress-spinner");
	By headerTab=By.xpath("//div[@class='mat-tab-label-content']");
	By headerT=By.xpath("//span[@class='heading ng-star-inserted']");
	By inviteBtn=By.xpath("//div//button[contains(@class,' ant-btn-primary ') and text()='Add New']");
	By teamEmailField=By.xpath("//input[@formcontrolname='email']");
	By teamNameField=By.xpath("//div//input[@formcontrolname='name']");
	By teamPasswordField=By.xpath("//input[@formcontrolname='password']");
	By teaConfirmPwdField=By.xpath("//input[@formcontrolname='confirmPassword']");
	By teamRoleDropDown=By.xpath("//nz-select[@formcontrolname='role']");	
	By addMemberCheckBox=By.xpath("//span//input[@type='checkbox']");
    By searchField=By.xpath("//input[@name='searchItem']");
    By errorTeamMsg=By.xpath("//mat-error[@class='mat-error feedback']");
    By updateSubDomainBtn=By.xpath("//button[text()='Update Subdomain']");
    By enterText=By.xpath("//input[@placeholder='mycompany']");
    By updateBtn=By.xpath("//span[text()='Update']");
    By showEverything=By.xpath("//span[text()='Show everything']");
    By filterBar=By.xpath("//nz-select-item[@title='All']");
    By filterSubMenu=By.xpath("//nz-option-item");
    By searchBar=By.xpath("//input[@name='searchItem']");
	//*************************UNIT ACTIONS********************//

public void clickonSearch(RemoteWebDriver driver) {
	waitForElementVisibility(driver, searchField);
	click(driver, searchField);
}

public void clickShowEverythingCheckBox(RemoteWebDriver driver) {
	waitForElementVisibility(driver, showEverything);
	click(driver, showEverything);
}


	public void enterTeamEmailId(RemoteWebDriver driver,String teamEmailId) {
		waitForElementVisibility(driver, teamEmailField);
		enterData(driver, teamEmailField, teamEmailId);
	}

	public void enterTeamName(RemoteWebDriver driver,String teamName) {
		hardWait(1500);
		waitForElementVisibility(driver, teamNameField);
		enterData(driver, teamNameField, teamName);
	}

	public void enterTeamPassword(RemoteWebDriver driver,String teamPwd) {
		waitForElementVisibility(driver, teamPasswordField);
		enterData(driver, teamPasswordField, teamPwd);
	}

	public void enterTeamConfirmPwd(RemoteWebDriver driver,String teamCPwd) {
		waitForElementVisibility(driver, teaConfirmPwdField);
		enterData(driver, teaConfirmPwdField, teamCPwd);
	}




	/**
	 * @param driver
	 * @param groupName
	 */
	public void enterGroupName(RemoteWebDriver driver,String groupName) {
		waitForElementVisibility(driver, groupNameField);
		enterData(driver, groupNameField, groupName);
	}


	/**
	 * @param driver
	 * @param groupDescription
	 */
	public void enterGroupDescription(RemoteWebDriver driver,String groupDescription) {
		waitForElementVisibility(driver, groupDescriptionField);
		enterData(driver, groupDescriptionField, groupDescription);

	}

	/**Used for Adding Multiple Users in Group
	 * @param driver
	 * @param user1
	 * @param user2
	 */
	public void enterUsersEmail(RemoteWebDriver driver,String user1,String user2) {
		waitForElementVisibility(driver, emailField);
		enterDataWithoutClearTextField(driver, emailField, user1);
		hardWait(1000);
		clickOnAddGroupHeading(driver);
		enterDataWithoutClearTextField(driver, emailField, user2);
		clickOnAddGroupHeading(driver);
	}

	/**
	 * @param driver
	 */
	public void clickOnNewGroupBtn(RemoteWebDriver driver) {
		clickDeleteAllExistingMailGroup(driver);
		waitForElementVisibility(driver, newGroupBtn);
		hardWait(2000);
		click(driver, newGroupBtn);
	}
	
	/**
	 * @param driver
	 */
	public void clickNewGroupBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, newGroupBtn);
		hardWait(2000);
		click(driver, newGroupBtn);
	}

	/**
	 * @param driver
	 */
	public void clickOnHeading(RemoteWebDriver driver) {
		waitForElementVisibility(driver, dialougeboxHeadingText);
		click(driver, dialougeboxHeadingText);
		hardWait(2000);
	}
	
	/**
	 * @param driver
	 */
	public void clickOnAddGroupHeading(RemoteWebDriver driver) {
		waitForElementVisibility(driver,addGroupHeading);
		click(driver, addGroupHeading);
		hardWait(1000);
	}

	/**
	 * @param driver
	 */
	public void clickOnSaveBtn(RemoteWebDriver driver) {
		hardWait(1000);
		waitForElementVisibility(driver, saveBtn);
		click(driver, saveBtn);

	}

	/**
	 * @param driver
	 */
	public void clickOnEditBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, editBtn);
		click(driver, editBtn);

	}

	public void clickOnEditGroupIcon(RemoteWebDriver driver,String expMailGroupName) {
		hardWait(2000);
		List<WebElement> allfolderList=getWebElements(driver, By.xpath("//table//tbody//tr"));
		waitForvisibilityOfAllElements(driver, allfolderList);
		for(WebElement list:allfolderList) {
			if(list.findElement(By.cssSelector("td.mat-column-teamName")).getText().trim().contains(expMailGroupName)) {
				list.findElement(By.xpath("td/button[@mattooltip='Edit Group']")).click();
				break;		
			}
		}
	}

	public void clickOnEditTeamIcon(RemoteWebDriver driver,String expMailGroupName) {
		waitForElementInVisibility(driver, pageLoader,10);
		List<WebElement> allfolderList=getWebElements(driver, By.xpath("//table//tbody//tr"));
		//waitForvisibilityOfAllElements(driver, allfolderList);
		for(WebElement list:allfolderList) {
			//if(list.findElement(By.xpath("//td[text()='"+expMailGroupName+"']")).getText().trim().contains(expMailGroupName)) {
				list.findElement(By.xpath("//td/span/i[contains(@class,'fe fe-edit')]")).click();
				break;		
			}
		}
	


	/**
	 * @param driver
	 */
	public void clickOnDeleteBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, deleteBtn);
		click(driver, deleteBtn);

	}

	public void clickDeleteAllExistingMailGroup(RemoteWebDriver driver)
	{
		hardWait(2000);
		if(getWebElements(driver, deleteBtn).size()>0) {
			if(checkIfElementIsClickable(driver, deleteBtn)) {
				for (int i = 0; i < getWebElements(driver, deleteBtn).size(); i++) {
					waitForElementVisibility(driver, getWebElements(driver, deleteBtn).get(i));
					getWebElements(driver, deleteBtn).get(i).click();
					clickOnOkBtn(driver);
				}
			}
		}
	}

	public void clickDeleteAllExistingTeam(RemoteWebDriver driver)
	{
		hardWait(2000);
		if(getWebElements(driver, deleteTeamBtn).size()>0) {
			if(checkIfElementIsClickable(driver, deleteTeamBtn)) {
				for (int i = 0; i < getWebElements(driver, deleteTeamBtn).size(); i++) {
					waitForElementVisibility(driver, getWebElements(driver, deleteTeamBtn).get(i));
					hardWait(2000);
					getWebElements(driver, deleteTeamBtn).get(i).click();
					clickOnOkBtn(driver);
					waitForElementInVisibility(driver, pageLoader,10);
				}
			}
		}
	}

	public void clickOnDeleteGroupIcon(RemoteWebDriver driver,String expMailGroupName) {
		List<WebElement>allList=getWebElements(driver, By.xpath("//table//tbody//tr"));
		waitForvisibilityOfAllElements(driver, allList);
		for(WebElement list:allList) {
			if(list.findElement(By.cssSelector("td.mat-column-teamName")).getText().trim().contains(expMailGroupName)) {
				list.findElement(By.xpath("td/button[@mattooltip='Delete group']")).click();
				break;		
			}
		}
	}

	public void clickOnDeleteTeamIcon(RemoteWebDriver driver,String expMailGroupName) {
		hardWait(2000);
		waitForElementInVisibility(driver, pageLoader,10);
		List<WebElement>allList=getWebElements(driver, By.xpath("//table//tbody//tr[contains(@class,'ant-table-row')]"));
		waitForvisibilityOfAllElements(driver, allList);
		for(WebElement list:allList) {
			if(list.findElement(By.xpath("//td[text()='"+expMailGroupName+"']")).getText().trim().contains(expMailGroupName)) {
				list.findElement(By.xpath("//span//i[@class='fe fe-trash']")).click();
				break;		
			}
		}
	}

	/**
	 * @param driver
	 */
	public void clickOnOkBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, okBtn);
		click(driver, okBtn);
	}
	
	
	/**
	 * @param driver
	 */
	public void clickOnCancelBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, cancelBtn);
		click(driver, cancelBtn);
	}

	/**
	 * @param driver
	 */
	public void clickOnInviteBtn(RemoteWebDriver driver) {
		clickDeleteAllExistingTeam(driver);
		hardWait(1000);
		waitForElementVisibility(driver, inviteBtn);
		click(driver, inviteBtn);
	}
	
	public void clickOnAddNewBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, inviteBtn);
		click(driver, inviteBtn);
	}


	public void clickOnHeaderTab(RemoteWebDriver driver,String tabName) {
		//waitForElementInVisibility(driver, pageLoader,10);
		List<WebElement> allTabList=getWebElements(driver,headerT);
		//waitForvisibilityOfAllElements(driver, allTabList);
		for(WebElement list:allTabList) {
			if(list.getText().trim().contains(tabName)) {
				list.click();
				break;		
			}
		}
	}

	public void selectRole(RemoteWebDriver driver,String expRoleName) {
		click(driver, teamRoleDropDown);
		hardWait(1000);
		List<WebElement> allTabList=getWebElements(driver,By.xpath("//nz-option-container//nz-option-item"));
		waitForvisibilityOfAllElements(driver, allTabList);
		for(WebElement list:allTabList) {
			if(list.getText().trim().contains(expRoleName)) {
				list.click();
				break;		
			}
		}
	}
	
	
	public void clickOnDontSendEmailCheckbox(RemoteWebDriver driver) {
	//	if(getWebElement(driver, addMemberCheckBox).findElement(By.xpath("//span//input[@type='checkbox']")).getAttribute("aria-checked").equals("false"))
		click(driver, addMemberCheckBox);
	}


	//**************GET METHODS*******************//
	
	public String getAlertErrorMsg(RemoteWebDriver driver) {
		waitForElementVisibility(driver, errorTeamMsg);
		return getText(driver, errorTeamMsg);
	}		
		
		
	public List<String> getAllTeamNames(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, pageLoader,10);
		hardWait(2000);
		List<WebElement> allTeamList=getWebElements(driver,By.cssSelector("td.mat-column-email"));
		List<String> options = new ArrayList<>();
		hardWait(2000);
		for(WebElement list : allTeamList) {
			String name = list.getText().trim();
			options.add(name);
		}
		return options;
	}


	public void clickOnTeamName(RemoteWebDriver driver) {
		waitForElementVisibility(driver, teamNameField);
		click(driver,teamNameField);
	}


	public void clickOnUpdateSubdomain(RemoteWebDriver driver) {
		waitForElementVisibility(driver, updateSubDomainBtn);
		click(driver,updateSubDomainBtn);
	}
	
	public void clickOnUpdateButton(RemoteWebDriver driver) {
		waitForElementVisibility(driver, updateBtn);
		click(driver,updateBtn);
	}


	public void enterSubdomainText(RemoteWebDriver driver, String randString) {
		waitForElementVisibility(driver, enterText);
		enterData(driver, enterText, randString);	
	}

}





