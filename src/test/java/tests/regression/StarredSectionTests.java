
package tests.regression;

import java.io.File;
import java.io.IOException;
import java.text.ParseException;
import java.util.List;

import org.apache.commons.configuration.ConfigurationException;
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

public class StarredSectionTests {
	SoftAssert softAssert;
	Logger log=null;
	public RemoteWebDriver driver;
	public DriverFactory driverFactory;

	
	Constants constants = new Constants();
	FileOperations fileOperations = new FileOperations();
	FolderActionPage folderActionPage= new FolderActionPage();
	TestData testDataObj= new TestData();
	CommonPage commonPage= new CommonPage();
	LoginPage loginPage=new LoginPage();
	FileActionsPage fileActionsPage= new FileActionsPage();
	GenericMethods genericMethods=new GenericMethods();
	RecentPage recentPage=new RecentPage();
	TrashSectionPage trashSectionPage=new TrashSectionPage();
	MyProfilePage myProfilePage=new MyProfilePage();


	String newFileName=testDataObj.getNewFileName();
	String randString=commonPage.generateRndmString(driver);
	int randInt=commonPage.generateRndmInt(driver);
	String loginEmail=testDataObj.getUserLoginEmail();
	String loginpassword=testDataObj.getLoginPassword();
	String folderName="TestFolder"+randInt;	
	String pdfFile=testDataObj.getPdfFile();

	public String fileExactName;
    String fileAttachmentPath=System.getProperty("user.dir")+File.separator +"bulkData"+File.separator;

