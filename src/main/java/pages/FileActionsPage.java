package pages;

import java.io.File;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class FileActionsPage extends BasePage {

	//********************LOCATORS**********************//

	By setExpiryCheckBox=By.xpath("//span[contains(text(),'Never Expire')]");
	By statusChangeOptions=By.xpath("//td[contains(@class,'change-status')]");
	By dateField=By.xpath("//input[@placeholder='Enter Date']");
	By subMenuList=By.xpath("//ul[contains(@class,'ant-dropdown')]//li");
	By dateFieldTxt=By.xpath("//div[contains(@class,'ant-modal')]//input[@min]");
	By setBtn=By.xpath("//span[text()='Set']");
	By savechangesBtn=By.xpath("//div[contains(@class,'ant-modal')]//button[last()]");
	By myDocumentsContainerFolderList=By.xpath("//nz-list-item");
	By moveToBtn=By.xpath("//div[contains(@class,'ant-modal')]//button[last()]");
	By noFileOrFolderMsg=By.xpath("//div//h5");
	By arrowIcon=By.xpath("//nz-modal-container//i");
	By currentDirNameText=By.xpath("//div[contains(@class,'ant-modal')]//h5");
	By uploadingContainerCloseBtn=By.xpath("//i[@class='fe fe-x-circle p-cancel']");
	By tickMarkIcon = By.xpath("//i[contains(@class,'text-success')]");
	By newButton=By.xpath("//button//span[@class='btn-text']");
	By pageLoader=By.xpath("//div[contains(@class,'loader-text')]");
	By fileList=By.xpath("//tbody/tr[@draggable]");
	By copyLinkText=By.xpath("//input[@class='form-control']");
	By viewDetailsBtn=By.xpath("//span[@nztooltiptitle='View Details']");
	By activityTab=By.xpath("//div[text()='Activity']");
	By moreActionsIcon=By.xpath("//span[@nzplacement='bottomCenter']");
	By topBarFileMenuList=By.xpath("//div[contains(@class,'ant-dropdown')]//ul//li");
	By activityContainerCloseBtn=By.xpath("//i[contains(@class,'crossIcon')]");
	By disableVersionIcon=By.xpath("//button[contains(@class,'removeVersion')]");
	By closeBtn=By.xpath("//span[(text()='Close')]");
	By okBtn=By.xpath("//button[@type='submit']");
	By copyBtn=By.xpath("//button[contains(@class,'copy-btn')]");
	By fileName=By.xpath("//div[contains(@class,'text-ellipsis')]");
	By fileNameListOnCards=By.xpath("//div[contains(@class,'card-body')]");
	By statusChangeBtn=By.xpath("//button[text()='Change']");
	By okButton=By.xpath("//div[contains(@class,'ant-modal-body')]//button[text()='OK']");
	//******************************UNIT ACTIONS************************//

	/**Used for Uploading single file
	 * @param driver
	 * @param filePath
	 * @param fileName
	 */
	public void uploadFileAttachments(RemoteWebDriver driver,String filePath,String fileName){
		WebElement element= driver.findElement(By.xpath("//div[@class='ps-content']//following::input[@type='file' and @id='sidebar-file']"));
		element.sendKeys(filePath + File.separator + fileName);
	}


	//	public void updateFileRevision(RemoteWebDriver driver,String filePath,String fileName,String expFileName){
	//		List<WebElement> files=getWebElements(driver, fileNameList);
	//		for(WebElement file:files){
	//			if(file.getText().trim().contains(expFileName)) {
	//				WebElement element= driver.findElement(By.xpath("//div[contains(@class,'drop-menu')]//mat-icon[@svgicon='cloud-upload']//following::input[@type='file' ][1]"));
	//				element.sendKeys(filePath + File.separator + fileName);
	//				hardWait(3000);
	//			}
	//			
	//		}
	//		
	//
	//	}

	public void updateFileRevision(RemoteWebDriver driver,String filePath,String fileName){
		int i =0;
		List<WebElement> element= driver.findElements(By.xpath("//input[@type='file']"));
		try {
			for(WebElement ele:element) {
				i++;
				ele.sendKeys(filePath + File.separator + fileName);
				System.out.println("File upload : "+i+" time");
				hardWait(15000);
			}
		} catch (Exception e) {
			System.out.println("File is not upload : "+i+" time");
			hardWait(10000);
			// TODO: handle exception
		}

		//		element.click();
		//		try {
		//			Robot robot = new Robot();
		//			Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
		//			StringSelection stringSelection = new StringSelection(filePath+"\\"+fileName+".xls");
		//			clipboard.setContents(stringSelection, null);
		//			//control+V is for pasting...
		//			robot.keyPress(KeyEvent.VK_CONTROL);
		//			hardWait(1000);
		//			robot.keyPress(KeyEvent.VK_V);
		//			hardWait(1000);
		//			robot.keyRelease(KeyEvent.VK_V);
		//			hardWait(1000);
		//			robot.keyRelease(KeyEvent.VK_CONTROL);
		//			hardWait(1000);
		//			robot.keyPress(KeyEvent.VK_ENTER);
		//			hardWait(1000);
		//			robot.keyRelease(KeyEvent.VK_ENTER);
		//
		//		} catch (Exception e) {
		//			// TODO: handle exception
		//		}
		hardWait(3000);	
	}



	/**Used to UploadMultiple files
	 * @param driver
	 * @param filePath1
	 * @param fileName1
	 * @param filePath2
	 * @param fileName2
	 * @param filePath3
	 * @param fileName3
	 */
	public void uploadMultipleFileAttachments(RemoteWebDriver driver,String filePath1,String fileName1,String filePath2,String fileName2,String filePath3,String fileName3,String filePath4,String fileName4){
		//WebElement element= driver.findElement(By.xpath("(//span[contains(text(),'New')]//following::input[@type='file'])[1]"));
		WebElement element= driver.findElement(By.xpath("//div[@class='ps-content']//following::input[@type='file' and @id='sidebar-file']"));
		element.sendKeys(filePath1+ File.separator + fileName1+ "\n " + filePath2 + File.separator + fileName2+ "\n " + filePath3+ File.separator + fileName3+ "\n " + filePath4+ File.separator + fileName4);
		hardWait(6000);
	}


	/**
	 * @param driver
	 */
	public void clickOnSetExpiryCheckBox(RemoteWebDriver driver) {
		waitForElementVisibility(driver, setExpiryCheckBox);
		click(driver, setExpiryCheckBox);
	}

	/**
	 * @param driver
	 */
	public void clickOnEnterDateField(RemoteWebDriver driver) {
		waitForElementVisibility(driver, dateField);
		click(driver, dateField);
	}

	/**
	 * @param driver
	 */
	public void selectDateFromDatePicker(RemoteWebDriver driver,int dayDiffrence) {
		String currentDate=getCurrentDate("yyyy-MMM-dd");
		String futureDate=getFutureDate(driver, currentDate,dayDiffrence);
		selectDateFromCalender(driver, futureDate);
		clickOnSetBtn(driver);
	}

	/**
	 * @param driver
	 */
	public void clickOnSetBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, setBtn);
		click(driver, setBtn);
	}

	public void clickOnArrowIcon(RemoteWebDriver driver) {
		waitForElementVisibility(driver, arrowIcon);
		hardWait(2000);
		click(driver, arrowIcon);
	}


	public void clickOnOkButton(RemoteWebDriver driver) {
		waitForElementVisibility(driver, okBtn);
		click(driver, okBtn);
	}


	/**
	 * @param driver
	 */
	public void clickOnMoveToBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, moveToBtn);
		click(driver, moveToBtn);
	}


	/**
	 * @param driver
	 */
	public void clickOnDisableVersionBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, disableVersionIcon);
		click(driver, disableVersionIcon);
	}


	/**
	 * @param driver
	 */
	public void clickOnCloseBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, closeBtn);
		click(driver, closeBtn);
	}

	/**
	 * @param driver
	 */
	public void clickOnSaveChangesBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, savechangesBtn);
		click(driver, savechangesBtn);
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
	 */
	public void clickOnActivityContainerCloseBtn(RemoteWebDriver driver) {
		hardWait(3000);
		waitForElementVisibility(driver, activityContainerCloseBtn);
		click(driver, activityContainerCloseBtn);
	}


	/**
	 * @param driver
	 */
	public void clickOnCopyLinkBtn(RemoteWebDriver driver) {
		hardWait(1500);
		waitForElementVisibility(driver, copyBtn);
		click(driver, copyBtn);
	}

	/**
	 * @param driver
	 */
	public void clickOnUploadContainerCloseBtn(RemoteWebDriver driver,String filePath,String fileNames) {
		boolean status=checkIfElementIsClickable(driver, tickMarkIcon, 40);
		if(status==true) {
			hardWait(6000);
			waitForElementVisibility(driver, uploadingContainerCloseBtn);
			click(driver, uploadingContainerCloseBtn);
		}
		else {
			click(driver, uploadingContainerCloseBtn);
			clickOnNewButton(driver);
			uploadFileAttachments(driver, filePath, fileNames);
			hardWait(6000);
			waitForElementVisibility(driver, uploadingContainerCloseBtn);
			click(driver, uploadingContainerCloseBtn);
		}
	}

	/**
	 * @param driver
	 * @param expectedName
	 */
	public void clickOnParticularFile(RemoteWebDriver driver,String expectedFileName) {
		hardWait(3000);
		List<WebElement> allfileList=getWebElements(driver, fileName);
		waitForvisibilityOfAllElements(driver, allfileList);
		for(WebElement list:allfileList) {
			waitForElementVisibility(driver, list);
			if(list.getText().trim().contains(expectedFileName)) {
				list.click();
				break;
			}
		}
	}

	/**
	 * @param driver
	 * @param expectedName
	 */
	public void selectFiles(RemoteWebDriver driver,List<String>expectedFileNames) {
		hardWait(3000);
		int flag=0;
		Actions actions=new Actions(driver);
		List<WebElement> allfileList=getWebElements(driver, fileName);
		waitForvisibilityOfAllElements(driver, allfileList);
		for(WebElement list:allfileList) {
			waitForElementVisibility(driver, list);
			if(list.getText().trim().contains(expectedFileNames.get(flag))) {			
				actions.keyDown(Keys.LEFT_CONTROL).click(list).keyUp(Keys.LEFT_CONTROL).build().perform();
				flag++;
			}
			if(flag==expectedFileNames.size()) {
				break;
			}
		}	
	}

	public void rightClickOnParticularFileAndSelectOption(RemoteWebDriver driver,String expectedFileName,String expectedOption) {
		waitForElementInVisibility(driver, pageLoader,10);
		hardWait(2000);
		Actions actions = new Actions(driver);
		List<WebElement> allfileList=getWebElements(driver, fileName);
		waitForvisibilityOfAllElements(driver, allfileList);
		for(WebElement list:allfileList) {
			waitForElementVisibility(driver, list);
			if(list.getText().trim().contains(expectedFileName.trim().split("\\.")[0])) {
				actions.contextClick(list).perform();
				hardWait(2000);
				List<WebElement> allValues=getWebElements(driver, subMenuList);
				waitForvisibilityOfAllElements(driver, allValues);
				for(WebElement value:allValues) {
					waitForElementVisibility(driver, value);
					if(value.getText().trim().equals(expectedOption)) {
						hardWait(2000);
						value.click();
						break;
					}
				}
				break;
			}
		}
	}

	public void SelectMulitpleFiles(RemoteWebDriver driver,String expectedFile1,String expectedFile2,String expectedFile3,String expectedOption) {
		clickOnParticularFile(driver, expectedFile1);
		clickOnParticularFile(driver, expectedFile2);
		rightClickOnParticularFileAndSelectOption(driver, expectedFile3, expectedOption);	
	}

