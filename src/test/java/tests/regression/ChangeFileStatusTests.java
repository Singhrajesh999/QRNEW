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
import pages.VideoProofingPage;
import testData.TestData;
import utils.FileOperations;

public class ChangeFileStatusTests {
	SoftAssert softAssert;
	Logger log=null;
	public RemoteWebDriver driver;
	public DriverFactory driverFactory;


	//Bulk data file Path
	String fileAttachmentPath=System.getProperty("user.dir")+File.separator +"bulkData"+File.separator;

	Constants constants = new Constants();
	FileOperations fileOperations = new FileOperations();
	TestData testDataObj= new TestData();
	CommonPage commonPage= new CommonPage();
	LoginPage loginPage=new LoginPage();
	FileActionsPage fileActionsPage= new FileActionsPage();
	RecentPage recentPage=new RecentPage();
	FolderActionPage folderActionPage= new FolderActionPage();
	TrashSectionPage trashSectionPage=new TrashSectionPage();
	MyProfilePage myProfilePage=new MyProfilePage();
	VideoProofingPage videoProofingPage=new VideoProofingPage();

	String loginEmail=testDataObj.getUserLoginEmail();
	String loginpassword=testDataObj.getLoginPassword();

	String sharedNoteMsg=testDataObj.getFileSharedNoteMsg();
	String inviteeEmail=testDataObj.getInviteeEmail();
	String inviteePassword=testDataObj.getInviteePassword();

	String pdfFile=testDataObj.getPdfFile();
	String pngFile=testDataObj.getPngFile();
	String jpgFile=testDataObj.getJpgFile();
	String zipFile=testDataObj.getZipFile();

	String fileExactName;
	RemoteWebDriver driverIncognito=null;

	@BeforeClass(alwaysRun = true)
	public void loginIntoApp() throws Exception 
	{
		log = Logger.getLogger(ChangeFileStatusTests.class);
		PropertyConfigurator.configure(constants.CONFIG_LOG4J_FILE_PATH);
		this.driverFactory = new DriverFactory();
		this.driver = DriverFactory.getDriver();
		DriverFactory.setDriverFactory(this.driverFactory);
		this.driver.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		log.info("URL is entered in browser");
		loginPage.loginIntoApp(driver, loginEmail, loginpassword);
	}