	@BeforeClass(alwaysRun = true)
	public void loginIntoApp() throws Exception 
	{
		log = Logger.getLogger(StarredSectionTests.class);
		PropertyConfigurator.configure(constants.CONFIG_LOG4J_FILE_PATH);
		this.driverFactory = new DriverFactory();
		this.driver = DriverFactory.getDriver();
		DriverFactory.setDriverFactory(this.driverFactory);
		this.driver.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		log.info("URL is entered in browser");
		loginPage.loginIntoApp(driver, loginEmail, loginpassword);
	}

	
	@Test(description="Verify that User is able Add,Rename,Remove a File From Starred Section or not",priority=1)
	public void AddRenameRemoveFileFromStarredSection() {
		log.info("AddRenameRemoveFileFromStarredSection() Test Started");
		softAssert = new SoftAssert();
		String jpgFile=testDataObj.getJpgFile();
		 fileExactName=jpgFile.trim().split("\\.")[0];
		String newfileExactName=newFileName.trim().split("\\.")[0];

		//upload file and Add it into Starred Section
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,jpgFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,jpgFile);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, jpgFile,  "Add to Starred");
		String actualSuccessfullMsg=commonPage.getFlashMsg(driver);
		String expectedSuccesfullMsg=testDataObj.getExpectedFileStarredMsg();
		softAssert.assertEquals(actualSuccessfullMsg, expectedSuccesfullMsg, "File Starred Succesfully Msg is not As Expected");

		//Rename File
		commonPage.SelectSideBarMenu(driver, "Starred");
		commonPage.hardWait(2000);
		//verify File Name
		String actualFileName=fileActionsPage.getFileName(driver, jpgFile);
		softAssert.assertTrue(actualFileName.contains(fileExactName),"File Name Is Not Same As Expected.");	
		commonPage.hardWait(2000);
		int actualFileCountOnFolder=fileActionsPage.getCountOFFilesInFolder(driver);		
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, jpgFile,  "Rename");
		commonPage.enterName(driver, newFileName);
		folderActionPage.clickOnOKBtn(driver);
		String actualMsg=commonPage.getFlashMsg(driver);
		String expectedMsg=testDataObj.getExpectedFileRenamedMsg();
		softAssert.assertEquals(actualMsg, expectedMsg, "File Renamed Succesfully Msg is not As Expected");
		int expectedFileCountAfterRename=fileActionsPage.getCountOFFilesInFolder(driver);
		List<String> allFileNames = fileActionsPage.getAllFileNames(driver);
		softAssert.assertTrue(allFileNames.contains(newfileExactName),"Updated File name is not Expected");
		softAssert.assertEquals(actualFileCountOnFolder, expectedFileCountAfterRename, "File Count is not Same After Renaming the file");
		commonPage.SelectSideBarMenu(driver, "Starred");
		commonPage.hardWait(2000);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, newFileName,  "Remove from Starred");
		//Verify File is Removed From Starred Section or not
		List<String> allNames = fileActionsPage.getAllFileNames(driver);
		softAssert.assertFalse(allNames.contains(newfileExactName),"File is not Removed From Starred Section");

		//Remove Uploaded File
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver,newFileName, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
//		ReportListener.logToReport("Verified AddRenameRemoveFileFromStarredSection() Tests");	
		log.info("AddRenameRemoveFileFromStarredSection() Test Completed");
	}



	@Test(description="Verify That User Is able to Set Expiry On File From Starred Section Or Not",priority=2)
	public void SetExpiryDateOnFileFromStarredSection() throws InterruptedException {
		log.info("SetExpiryDateOnFileFromStarredSection() Test Started");
		softAssert = new SoftAssert();	
		String zipFile=testDataObj.getZipFile();

		
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,zipFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,zipFile);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver,zipFile,"Add to Starred");

		commonPage.SelectSideBarMenu(driver, "Starred");
		commonPage.hardWait(2000);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver,zipFile,"Set Expiry");
		fileActionsPage.clickOnSetExpiryCheckBox(driver);
		fileActionsPage.clickOnEnterDateField(driver);
		fileActionsPage.selectDateFromDatePicker(driver,4);
		fileActionsPage.clickOnSaveChangesBtn(driver);
		String actualSuccessfullMsg=commonPage.getFlashMsg(driver);
		String expectedSuccesfullMsg=testDataObj.getExpectedFileSetExpiryMsg();	
		softAssert.assertEquals(actualSuccessfullMsg, expectedSuccesfullMsg, "File Expiry Date Set Succesfully Msg is not As Expected");

		//Remove Uploaded File
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver,zipFile, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
//		ReportListener.logToReport("Verified SetExpiryDateOnFileFromStarredSection Tests");	
		log.info("SetExpiryDateOnFileFromStarredSection()Test Completed");
	}


	@Test(description="Verify that User is able to share file From Starred Section Or not",priority=3)
	public void ShareFileFromStarredSection() throws ConfigurationException, IOException {
		log.info("ShareFileFromStarredSection() Test Started");
		softAssert = new SoftAssert();	
		String pngFile=testDataObj.getPngFile();
		fileExactName=pngFile.trim().split("\\.")[0];
		String sharedNoteMsg=testDataObj.getFileSharedNoteMsg();
		String inviteeEmail=testDataObj.getInviteeEmail();

		//upload file and Add it into Starred Section
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,pngFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,pngFile);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.hardWait(2000);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver,pngFile,"Add to Starred");
		commonPage.SelectSideBarMenu(driver, "Starred");
		commonPage.hardWait(2000);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver,pngFile,"Share");
		folderActionPage.enterInviteeName(driver, inviteeEmail);
		folderActionPage.clickOninvitePeopleHeading(driver);
		folderActionPage.enterSharedNote(driver, sharedNoteMsg);
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
		myProfilePage.SelectProfileSubMenuValue(driver, "Logout");

		//verify shared file on invitee side
		loginPage.loginIntoApp(driver, inviteeEmail, testDataObj.getInviteePassword());
		commonPage.SelectSideBarMenu(driver, "Shared With Me");
		commonPage.hardWait(3000);

		String actualFileName=fileActionsPage.getFileName(driver, pngFile);
		softAssert.assertTrue(actualFileName.contains(fileExactName),"File Name Is Not Same As Expected.");	
		myProfilePage.SelectProfileSubMenuValue(driver, "Logout");

		//Delete Shared File
		loginPage.loginIntoApp(driver, loginEmail,loginpassword);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver,pngFile, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
