package tests.regression;

import java.io.File;
import java.util.List;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import constants.Constants;
import init.DriverFactory;
import listener.ReportListener;
import pages.CommonPage;
import pages.FolderActionPage;
import pages.FileActionsPage;
import pages.LoginPage;
import pages.MyProfilePage;
import pages.RecentPage;
import pages.TrashSectionPage;
import testData.TestData;
import utils.FileOperations;
import utils.GenericMethods;

public class RecentTabTests {

	SoftAssert softAssert;
	Logger log=null;
	public RemoteWebDriver driver;
	public DriverFactory driverFactory;

	Constants constants = new Constants();
	FileOperations fileOperations = new FileOperations();
	RecentPage recentPage = new RecentPage();
	TestData testDataObj= new TestData();
	CommonPage commonPage= new CommonPage();
	LoginPage loginPage=new LoginPage();
	FileActionsPage fileActionsPage = new FileActionsPage();
	FolderActionPage folderActionPage= new FolderActionPage();
	GenericMethods genericMethods=new GenericMethods();
	TrashSectionPage trashSectionPage=new TrashSectionPage();
	MyProfilePage myProfilePage=new MyProfilePage();


	String loginEmail=testDataObj.getUserLoginEmail();
	String loginpassword=testDataObj.getLoginPassword();
	int randInt=commonPage.generateRndmInt(driver);
	String createfolderName="TestFolder"+randInt;

	public String fileExactName;
	public String renamedFileName;
	String fileUploadPath=System.getProperty("user.dir")+File.separator +"testdata"+File.separator;

	//Bulk data file Path
	String fileAttachmentPath=System.getProperty("user.dir")+File.separator +"bulkData"+File.separator;
	String jpgFile=testDataObj.getJpgFile();
	String pdfFile=testDataObj.getPdfFile();
	String zipFile=testDataObj.getZipFile();
	String pngFile=testDataObj.getPngFile();
	
	RemoteWebDriver driverIncognito=null;


	@BeforeClass(alwaysRun = true)
	public void startUp() throws Exception 
	{
		log = Logger.getLogger(RecentTabTests.class);
		PropertyConfigurator.configure(constants.CONFIG_LOG4J_FILE_PATH);
		this.driverFactory = new DriverFactory();
		this.driver = DriverFactory.getDriver();
		DriverFactory.setDriverFactory(this.driverFactory);
		this.driver.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		log.info("URL is entered in browser");
		loginPage.loginIntoApp(driver, loginEmail, loginpassword);
	}