	@Test(description="Verify that User is able to Change File Status to approved or not",priority=1)
	public void ChangedFileStatusToApproved() {
		log.info("ChangedFileStatusToApproved() Test Started");
		softAssert = new SoftAssert();	
		String statusName=testDataObj.getApprovedStatusName();
		fileExactName=pdfFile.trim().split("\\.")[0];

		//Uploading a File
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,pdfFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,pdfFile);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.hardWait(5000);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, pdfFile, "Share");
		folderActionPage.enterInviteeName(driver, inviteeEmail);
		folderActionPage.clickOninvitePeopleHeading(driver);
		folderActionPage.enterSharedNote(driver, sharedNoteMsg);
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
	//	myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");

		//login With Invitee's Account
		driverIncognito=folderActionPage.openNewIncognitoTab();
		driverIncognito.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driverIncognito, inviteeEmail, testDataObj.getInviteePassword());	
		commonPage.SelectSideBarMenu(driverIncognito, "Shared With Me");
		fileActionsPage.hardWait(2000);
		fileActionsPage.changeStatusForFile(driverIncognito, fileExactName,statusName);
		String actualSuccessfullMsg=commonPage.getFlashMsg(driverIncognito);
		softAssert.assertEquals(actualSuccessfullMsg,testDataObj.getExpectedStatusChangedMsg(), "Status Changed Succesfully Msg is not As Expected");
	//	myProfilePage.SelectProfileSubMenuValue(driverIncognito, "Sign Out");
		fileActionsPage.closeCurrentWindow(driverIncognito);

		//Login With Inviter Account and Verify File Status
	//	loginPage.loginIntoApp(driver, loginEmail, loginpassword);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.hardWait(2000);
		String actualStatus = fileActionsPage.checkStatusForFile(driver, fileExactName);
		softAssert.assertEquals(actualStatus,statusName, "Status Doesn't Matched");	
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver, pdfFile, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
//		ReportListener.logToReport("Verified ChangedFileStatusToApproved() Tests");	
		log.info("ChangedFileStatusToApproved() Test Completed");
	}

	@Test(description="Verify that User is able to Change File Status to pending or not",priority=2)
	public void ChangedFileStatusToPending() {
		log.info("ChangedFileStatusToPending() Test Started");
		softAssert = new SoftAssert();	
		String statusName=testDataObj.getPendingStatusName();
		fileExactName=pngFile.trim().split("\\.")[0];

		//Uploading a File
		fileActionsPage.closeIncognitoWindow(driverIncognito);
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,pngFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,pngFile);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, pngFile, "Share");
		folderActionPage.enterInviteeName(driver, inviteeEmail);
		folderActionPage.clickOninvitePeopleHeading(driver);
		folderActionPage.enterSharedNote(driver, sharedNoteMsg);
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
	//	myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");

		driverIncognito=folderActionPage.openNewIncognitoTab();
		driverIncognito.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driverIncognito, inviteeEmail, testDataObj.getInviteePassword());		
		commonPage.SelectSideBarMenu(driverIncognito, "Shared With Me");
		fileActionsPage.hardWait(2000);
		fileActionsPage.changeStatusForFile(driverIncognito, fileExactName, statusName);
	//	myProfilePage.SelectProfileSubMenuValue(driverIncognito, "Sign Out");
		fileActionsPage.closeCurrentWindow(driverIncognito);

		//Login With Inviter Account and Verify File Status
	//	loginPage.loginIntoApp(driver, loginEmail, loginpassword);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.hardWait(2000);
		String actualStatus = fileActionsPage.checkStatusForFile(driver, fileExactName);
		softAssert.assertEquals(actualStatus,statusName, "Status Doesn't Matched");	
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver, pngFile, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
//		ReportListener.logToReport("Verified ChangedFileStatusToPending() Tests");	
		log.info("ChangedFileStatusToPending() Test Completed");
	}

	@Test(description="Verify that User is able to Change File Status to rejected or not",priority=3)
	public void ChangedFileStatusToRejected() {
		log.info("ChangedFileStatusToRejected() Test Started");
		softAssert = new SoftAssert();	
		String statusName=testDataObj.getRejectedStatusName();
		fileExactName=jpgFile.trim().split("\\.")[0];

		//Uploading a File
		fileActionsPage.closeIncognitoWindow(driverIncognito);
		fileActionsPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,jpgFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,jpgFile);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, jpgFile, "Share");
		folderActionPage.enterInviteeName(driver, inviteeEmail);
		folderActionPage.clickOninvitePeopleHeading(driver);
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
	//	myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");

		//login With Invitee's Account
		driverIncognito=folderActionPage.openNewIncognitoTab();
		driverIncognito.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driverIncognito, inviteeEmail, testDataObj.getInviteePassword());		
		commonPage.SelectSideBarMenu(driverIncognito, "Shared With Me");
		fileActionsPage.hardWait(2000);	
		fileActionsPage.changeStatusForFile(driverIncognito, fileExactName, statusName);
	//	myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");
		fileActionsPage.closeCurrentWindow(driverIncognito);

		//Login With Inviter Account and Verify File Status
	//	loginPage.loginIntoApp(driver, loginEmail, loginpassword);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.hardWait(2000);	
		String actualStatus = fileActionsPage.checkStatusForFile(driver, fileExactName);
		softAssert.assertEquals(actualStatus,statusName, "Status Doesn't Matched");	
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver, jpgFile, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
//		ReportListener.logToReport("Verified ChangedFileStatusToRejected() Tests");	
		log.info("ChangedFileStatusToRejected() Test Completed");
	}

	@Test(description="Verify that User is able to Change File Status From Top Bar",priority=4)
	public void ChangedFileStatusFromTopBar() {
		log.info("ChangedFileStatusFromTopBar() Test Started");
		softAssert = new SoftAssert();	
		String statusName=testDataObj.getApprovedStatusName();
		fileExactName=pdfFile.trim().split("\\.")[0];

		//Uploading a File
		fileActionsPage.closeIncognitoWindow(driverIncognito);
		fileActionsPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,pdfFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,pdfFile);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.selectFileAndClickOnMoreActions(driver, fileExactName);
		fileActionsPage.selectFileActionsMenufromTopBar(driver, "Change Status");
		fileActionsPage.ChangeFileStatusFromTopBar(driver, statusName);
		fileActionsPage.clickOnChangeBtn(driver);
		String actualSuccessfullMsg=commonPage.getFlashMsg(driver);
		String expectedMsg=testDataObj.getExpectedStatusChangedMsg();
		softAssert.assertEquals(actualSuccessfullMsg, expectedMsg, "Status Changed Succesfully Msg is not As Expected");
		String actualStatus = fileActionsPage.checkStatusForFile(driver, fileExactName);
		softAssert.assertEquals(actualStatus,statusName, "Status Doesn't Matched");	
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver, pdfFile, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
//		ReportListener.logToReport("Verified ChangedFileStatusFromTopBar() Tests");	
		log.info("ChangedFileStatusFromTopBar() Test Completed");
	}

	@Test(description="Change status of multiple files",priority=5)
	public void changeStatusOfMultipleFiles() throws InterruptedException {
		log.info("changeStatusOfMultipleFiles() Test Started");
		softAssert = new SoftAssert();
		String statusName=testDataObj.getApprovedStatusName();

		String folderName="FolderrData";
		fileActionsPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);

		//create Folder
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Folder");
		commonPage.enterName(driver, folderName);
		folderActionPage.clickOnCreateBtn(driver);		
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.openFolder(driver, folderName);
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadMultipleFileAttachments(driver,fileAttachmentPath,pngFile, fileAttachmentPath,jpgFile, fileAttachmentPath, zipFile, fileAttachmentPath,pdfFile);
		fileActionsPage.hardWait(3000);
		fileActionsPage.closeMultipleFileUploadContainerCloseBtn(driver);
		List<String>actualUploadedFiles=fileActionsPage.getFileNamesInList(driver);
		fileActionsPage.selectFiles(driver,actualUploadedFiles);
		fileActionsPage.clickOnMoreActionsBtn(driver);
		fileActionsPage.selectFileActionsMenufromTopBar(driver, "Change Status");
		fileActionsPage.ChangeFileStatusFromTopBar(driver, statusName);
		fileActionsPage.clickOnChangeBtn(driver);
		String actualSuccessfullMsg=commonPage.getFlashMsg(driver);
		String expectedMsg=testDataObj.getExpectedStatusChangedMsg();
		softAssert.assertEquals(actualSuccessfullMsg, expectedMsg, "Status Changed Succesfully Msg is not As Expected");
		String actualStatus = fileActionsPage.checkStatusForFile(driver,pngFile);
		softAssert.assertEquals(actualStatus,statusName, "Status Doesn't Matched On Png File");	
		String actualStatusOnJpgfile = fileActionsPage.checkStatusForFile(driver,jpgFile);
		softAssert.assertEquals(actualStatusOnJpgfile,statusName, "Status Doesn't Matched On jpg File");
		String actualStatusOnZipfile = fileActionsPage.checkStatusForFile(driver,zipFile);
		softAssert.assertEquals(actualStatusOnZipfile,statusName, "Status Doesn't Matched On Zip File");
		String actualStatusOnPdffile = fileActionsPage.checkStatusForFile(driver,zipFile);
		softAssert.assertEquals(actualStatusOnPdffile,statusName, "Status Doesn't Matched On Pdf File");
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.deleteUploadedFolder(driver,folderName,"Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
//		ReportListener.logToReport("Verified changeStatusOfMultipleFiles() Tests");	
		log.info("changeStatusOfMultipleFiles() Test Completed");
	}

	@Test(description="Verify that file Status is changed to approved if user Approved a File From Proofing Window",priority=6)
	public void ChangeFileStatusToApprovedFromProofingWindow() {
		log.info("ChangeFileStatusToApprovedFromProofingWindow() Test Started");
		softAssert = new SoftAssert();	
		String statusName=testDataObj.getApprovedStatusName();
		fileExactName=pdfFile.trim().split("\\.")[0];

		fileActionsPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,pdfFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,pdfFile);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver,pdfFile,"Preview");
		fileActionsPage.switchWindows(driver,1);
		videoProofingPage.clickOnApproveBtn(driver);
		videoProofingPage.clickOnYesBtn(driver);
		String actualMsg=videoProofingPage.getNotificationMsgOnPreviewWindow(driver);
		softAssert.assertEquals(actualMsg,testDataObj.getExpectedFileApprovedMsg(),"Toast Msg is not Same As Expected");
		fileActionsPage.closeExtraTab(driver);
		fileActionsPage.switchWindows(driver, 0);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		String actualStatus = fileActionsPage.checkStatusForFile(driver, fileExactName);
		softAssert.assertEquals(actualStatus,statusName, "Status Doesn't Matched");	
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver, pdfFile, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
//		ReportListener.logToReport("Verified ChangeFileStatusToApprovedFromProofingWindow() Tests");	
		log.info("ChangeFileStatusToApprovedFromProofingWindow() Test Completed");
	}

	@Test(description="Verify that file Status is changed to rejected if user rejected a File From Proofing Window",priority=7)
	public void ChangeFileStatusToRejectedFromProofingWindow() {
		log.info("ChangeFileStatusToRejectedFromProofingWindow() Test Started");
		softAssert = new SoftAssert();	
		String statusName=testDataObj.getRejectedStatusName();
		String videoFile=testDataObj.getVideoFile();
		fileExactName=videoFile.trim().split("\\.")[0];

		//Uploading a File
		fileActionsPage.closeExtraTab(driver);	
		fileActionsPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,videoFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,videoFile);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver,videoFile,"Preview");
		fileActionsPage.switchWindows(driver,1);
		videoProofingPage.clickOnReworkBtn(driver);
		videoProofingPage.clickOnYesBtn(driver);
		String actualMsg=videoProofingPage.getNotificationMsgOnPreviewWindow(driver);
		softAssert.assertEquals(actualMsg,testDataObj.getExpectedFileRejectedMsg(),"Toast Msg is not Same As Expected");
		fileActionsPage.closeExtraTab(driver);
		fileActionsPage.switchWindows(driver, 0);

		//Verify File Data	
		commonPage.SelectSideBarMenu(driver, "My Documents");
		String actualStatus = fileActionsPage.checkStatusForFile(driver, fileExactName);
		softAssert.assertEquals(actualStatus,statusName, "Status Doesn't Matched");	
		//Remove File
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver, videoFile, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
//		ReportListener.logToReport("Verified ChangeFileStatusToRejectedFromProofingWindow() Tests");	
		log.info("ChangeFileStatusToRejectedFromProofingWindow() Test Completed");
	}

	@AfterClass (alwaysRun = true)
	public void tearDown() 
	{
		this.driver.quit();
		this.driver = null;
	}

}
