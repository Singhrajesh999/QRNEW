package pages;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class CommonPage extends BasePage{


	//*********************Locators*******************//

	By newNameField=By.xpath("//div//input[@placeholder='Enter new name']");
	By fileName=By.xpath("//div[contains(@class,'text-ellipsis')]");
	By sideBarMenu=By.xpath("//div[@class='menuOuter']//ul//li");
	By viewDetailsBtn=By.xpath("//span[contains(@class,'view-details')]");
	By newButton=By.xpath("//button[@nztooltiptitle='New']");
	By dropDownField=By.xpath("//ul[contains(@class,'newDropdownMenu')]//li");
	By folderList=By.xpath("//span[@class='fo-name']");
	By logoElement=By.className("logo");
	By subMenuList=By.xpath("//ul[contains(@class,'ant-dropdown')]//li");
	By flashMsg=By.xpath("//div[contains(@class,'notification-notice-description')]");
	By toastMsg=By.xpath("//div[contains(@class,'ant-notification-notice-description')]");
	By dialogueContainerHeading=By.xpath("//div[@class='ant-modal-title']");
	By tableList=By.xpath("//nz-table-inner-scroll");
	By documentHeaderList=By.xpath("tr/th[not(contains(@class,'fileVersion')) and not(contains(@class,'proofTd'))]");
	By createBtn=By.xpath("//div//button[text()='Create']");
	By profileNameTxt=By.xpath("//h3[contains(@class,'heading mb')]");
	By pageHeadingTxt=By.xpath("//span[contains(@class,'heading')]");
	By OkBtn = By.xpath("//button[@type='submit']");
	By myDocumentsText = By.xpath("//span[contains(@class,'heading') and text()]");
	By tableRows = By.xpath("//tbody//tr[@draggable]");
	By workSpaceOptions = By.xpath("//div[@role='menu']//span");
	By workspaceList = By.xpath("//span[@class='fo-name workspace']");
	By shareContainerIncludeList=By.xpath("//div[contains(@class,'share-right')]//mat-chip//span");
	By firstElementOfTable = By.xpath("//tbody//td[1]");
	By alertBoxMsg=By.xpath("//mat-dialog-container//p");
	By storageDataText=By.xpath("//p[@class='margin-left']");
	By workSpaceList=By.xpath("//span[@class='fo-name workspace']");
	By pageLoader=By.xpath("//div[contains(@class,'loader-text')]");
	By listView=By.cssSelector("mat-icon[mattooltip='List view']");
	By refreshBtn=By.xpath("//mat-icon[@mattooltip='Refresh']");
	By shareBtn=By.xpath("//span[contains(@class,'quick-share')]");


	//****************UNIT ACTIONS**********************//

	public void waitforFirstTableData(RemoteWebDriver driver) {
		waitForElementVisibility(driver, firstElementOfTable);
	}

//	/**Used for clicking on Side Bar Menu
//	 * @param driver 
//	 * @param text
//	 */
//	public void SelectSideBarMenu(RemoteWebDriver driver,String expSideBarMenu) {
//	//	waitForElementInVisibility(driver, pageLoader,50);
//		hardWait(2000);
//		List<WebElement> allValues=getWebElements(driver, sideBarMenu);
//		waitForvisibilityOfAllElements(driver, allValues);
//		for(WebElement value:allValues) {
//			waitForElementVisibility(driver, value);
//			if(value.getText().trim().contains(expSideBarMenu)) {
//				System.out.println("Value is"+value.getText().trim());
//				if(value.findElements(By.xpath("div[@class='d-flex top-level']//a")).size()>0) {
//					waitForElementClickability(driver, value);
//					hardWait(2000);
//					value.findElement(By.xpath("div[@class='d-flex top-level']//a")).click();
//					waitForElementInVisibility(driver, pageLoader,20);
//					//	pageRefresh(driver);
//					clickChangeToListView(driver);
//			//		clickOnRefreshIcon(driver);
//					hardWait(2000);
//					break;
//				}
//				else {
//					waitForElementClickability(driver, value);
//					hardWait(2000);
//					value.click();
//					waitForElementInVisibility(driver, pageLoader,50);
//					clickChangeToListView(driver);
//					//		pageRefresh(driver);
//			//		clickOnRefreshIcon(driver);
//					hardWait(2000);
//					break;
//				}
//			}
//		}
//	}

	/**Used for clicking on Side Bar Menu
	 * @param driver 
	 * @param text
	 */
	public void SelectSideBarMenu(RemoteWebDriver driver,String expSideBarMenu) {
		hardWait(3000);
		List<WebElement> allValues=getWebElements(driver, sideBarMenu);
		for(WebElement value:allValues) {
			if(value.getText().trim().contains(expSideBarMenu)) {	
					waitForElementClickability(driver, value);
					hardWait(3000);
					value.click();
					hardWait(1500);
					break;
				}
			}
		}
	

	
	
	/**
	 * @param driver
	 */
	public void clickOnCreateBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, createBtn);
		click(driver, createBtn);
		hardWait(2000);
	}
	

	/**
	 * @param driver
	 */
	public void clickOnShareBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, shareBtn);
		click(driver, shareBtn);
	}

	public void clickOnRefreshIcon(RemoteWebDriver driver) {
		if(getWebElements(driver,refreshBtn).size()>0) {
			if(checkIfElementIsClickable(driver,refreshBtn,5)) {
				click(driver,refreshBtn);
			}
			hardWait(2000);
		}

	}

	/**
	 * @param driver
	 */
	public void ClickOnViewDetailBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, viewDetailsBtn);
		click(driver, viewDetailsBtn);
	}

	/**
	 * @param driver
	 */
	public void clickOnNewButton(RemoteWebDriver driver) {
		hardWait(3000);
		waitForElementVisibility(driver, newButton);
		click(driver, newButton);
	}

	/**
	 * @param driver
	 * @param text
	 */
	public void SelectNewBtnMenuValue(RemoteWebDriver driver,String text) {
		hardWait(2000);
		List<WebElement> allValues=getWebElements(driver, dropDownField);
		waitForvisibilityOfAllElements(driver, allValues);
		hardWait(2000);
		for(WebElement value:allValues) {
			waitForElementVisibility(driver, value);
			if(value.getText().trim().contains(text)) {
				waitForElementClickability(driver, value);
				hardWait(1000);
				value.click();
				break;
			}
		}
	}



	public void WaitForLogo(RemoteWebDriver driver) {
		waitForElementVisibility(driver, logoElement);	
		clickChangeToListView(driver);
		hardWait(2000);
	}


	/**
	 * @param driver
	 * @param folderOrFileName
	 */
	public void enterName(RemoteWebDriver driver,String folderOrFileName) {
		waitForElementVisibility(driver, newNameField);
		enterData(driver, newNameField, folderOrFileName);
	}



	/**
	 * @param driver
	 */
	public void clickOnNewPlusIcon(RemoteWebDriver driver) {	
		waitForElementVisibility(driver, newButton);
		waitForElementClickability(driver, newButton);
		hardWait(2000);
		click(driver, newButton);
	}


	public void deleteAllUploadedWebProof(RemoteWebDriver driver,String expectedSideBarMenu,String expectedFileName,String expectedMenuValue) {
		int size=getWebElements(driver, fileName).size();
		for(int i=0;i<size;i++) {
			waitForElementInVisibility(driver, pageLoader,20);
			hardWait(2000);
			Actions actions = new Actions(driver);
			if(getWebElements(driver, fileName).size()>0) {
			List<WebElement> allfolderList=getWebElements(driver, fileName);
			waitForvisibilityOfAllElements(driver, allfolderList);
			for(WebElement list:allfolderList) {
				waitForElementVisibility(driver, list);
				if(list.getText().trim().contains(expectedFileName)) {
					actions.contextClick(list).perform();
					hardWait(2000);
					List<WebElement> allValues=getWebElements(driver, subMenuList);
					waitForvisibilityOfAllElements(driver, allValues);
					for(WebElement value:allValues) {
						waitForElementVisibility(driver, value);
						if(value.getText().trim().equals(expectedMenuValue)) {
							waitForElementClickability(driver, value);
							hardWait(1000);
							value.click();
							click(driver, OkBtn);
							break;
						}
					}
				}
				break;
			}
			hardWait(2000);
			}	
		}
	}


		
	/**
	 * @param driver
	 * @param index
	 */
	public void switchWindows(RemoteWebDriver driver, Integer index) {
		hardWait(4000);
		try {
			Set<String> allWindows = driver.getWindowHandles();
			String[] windows = allWindows.toArray(new String[allWindows.size()]);
			driver.switchTo().window(windows[index]);
		} catch (Exception e) {
			System.out.println("Unexpected issue occurred in switching windows: " + e);
		}

	}

	public void closeExtraTab(RemoteWebDriver driver) {
		hardWait(3000);
		ArrayList<String> handles = new ArrayList<String>(driver.getWindowHandles());
		if (handles.size() > 1) {
			driver.switchTo().window(handles.get(1));
			driver.close();
			driver.switchTo().window(handles.get(0));
			hardWait(2000);
		}
	}

	public void closeCurrentWindow(RemoteWebDriver driver ) {
		hardWait(3000);
		driver.close();
	}

	/**
	 * @param driver
	 * @param text
	 */
	public void SelectMemberFromIncludeList(RemoteWebDriver driver,String expectedName) {
		hardWait(3000);
		List<WebElement> allIncludeMemberList=getWebElements(driver, shareContainerIncludeList);
		waitForvisibilityOfAllElements(driver, allIncludeMemberList);
		for(WebElement value:allIncludeMemberList) {
			waitForElementVisibility(driver, value);
			if(value.getText().trim().contains(expectedName)) {
				waitForElementClickability(driver, value);
				value.click();
				break;
			}
		}
	}

	public void waitForInvisibilityOfLoader(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, pageLoader,30);
		hardWait(2000);
	}


	//*************************GET METHODS***************************//

	/**for getting succesfull msg after every action
	 * @param driver
	 * @return
	 */
	public String getFlashMsg(RemoteWebDriver driver) {
		waitForElementVisibility(driver, flashMsg);
		return getText(driver, flashMsg);
	}



	/**for getting un-successfull msg after every action
	 * @param driver
	 * @return
	 */
	public String getToastMsg(RemoteWebDriver driver) {
		waitForInvisibilityOfLoader(driver);
		waitForElementVisibility(driver, toastMsg);
		hardWait(2000);
		return getText(driver, toastMsg);
	}

	/**Used For Generating Random String
	 * @param driver
	 * @return
	 */
	public String generateRndmString(RemoteWebDriver driver) {
		return getStringOnly(3);
	}

	/**Used For Generating Random Integer
	 * @param driver
	 * @return
	 */
	public int generateRndmInt(RemoteWebDriver driver) {
		return generateRandomNumber(3);
	}

	public String getDialogueContainerHeading(RemoteWebDriver driver) {
		waitForElementVisibility(driver, dialogueContainerHeading);
		return getText(driver, dialogueContainerHeading);
	}

	/**It is Used to Get All Table Values 
	 * @param driver
	 * @param headersName
	 * @return
	 */
	public List<String> getTableData(RemoteWebDriver driver,ArrayList<String> headersName) {	
		hardWait(2500);
		ArrayList<String> tableValue= new ArrayList<String>();
		int flag=0;
		List<WebElement> headersElements=getWebElement(driver, tableList).findElements(By.xpath("//thead"));
		List<WebElement> bodyElements=getWebElement(driver, tableList).findElements(By.xpath("//div[contains(@class,'ant-table-body')]"));
//		waitForvisibilityOfAllElements(driver, headersElements);
		for(WebElement headersElement:headersElements) {
			List<WebElement> tableHeaderElements=headersElement.findElements(By.xpath("tr/th"));
			for(int i=0;i<tableHeaderElements.size();i++) {
				waitForElementVisibility(driver, headersElement);
				if(tableHeaderElements.get(i).getText().trim().equals(headersName.get(flag))) {
					WebElement bodyElement=bodyElements.get(0).findElement(By.xpath("//tr[contains(@class,'ant-table-row')]//td["+(i+1)+"]"));
					tableValue.add(bodyElement.getText().trim());
					flag++;
				}
				if(headersName.size() == tableValue.size())
					break;
			}
		}
		return tableValue;
	}

	/**It is Used to Get All File Data
	 * @param driver
	 * @param headersName
	 * @return
	 */
	public List<String> getAllFileData(RemoteWebDriver driver,ArrayList<String> headersName) {	
		ArrayList<String> tableValue= new ArrayList<String>();
		int flag=0;
		List<WebElement> headersElements=getWebElement(driver, tableList).findElements(By.xpath("thead"));
		List<WebElement> bodyElements=getWebElement(driver, tableList).findElements(By.xpath("tbody"));

		waitForvisibilityOfAllElements(driver, headersElements);
		for(WebElement headersElement:headersElements) {

			List<WebElement> tableHeaderElements=headersElement.findElements(documentHeaderList);
			for(int i=0;i<tableHeaderElements.size();i++) {
				waitForElementVisibility(driver, headersElement);
				if(tableHeaderElements.get(i).getText().trim().equals(headersName.get(flag))) {
					WebElement bodyElement=bodyElements.get(0).findElement(By.xpath("tr/td[not(contains(@class,'fileVersion')) and not(contains(@class,'proofTd'))]["+(i+1)+"]"));
					tableValue.add(bodyElement.getText().trim());
					flag++;
				}
				if(headersName.size() == tableValue.size())
					break;
			}
		}
		return tableValue;
	}

	/**It is Used to Get All Document Data
	 * @param driver
	 * @param headersName
	 * @return
	 */
	public List<String> getAllDocumentData(RemoteWebDriver driver,ArrayList<String> headersName) {	
		ArrayList<String> tableValue= new ArrayList<String>();
		int flag=0;
		List<WebElement> headersElements=getWebElement(driver, tableList).findElements(By.xpath("thead"));
		List<WebElement> bodyElements=getWebElement(driver, tableList).findElements(By.xpath("tbody"));

		waitForvisibilityOfAllElements(driver, headersElements);
		for(WebElement headersElement:headersElements) {

			List<WebElement> tableHeaderElements=headersElement.findElements(documentHeaderList);
			for(int i=0;i<tableHeaderElements.size();i++) {
				waitForElementVisibility(driver, headersElement);
				if(tableHeaderElements.get(i).getText().trim().equals(headersName.get(flag))) {
					WebElement bodyElement=bodyElements.get(0).findElement(By.xpath("tr/td["+(i+1)+"]"));
					tableValue.add(bodyElement.getText().trim());
					flag++;
				}
				if(headersName.size() == tableValue.size())
					break;
			}
		}
		return tableValue;
	}

	public String getProfileName(RemoteWebDriver driver) {
		waitForElementVisibility(driver, profileNameTxt);
		hardWait(3000);
		return getText(driver, profileNameTxt);
	}

	/**
	 * @param driver
	 * @return
	 */
	public String getPageHeading(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, pageLoader,20);
		hardWait(2000);
		return getText(driver, pageHeadingTxt);
	}



	public int getWindowsCount(RemoteWebDriver driver) {
		hardWait(6000);
		Set<String> allWindows = driver.getWindowHandles();
		int windowsSize = allWindows.size();
		return windowsSize;
	}

	public int getLogoCount(RemoteWebDriver driver) {
		List<WebElement> logos = getWebElements(driver, logoElement);
		return logos.size();	
	}

	public String getMyDocumentsText(RemoteWebDriver driver) {
		return getText(driver, myDocumentsText).trim();
	}

	public int getCountOfTableRows(RemoteWebDriver driver) {
		List<WebElement> rows = getWebElements(driver, tableRows);
		return rows.size();
	}

	public void deleteParticularWorkspace(RemoteWebDriver driver,String expectedWorkspaceName,String expectedoption) {
		hardWait(2000);
		Actions actions = new Actions(driver);
		List<WebElement> allWorkspaces = getWebElements(driver, workspaceList);
		for(WebElement workspace : allWorkspaces) {
			String workspaceName = workspace.getText().trim();
			if(workspaceName.equalsIgnoreCase(expectedWorkspaceName)) {
				actions.contextClick(workspace).perform();
				hardWait(2000);
				List<WebElement> allOptions = getWebElements(driver, workSpaceOptions);
				for (WebElement option : allOptions) {
					String actual = option.getText().trim();
					if(actual.equalsIgnoreCase(expectedoption)) {
						option.click();
						hardWait(1000);
						click(driver, OkBtn);
						break;
					}

				}

			}
		}
	}

	public String getAlertBoxMsg(RemoteWebDriver driver) {
		waitForElementVisibility(driver, alertBoxMsg);
		return getText(driver, alertBoxMsg);
	}


	public Double getStorageData(RemoteWebDriver driver) {
		waitForElementVisibility(driver, storageDataText); 
		String StorageMemory= getText(driver, storageDataText);
		String storageData = StorageMemory.replaceAll("[^0-9.]", "").trim();	
		String StorageDataInString=(storageData.substring(0, storageData.length() - 2)).trim();
		Double d = Double.valueOf(StorageDataInString);
		return d;
	}


	public void clickChangeToListView(RemoteWebDriver driver) {
		hardWait(1000);
		if(getWebElements(driver, listView).size()>0) {
			if(checkIfElementIsClickable(driver, listView,5)) {
				click(driver, listView);
			}
		}
	}
}