//	/**
//	 * @param driver
//	 * @param expectedName
//	 */
//	public void rightClickOnParticularFile(RemoteWebDriver driver,String expectedFileName) {
//		waitForElementInVisibility(driver, pageLoader);
//		hardWait(2000);
//		Actions actions = new Actions(driver);
//		List<WebElement> allfileList=getWebElements(driver, fileName);
//		waitForvisibilityOfAllElements(driver, allfileList);
//		for(WebElement list:allfileList) {
//			waitForElementVisibility(driver, list);
//			if(list.getText().trim().contains(expectedFileName.trim().split("\\.")[0])) {	
//				hardWait(2000);
//				//	list.click();
//				actions.contextClick(list).build().perform();
//				break;
//
//			}
//		}
//	}
//	//
//	//
//	//
//	/**
//	 * @param driver
//	 * @param text
//	 */
//	public void SelectMenuValue(RemoteWebDriver driver,String text) {
//		waitForElementInVisibility(driver, pageLoader);
//		List<WebElement> allValues=getWebElements(driver, subMenuList);
//		waitForvisibilityOfAllElements(driver, allValues);
//		for(WebElement value:allValues) {
//			waitForElementVisibility(driver, value);
//			if(value.getText().trim().equals(text)) {
//				waitForElementClickability(driver, value);
//				hardWait(2000);
//				value.click();
//				break;
//			}
//		}
//
//	}



	public void viewFile(RemoteWebDriver driver,String expectedFileName) {
		hardWait(5000);
		Actions actions = new Actions(driver);
		List<WebElement> allfileList=getWebElements(driver, fileNameListOnCards);
		waitForvisibilityOfAllElements(driver, allfileList);
		for(WebElement list:allfileList) {
			waitForElementVisibility(driver, list);
			if(list.getText().trim().contains(expectedFileName)) {
				actions.doubleClick(list).build().perform();
				break;
			}
		}
	}

	/**
	 * @param driver
	 * @param expectedName
	 */
	public void selectFileActionsMenufromTopBar(RemoteWebDriver driver,String expectedMenuName) {
		hardWait(3000);
		List<WebElement> allMenuList=getWebElements(driver, topBarFileMenuList);
		waitForvisibilityOfAllElements(driver, allMenuList);
		for(WebElement list:allMenuList) {
			waitForElementVisibility(driver, list);
			if(list.getText().trim().equals(expectedMenuName)) {
				list.click();
				break;
			}
		}
	}

	/**
	 * @param driver
	 * @param expectedName
	 */
	public void ChangeFileStatusFromTopBar(RemoteWebDriver driver,String expectedStatusName) {
		hardWait(5000);
		click(driver, By.xpath("//div[contains(@class,'ant-modal-body')]//nz-select-arrow"));	
		hardWait(2500);
		List<WebElement> allMenuList=getWebElements(driver,By.xpath("//div/nz-option-item/div"));
		waitForvisibilityOfAllElements(driver, allMenuList);
		for(WebElement list:allMenuList) {
			waitForElementVisibility(driver, list);
			if(list.getText().trim().equals(expectedStatusName)) {
				list.click();
				break;
			}
		}
	}



	/**
	 * @param driver
	 * @param expectedName
	 */
	public void selectFileAndClickOnMoreActions(RemoteWebDriver driver,String expectedFileName) {
		hardWait(3000);
		List<WebElement> allfileList=getWebElements(driver, fileName);
		waitForvisibilityOfAllElements(driver, allfileList);
		for(WebElement list:allfileList) {
			waitForElementVisibility(driver, list);
			if(list.getText().trim().contains(expectedFileName)) {
				list.click();
				hardWait(1500);
				break;
			}
		}
		click(driver, moreActionsIcon);
	}

	public void clickOnMoreActionsBtn(RemoteWebDriver driver) {
		hardWait(1000);
		waitForElementVisibility(driver, moreActionsIcon);
		click(driver, moreActionsIcon);
	}


	/**
	 * @param driver
	 */
	public void closeMultipleFileUploadContainerCloseBtn(RemoteWebDriver driver) {
		hardWait(4000);
		waitForElementVisibility(driver, uploadingContainerCloseBtn);
		click(driver, uploadingContainerCloseBtn);
	}

	public int getSizeOfTickMarkIcon(RemoteWebDriver driver){
        int Size= getWebElements(driver, tickMarkIcon).size();
		return Size;
	}

	/**Used For Selecting Folder Name from Document Container
	 * @param driver
	 * @param expectedFolderName
	 */
	public void selectFolderNameFromDocumentContainer(RemoteWebDriver driver,String expectedFolderName) {
		hardWait(4000);	
		List<WebElement> allfolderList=getWebElements(driver,myDocumentsContainerFolderList);
		waitForvisibilityOfAllElements(driver, allfolderList);
		for(WebElement list:allfolderList) {
			waitForElementVisibility(driver, list);
			if(list.getText().trim().equals(expectedFolderName)) {
				list.click();
				break;
			}
		}
	}

	public void goToActivityTab(RemoteWebDriver driver,String expectedFileName) {
		clickOnParticularFile(driver, expectedFileName);
		waitForElementVisibility(driver, viewDetailsBtn);		
		click(driver, viewDetailsBtn);
		hardWait(3000);
		waitForElementVisibility(driver, activityTab);		
		click(driver, activityTab);

	}

	public void SelectCopyLinkOption(RemoteWebDriver driver,String expectedText) {
		hardWait(3000);
		WebElement ele=getWebElement(driver, By.xpath("//span[@class='shareableLink']/..//nz-select-arrow"));
		ele.click();
		List<WebElement> element=getWebElements(driver, By.xpath("//nz-option-item//div"));
		for(WebElement e:element){
			if(e.getText().trim().equals(expectedText)) {
				e.click();
				break;
			}

		}
	}

	public void changeStatusForFile(RemoteWebDriver driver,String expectedFilename,String expectedStatusName) {
		hardWait(2000);
		List<WebElement> allfolderList=getWebElements(driver, fileName);
		waitForvisibilityOfAllElements(driver, allfolderList);
		for(WebElement list:allfolderList) {
			if(list.getText().trim().contains(expectedFilename)) {
				scrollToElement(driver, list);
				list.findElement(By.xpath("//td[contains(@class,'change-status text-center ant-table-cell')]//span")).click();
				hardWait(3000);
				List<WebElement> allStatuses = getWebElements(driver,By.xpath("//div[contains(@class,'ant-dropdown')]//ul/li"));
				for(WebElement status : allStatuses) {
					waitForElementVisibility(driver, status);
					String actualStatusName = status.getText().trim();
					if(actualStatusName.equalsIgnoreCase(expectedStatusName)) {
						status.click();
						break;
					}
				}
			}
			break;
		}		
	}


	public String checkStatusForFile(RemoteWebDriver driver,String expectedFilename) {
		hardWait(1500);
		List<WebElement> allfolderList=getWebElements(driver, fileName);
		String actualStatus = null;
		waitForvisibilityOfAllElements(driver, allfolderList);
		for(WebElement list:allfolderList) {
			if(list.getText().trim().contains(expectedFilename.trim().split("\\.")[0])) {
				actualStatus = list.findElement(By.xpath("//td[contains(@class,'change-status')]")).getText();
				break;
			}
		}
		return actualStatus;		
	}

	public void deleteMultipleFiles(RemoteWebDriver driver,ArrayList<String>expOptionValues,String expectedOption) {
		int flag=0;
		for(int i=0;i<=expOptionValues.size();i++) {
			Actions actions = new Actions(driver);
			List<WebElement> allfileList=getWebElements(driver, fileName);
			waitForvisibilityOfAllElements(driver, allfileList);
			for(WebElement list:allfileList) {
				waitForElementVisibility(driver, list);
				System.out.println("value is"+expOptionValues.get(flag));
				if(list.getText().trim().contains(expOptionValues.get(flag))) {	
					System.out.println("*****************");
					hardWait(2000);
					actions.contextClick(list).build().perform();
					hardWait(2000);
					List<WebElement> allValues=getWebElements(driver, subMenuList);
					waitForvisibilityOfAllElements(driver, allValues);
					for(WebElement value:allValues) {
						waitForElementVisibility(driver, value);
						if(value.getText().trim().equals(expectedOption)) {
							waitForElementClickability(driver, value);
							hardWait(2000);
							value.click();
							clickOnOkButton(driver);
							flag++;
							System.out.println("flag ki value increase hui"+flag);
						}	
					}
				}
				System.out.println("&&&&&&&&&&&&&&&&&& out");
				if(flag==expOptionValues.size()) {
					System.out.println("flag ki value hai"+flag);
					break;
				}
			}
		}
	}

	public void deleteUploadedFile(RemoteWebDriver driver,String expectedFileName,String expectedMenuValue)
	{
		rightClickOnParticularFileAndSelectOption(driver, expectedFileName, expectedMenuValue);
		click(driver,okButton);
		hardWait(2000);
		
	
	}

	public void deleteUploadedFiles(RemoteWebDriver driver,String expectedSideBarMenu,String expectedFileName,String expectedMenuValue) {
		rightClickOnParticularFileAndSelectOption(driver, expectedFileName, expectedMenuValue);
		clickOnOkButton(driver);
		hardWait(1000);
	}

	public void deleteAllUploadedWebProof(RemoteWebDriver driver,String expectedSideBarMenu,String expectedFileName,String expectedMenuValue) {
		int size=getWebElements(driver, fileName).size();
		for(int i=0;i<size;i++) {
			//deleteUploadedFile(driver, expectedSideBarMenu, expectedFileName, expectedMenuValue);
			//	hardWait(2000);
			waitForElementInVisibility(driver, pageLoader,10);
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
								hardWait(2000);
								value.click();
								clickOnOkButton(driver);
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

	//*******************GET METHODS************//

	/**
	 * @param driver
	 * @return
	 */
	public String getNoFileOrFolderMsg(RemoteWebDriver driver) {
		waitForElementVisibility(driver, noFileOrFolderMsg);
		return getText(driver, noFileOrFolderMsg);
	}


	/**
	 * @param driver
	 * @return
	 */
	public String getCurrentDirectoryName(RemoteWebDriver driver) {
		waitForElementVisibility(driver, currentDirNameText);
		return getText(driver, currentDirNameText);
	}

	/**
	 * @param driver
	 * @return
	 */
	public String getEnteredDate(RemoteWebDriver driver) {
		return getWebElement(driver, dateFieldTxt).getAttribute("value").trim();

	}

	/**
	 * @param driver
	 * @throws ParseException 
	 */
	public String getFutureDate(RemoteWebDriver driver) throws ParseException {
		String currentDate=getCurrentDate("dd MMM yyyy");
		String futureDate=getFutureDate(driver, currentDate, 5);
		String convertedDate=convertDatetoAnotherformat(driver, currentDate, futureDate);
		return convertedDate;
	}

	/**Used to get File Name
	 * @param driver
	 * @param expectedName
	 * @return
	 */
	public String getFileName(RemoteWebDriver driver,String expectedName) {	
		waitForElementInVisibility(driver, pageLoader,10);
		hardWait(3000);	
		String fileNames=null;
		List<WebElement> allfileList=getWebElements(driver, fileName);
		waitForvisibilityOfAllElements(driver, allfileList);
		for(WebElement list:allfileList) {
			waitForElementVisibility(driver, list);
			if(list.getText().trim().contains(expectedName.replace(".", ",").split(",")[0])){
				fileNames=list.getText().trim();
				break;
			}
		}
		return fileNames;
	}



	public List<String> getAllFileNames(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, pageLoader,10);
		hardWait(3000);
		List<WebElement> allfolderList=getWebElements(driver, fileName);
		List<String> options = new ArrayList<>();
		hardWait(2000);
		for(WebElement folders : allfolderList) {
			String folder = folders.getText().trim();
			options.add(folder);
		}
		return options;
	}


	/**
	 * @param driver
	 * @return
	 */
	public int getCountOFFilesInFolder(RemoteWebDriver driver) {
		hardWait(2000);
		List<WebElement> allFileLists=getWebElements(driver, fileList);
		int totalSize=allFileLists.size();
		return totalSize;

	}

	public List<String> getFileNamesInList(RemoteWebDriver driver) {
		hardWait(2000);
		waitForElementInVisibility(driver,By.xpath("//div[contains(@class,'loader-text')]"),30);
		List<String> options = new ArrayList<>();
		List<WebElement> allfolderList=getWebElements(driver, fileName);
		waitForvisibilityOfAllElements(driver, allfolderList);
		for(WebElement list:allfolderList) {
			waitForElementVisibility(driver, list);
			String fileName = list.getText().trim();
			options.add(fileName);
		}
		return options;
	}

	public List<String> getFileNames(RemoteWebDriver driver) {
		hardWait(2000);
		List<String> options = new ArrayList<>();
		List<WebElement> allfolderList=getWebElements(driver, fileName);
		waitForvisibilityOfAllElements(driver, allfolderList);
		for(WebElement list:allfolderList) {
			waitForElementVisibility(driver, list);
			String fileName = list.getText().trim();
			options.add(fileName);
		}
		return options;
	}

	public String getFirstFileName(RemoteWebDriver driver) {
		hardWait(2000);
		String firstFileName = getWebElements(driver, fileName).get(0).getText();
		return firstFileName;
	}

	public static<T> List<String> getreverseList(List<String> list)
	{
		List<String> reverse = new ArrayList<>(list);
		Collections.reverse(reverse);
		return reverse;
	}
	
	public void clickOnChangeBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, statusChangeBtn);
		click(driver, statusChangeBtn);
	}
}