//		ReportListener.logToReport("Verified ShareFileFromStarredSection Tests");	
		log.info("ShareFileFromStarredSection() Test Completed");
	}

	@Test(description="verify that User is able to Move file into folder From Starred Section or not",priority=4)
	public void MoveFileIntoFolderFromStarredSection() {
		log.info("MoveFileIntoFolderFromStarredSection() Test Started");
		softAssert = new SoftAssert();	
		fileExactName=pdfFile.replace(".", ",").split(",")[0];

		//Create Folder
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Folder");
		commonPage.enterName(driver, folderName);
		folderActionPage.clickOnCreateBtn(driver);

		//Uploading a File
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,pdfFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,pdfFile);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.hardWait(2000);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver,pdfFile,"Add to Starred");
		commonPage.SelectSideBarMenu(driver, "Starred");
		commonPage.pageRefresh(driver);
		String actualFileName=fileActionsPage.getFileName(driver, pdfFile);
		softAssert.assertTrue(actualFileName.contains(fileExactName),"File Name Is Not Same As Expected.");	

		//Select particular folder and move file into it.
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver,pdfFile,"Move File");
		fileActionsPage.selectFolderNameFromDocumentContainer(driver, folderName);
		fileActionsPage.clickOnMoveToBtn(driver);
		String actualSuccessfullMsg=commonPage.getFlashMsg(driver);
		softAssert.assertEquals(actualSuccessfullMsg, testDataObj.getExpectedFileMovedMsg(), "File Moved Succesfully Msg is not As Expected");

		//verify Moved file into that folder
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.hardWait(2000);
		folderActionPage.openFolder(driver, folderName);
		commonPage.hardWait(2000);
		softAssert.assertTrue(actualFileName.contains(fileExactName),"File Name Is Not Same As Expected.");	

		//Delete Folder
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.deleteUploadedFolder(driver,folderName, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
//		ReportListener.logToReport("Verified MoveFileIntoFolderFromStarredSection Tests");	
		log.info("MoveFileIntoFolderFromStarredSection() Test Completed");

	}

	@Test(description="verify that User is able to Delete File From Starred Section or not",priority=5)
	public void DeleteFileFromStarredSection() {

		log.info("DeleteFileFromStarredSection() Test Started");
		softAssert = new SoftAssert();	
		String jpgFile=testDataObj.getJpgFile();
		fileExactName=jpgFile.replace(".", ",").split(",")[0];

		//Uploading a File
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,jpgFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,jpgFile);

		//Add File Into Starred Section
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.hardWait(2000);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver,jpgFile,"Add to Starred");

		//Remove File From Starred Section
		commonPage.SelectSideBarMenu(driver, "Starred");
		commonPage.hardWait(2000);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver,jpgFile,"Remove");
		folderActionPage.clickOnOKBtn(driver);
		String actualSuccessfullMsg=commonPage.getFlashMsg(driver);
		softAssert.assertEquals(actualSuccessfullMsg, testDataObj.getExpectedFileTrashedMsg(), "File Trashed Succesfully Msg is not As Expected");

		//verify file is deleted or not.
		List<String> allFileNames = fileActionsPage.getAllFileNames(driver);
		softAssert.assertFalse(allFileNames.contains(jpgFile),"File is not removed from Starred section");

		commonPage.hardWait(2000);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.hardWait(2000);
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
//		ReportListener.logToReport("Verified DeleteFileFromStarredSection Tests");	
		log.info("DeleteFileFromStarredSection() Test Completed");
	}

	@Test(description="verify that User is able to Delete File From Starred Section or not",priority=6)
	public void PreviewFileFromStarredSection() {
		log.info("PreviewFileFromStarredSection() Test Started");
		softAssert = new SoftAssert();	
		String pngFile=testDataObj.getPngFile();
		fileExactName=pngFile.replace(".", ",").split(",")[0];

		//Uploading a File
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver,fileAttachmentPath,pngFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,pngFile);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.hardWait(2000);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver,pngFile,"Add to Starred");

		//Verify file on Starred Section
		commonPage.SelectSideBarMenu(driver, "Starred");
		commonPage.hardWait(2000);
		String actualFileName=fileActionsPage.getFileName(driver, pngFile);
		softAssert.assertTrue(actualFileName.contains(fileExactName),"File name is not same as expected");

		//Remove File From Starred Section
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver,pngFile,"Preview");
		int actualWindowsSize = commonPage.getWindowsCount(driver);
		softAssert.assertEquals(actualWindowsSize, 2, "Windows size doesn't matched");
		commonPage.closeExtraTab(driver);
		//Remove Uploaded File
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver,pngFile, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
//		ReportListener.logToReport("Verified PreviewFileFromStarredSection Tests");	
		log.info("PreviewFileFromStarredSection() Test Completed");
	}

	@Test(description="Add to Starred File From Shared With Me Section",priority=7)
	public void AddToStarredFromSharedWithMeSection() throws Exception {
		log.info("AddToStarredFromSharedWithMeSection() Test Started");
		softAssert = new SoftAssert();	
		String pngFile=testDataObj.getPngFile();
		String sharedNoteMsg=testDataObj.getFileSharedNoteMsg();
		String inviteeEmail=testDataObj.getInviteeEmail();
		fileExactName=pngFile.trim().split("\\.")[0];	

		//Uploading a File
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,pngFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,pngFile);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver,pngFile,"Share");

		folderActionPage.enterInviteeName(driver, inviteeEmail);
		folderActionPage.clickOninvitePeopleHeading(driver);
		folderActionPage.enterSharedNote(driver, sharedNoteMsg);
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
		myProfilePage.SelectProfileSubMenuValue(driver, "Logout");

		//verify shared file on invitee side
		driver.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driver, inviteeEmail, testDataObj.getInviteePassword());
		commonPage.SelectSideBarMenu(driver, "Shared With Me");
		commonPage.hardWait(2000);
		String actualFileName=fileActionsPage.getFileName(driver, pngFile);
		softAssert.assertTrue(actualFileName.contains(fileExactName),"File Name Is Not Same As Expected.");	
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver,pngFile,"Add to Starred");

		//verify File is Add to Starred Section
		commonPage.SelectSideBarMenu(driver, "Starred");
		commonPage.hardWait(3000);
		softAssert.assertTrue(actualFileName.contains(fileExactName),"File is not added to Starred Section");	
		myProfilePage.SelectProfileSubMenuValue(driver, "Logout");
		driver.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driver, loginEmail,loginpassword);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver,pngFile, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