	@Test(description="User is able to Rename and Remove File Or Not",priority=1)
	public void renameAndRemoveFileFromRecentSection() throws Exception {
		log.info("renameAndRemoveFileFromRecentSection() Test Started");
		softAssert = new SoftAssert();
		fileExactName=pdfFile.trim().split("\\.")[0];

		//upload file into
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,pdfFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,pdfFile);
		commonPage.SelectSideBarMenu(driver, "Recent");
		commonPage.hardWait(2000);
//		List<String> allFileNames = fileActionsPage.getFileNamesInList(driver);
//		softAssert.assertTrue(allFileNames.contains(fileExactName), "FileName Doesnt Matched");
		String actualFileName=fileActionsPage.getFileName(driver, pdfFile);
		softAssert.assertTrue(actualFileName.contains(fileExactName),"File is not Uploaded");	
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, fileExactName, "Rename");
		renamedFileName = recentPage.enterNewValueInRenameTextBox(driver);
		recentPage.clickOnOkButtonFromRenameTextBox(driver);
		recentPage.waitForFileRenamedToastMsg(driver);	
		String newFileName=fileActionsPage.getFileName(driver, pdfFile);
		softAssert.assertTrue(newFileName.contains(renamedFileName),"FileName is not updated");	

		commonPage.SelectSideBarMenu(driver, "Recent");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver,renamedFileName,"Remove");
		recentPage.clickOnOkBtnFromDeletionPopUp(driver);
		String actualSuccessfullMsg=commonPage. getFlashMsg(driver);
		String expectedMsg=testDataObj.getExpectedFileTrashedMsg();
		softAssert.assertEquals(actualSuccessfullMsg, expectedMsg, "File Trashed Successfully Msg is not As Expected");
		List<String> allFilesNames = fileActionsPage.getAllFileNames(driver);
		softAssert.assertFalse(allFilesNames.contains(renamedFileName),"File is not removed from recent section");
		commonPage.hardWait(2000);
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();	
//		ReportListener.logToReport("Verified renameAndRemoveFileFromRecentSection() Tests");	
		log.info("renameAndRemoveFileFromRecentSection() Test Completed");
	}

	@Test(description="User is able to Add To Starred",priority=2)
	public void addToStarredFromRecentSection() throws Exception {
		log.info("addToStarredFromRecentSection() Test Started");
		softAssert = new SoftAssert();
		fileExactName=zipFile.trim().split("\\.")[0];

		//upload file into
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,zipFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,zipFile);
		commonPage.SelectSideBarMenu(driver, "Recent");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, fileExactName, "Add to Starred");
		recentPage.waitForAddToStarredToastMsg(driver);
		String firstFileName = fileActionsPage.getFirstFileName(driver);
		commonPage.SelectSideBarMenu(driver, "Starred");
		commonPage.WaitForLogo(driver);
		recentPage.waitForFirstElementOfTable(driver);
		List<String> allFileNames = fileActionsPage.getFileNamesInList(driver);
		softAssert.assertEquals(firstFileName, allFileNames.get(0), "Starred File Doesnt Matched");	

		//Remove Uploaded File
		fileActionsPage.deleteUploadedFile(driver,zipFile, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();	
//	ReportListener.logToReport("Verified addToStarredFromRecentSection() Tests");	
		log.info("addToStarredFromRecentSection() Test Completed");

	}

	@Test(description="User is able to Set Expiry",priority=3)
	public void setExpiryFromRecentSection() throws Exception {
		log.info("setExpiryFromRecentSection() Test Started");
		softAssert = new SoftAssert();

		fileExactName=jpgFile.trim().split("\\.")[0];

		//upload file into
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,jpgFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,jpgFile);
		commonPage.SelectSideBarMenu(driver, "Recent");
		commonPage.WaitForLogo(driver);
		recentPage.waitForFirstElementOfTable(driver);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, fileExactName, "Set Expiry");
		fileActionsPage.clickOnSetExpiryCheckBox(driver);
		Thread.sleep(1000);
		fileActionsPage.clickOnEnterDateField(driver);
		fileActionsPage.selectDateFromDatePicker(driver,4);
		fileActionsPage.clickOnSaveChangesBtn(driver);
		//Verify Successful Msg
		String actualSuccessfullMsg=commonPage. getFlashMsg(driver);
		String expectedSuccesfullMsg=testDataObj.getExpectedFileSetExpiryMsg();	
		softAssert.assertEquals(actualSuccessfullMsg, expectedSuccesfullMsg, "File Expiry Date Set Succesfully Msg is not As Expected");

		//Remove Uploaded File
		fileActionsPage.deleteUploadedFile(driver,jpgFile, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();	
//		ReportListener.logToReport("Verified setExpiryFromRecentSection() Tests");	
		log.info("setExpiryFromRecentSection() Test Completed");
	}

	@Test(description="User is able to Change Status",priority=4)
	public void changeStatusFromRecentSection() throws Exception {
		log.info("changeStatusFromRecentSection() Test Started");
		softAssert = new SoftAssert();
		fileExactName=zipFile.trim().split("\\.")[0];

		//upload file into
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,zipFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,zipFile);
		commonPage.SelectSideBarMenu(driver, "Recent");
		fileActionsPage.changeStatusForFile(driver, fileExactName,"Approved");
		commonPage.hardWait(2000);
		String actualSuccessfullMsg=commonPage.getFlashMsg(driver);
		String expectedMsg=testDataObj.getExpectedStatusChangeMsg();
		softAssert.assertEquals(actualSuccessfullMsg, expectedMsg, "Status Changed Succesfully Msg is not As Expected");
		String actualStatus = fileActionsPage.checkStatusForFile(driver, fileExactName);
		softAssert.assertEquals(actualStatus, "Approved", "Status Doesn't Matched");

		//Remove Uploaded File
		fileActionsPage.deleteUploadedFile(driver,zipFile,"Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();	
//		ReportListener.logToReport("Verified changeStatusFromRecentSection() Tests");	
		log.info("changeStatusFromRecentSection() Test Completed");
	}

	@Test(description="User is able to Preview",priority=5)
	public void previewFromRecentSection() throws Exception {
		log.info("previewFromRecentSection() Test Started");
		softAssert = new SoftAssert();
		fileExactName=pdfFile.trim().split("\\.")[0];

		//upload file into
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,pdfFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,pdfFile);
		commonPage.SelectSideBarMenu(driver, "Recent");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, fileExactName, "Preview");
		commonPage.hardWait(3000);
		int actualWindowsSize = commonPage.getWindowsCount(driver);
		softAssert.assertEquals(actualWindowsSize, 2, "Windows size doesn't matched");
		commonPage.closeExtraTab(driver);	
		commonPage.switchWindows(driver, 0);

		//Remove Uploaded File
		fileActionsPage.deleteUploadedFile(driver,pdfFile, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();	
//		ReportListener.logToReport("Verified previewFromRecentSection() Tests");	
		log.info("previewFromRecentSection() Test Completed");
	}

	@Test(description="User is able to Move File into folder From Recent Section",priority=6)
	public void moveFileToFolderFromRecentSection() throws Exception {
		log.info("moveFileToFolderFromRecentSection() Test Started");
		softAssert = new SoftAssert();
		String uploadedFileName=testDataObj.getImageNameForRecentSection();
		fileExactName=uploadedFileName.trim().split("\\.")[0];

		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");	
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Folder");
		commonPage.enterName(driver, createfolderName);
		folderActionPage.clickOnCreateBtn(driver);
		String actualMsg=commonPage.getFlashMsg(driver);
		String expectedMsg=testDataObj.getExpectedFolderCreatedMsg();
		softAssert.assertEquals(actualMsg, expectedMsg, "Folder created Successfully Msg is not same as expected");
		List<String> allFoldersName = folderActionPage.checkIfNewFolderCreatedOrNot(driver, createfolderName);
		softAssert.assertTrue(allFoldersName.contains(createfolderName),"Folder doesn't get created");

		//upload file into
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileUploadPath,uploadedFileName);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileUploadPath,uploadedFileName);
		commonPage.SelectSideBarMenu(driver, "Recent");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, fileExactName, "Move File");
		folderActionPage.clickOnRequiredFolderAndMoveFile(driver, createfolderName);
		commonPage.SelectSideBarMenu(driver, "My Documents");	
		commonPage.hardWait(2000);
		folderActionPage.openFolder(driver, createfolderName);
		commonPage.hardWait(2000);

		//verify File Name
		String actualFileName=fileActionsPage.getFileName(driver, uploadedFileName);
		softAssert.assertTrue(actualFileName.contains(fileExactName),"File Name Is Not Same As Expected.");	

		//Delete Folder
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.deleteUploadedFolder(driver,createfolderName, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();	
//		ReportListener.logToReport("Verified moveFileToFolderFromRecentSection() Tests");	
		log.info("moveFileToFolderFromRecentSection() Test Completed");
	}

	@Test(description="User is able to Delete File",priority=7)
	public void deleteFileFromRecentSection() throws Exception {
		log.info("deleteFileFromRecentSection() Test Started");
		softAssert = new SoftAssert();
		fileExactName=pngFile.trim().split("\\.")[0];

		//upload file into
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,pngFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,pngFile);
		String actualFileName=fileActionsPage.getFirstFileName(driver);
		commonPage.SelectSideBarMenu(driver, "Recent");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, fileExactName, "Remove");
		recentPage.clickOnOkBtnFromDeletionPopUp(driver);
		String actualSuccessfullMsg=commonPage.getFlashMsg(driver);
		String expectedMsg=testDataObj.getExpectedFileTrashedMsg();
		softAssert.assertEquals(actualSuccessfullMsg, expectedMsg, "File Trashed Successfully Msg is not As Expected");
		List<String> allFileNames = fileActionsPage.getAllFileNames(driver);
		softAssert.assertFalse(allFileNames.contains(actualFileName),"File is not removed from recent section");
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.hardWait(2000);
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
//		ReportListener.logToReport("Verified deleteFileFromRecentSection() Tests");	
		log.info("deleteFileFromRecentSection() Test Completed");
	}

	@Test(description="Share File From Recent Section",priority=8)
	public void ShareFileFromRecentSection() throws Exception {
		log.info("ShareFileFromRecentSection() Test Started");
		softAssert = new SoftAssert();
		fileExactName=pngFile.trim().split("\\.")[0];
		String sharedNoteMsg=testDataObj.getFileSharedNoteMsg();
		String inviteeEmail=testDataObj.getInviteeEmail();

		//upload file into
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,pngFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,pngFile);
		commonPage.SelectSideBarMenu(driver, "Recent");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, fileExactName, "Share");
		folderActionPage.enterInviteeName(driver, inviteeEmail);
		folderActionPage.clickOninvitePeopleHeading(driver);
		folderActionPage.enterSharedNote(driver, sharedNoteMsg);
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
	//	myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");

		//verify shared file on invitee side
		driverIncognito=folderActionPage.openNewIncognitoTab();
		driverIncognito.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driverIncognito, inviteeEmail, testDataObj.getInviteePassword());	
		commonPage.SelectSideBarMenu(driverIncognito, "Shared With Me");
		commonPage.hardWait(2000);
		String actualFileName=fileActionsPage.getFileName(driverIncognito, pngFile);
		softAssert.assertTrue(actualFileName.contains(fileExactName),"File Name Is Not Same As Expected.");	
		commonPage.closeCurrentWindow(driverIncognito);	
		//Delete Shared File
	//	loginPage.loginIntoApp(driver, loginEmail, loginpassword);
		commonPage.SelectSideBarMenu(driver, "Recent");
		fileActionsPage.deleteUploadedFile(driver,pngFile, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
//		ReportListener.logToReport("Verified ShareFileFromRecentSection() Tests");	
		log.info("ShareFileFromRecentSection() Test Completed");
	}


//	@AfterClass (alwaysRun = true)
	public void tearDown() 
	{
		this.driver.quit();
		this.driver = null;
	}
}