//		ReportListener.logToReport("Verified AddToStarredFromSharedWithMeSection Tests");	
		log.info("AddToStarredFromSharedWithMeSection() Test Completed");
	}

	@Test(description="Change File Status From Starred Section",priority=8)
	public void ChangeFileStatusFromStarredSection() throws InterruptedException, ParseException {
		log.info("ChangeFileStatusFromStarredSection() Test Started");

		softAssert = new SoftAssert();	
		fileExactName=pdfFile.replace(".", ",").split(",")[0];

		//upload file 
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,pdfFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,pdfFile);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.hardWait(2000);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, pdfFile, "Add to Starred");

		//Change File Status From Starred Section
		commonPage.SelectSideBarMenu(driver, "Starred");
		commonPage.hardWait(2000);
		fileActionsPage.changeStatusForFile(driver, fileExactName, "Approved");
		String actualSuccessfullMsg=commonPage.getFlashMsg(driver);
		String expectedMsg=testDataObj.getExpectedStatusChangeMsg();
		softAssert.assertEquals(actualSuccessfullMsg, expectedMsg, "Status Changed Succesfully Msg is not As Expected");
		String actualStatus = fileActionsPage.checkStatusForFile(driver, fileExactName);
		softAssert.assertEquals(actualStatus, "Approved", "Status Doesn't Matched");

		//Remove Uploaded File
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver,pdfFile, "Remove");
		trashSectionPage.emptyTrashSection(driver);

		softAssert.assertAll();
//		ReportListener.logToReport("Verified ChangeFileStatusFromStarredSection() Tests");	
		log.info("ChangeFileStatusFromStarredSection() Test Completed");
	}

	@AfterClass (alwaysRun = true)
	public void tearDown() 
	{
		this.driver.quit();
		this.driver = null;
	}
}
