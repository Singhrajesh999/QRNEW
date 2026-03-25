
package tests.regression;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.ParseException;
import java.util.*;

import net.bytebuddy.implementation.bind.MethodDelegationBinder;
import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.apache.velocity.texen.util.FileUtil;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import constants.Constants;
import init.DriverFactory;
import listener.ReportListener;
import pages.*;
import testData.TestData;
import utils.FileOperations;
import utils.GenericMethods;
import utils.ReadingEmails;

public class FileActionsTests {
	SoftAssert softAssert;
	Logger log=null;
	public RemoteWebDriver driver;
	public DriverFactory driverFactory;

	//Bulk data file Path
	String fileAttachmentPath=System.getProperty("user.dir")+File.separator +"bulkData"+File.separator;

	//test Data file Path
	String testDataFilePath=System.getProperty("user.dir")+File.separator +"testdata"+File.separator;

	//test Data Download Path
	Path currentRelativePath = Paths.get("");
	String path = currentRelativePath.toAbsolutePath().toString();
	String downloadDataPath = path + File.separator + "testDownloadedItems" + File.separator;

	Constants constants = new Constants();
	FileOperations fileOperations = new FileOperations();
	FolderActionPage folderActionPage= new FolderActionPage();
	TestData testDataObj= new TestData();
	FileActionsPage fileActionsPage= new FileActionsPage();
	RecentPage recentPage = new RecentPage();
	CommonPage commonPage= new CommonPage();
	PreviewPage previewPage= new PreviewPage();
	MyProfilePage myProfilePage=new MyProfilePage();
	LoginPage loginPage=new LoginPage();
	ReadingEmails readingEmails=new ReadingEmails();
	TrashSectionPage trashSectionPage=new TrashSectionPage();
	EmailSettingsPage emailSettingsPage=new EmailSettingsPage();
	VideoProofingPage videoProofingPage=new VideoProofingPage();
	TemplatePage templatePage= new TemplatePage();
	GenericMethods genericMethods= new GenericMethods();
	TeamPage teamPage= new TeamPage();

	int randInt=commonPage.generateRndmInt(driver);
	String loginEmail=testDataObj.getUserLoginEmail();
	String loginPassword=testDataObj.getLoginPassword();
	String gmailLogin=testDataObj.getGmailId();
	String gmailPassword=testDataObj.getGmailPwd();
	String folderName="TestFolder"+randInt;
	String sharedNoteMsg=testDataObj.getFileSharedNoteMsg();
	String inviteeEmail=testDataObj.getInviteeEmail();
	String subject=testDataObj.getFileSharedDefaultMailSubject();
	String appUrl=fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl");
	String fileExactName;

	String createfolderName="TestFolder"+randInt;
	String pdfFile=testDataObj.getPdfFile();
	String pngFile=testDataObj.getPngFile();
	String jpgFile=testDataObj.getJpgFile();
	String zipFile=testDataObj.getZipFile();
	String gifFile=testDataObj.getAnimatedGifFile();
	String newPngFile=testDataObj.getNewPngFile();
	String newJpgFile=testDataObj.getNewJpgFile();
	
	RemoteWebDriver driverIncognito=null;
	RemoteWebDriver driverIncognito1=null;

	@BeforeClass(alwaysRun = true)
	public void loginIntoApp() throws Exception 
	{
		fileOperations.makeDirectoryEmpty(downloadDataPath);
		log = Logger.getLogger(FileActionsTests.class);
		PropertyConfigurator.configure(constants.CONFIG_LOG4J_FILE_PATH);
		this.driverFactory = new DriverFactory();
		this.driver = DriverFactory.getDriver();
		DriverFactory.setDriverFactory(this.driverFactory);
		this.driver.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		log.info("URL is entered in browser");
		loginPage.loginIntoApp(driver, loginEmail, loginPassword);
	}

	@Test(description="Verify that User is able Upload Multiples Files in a Folder",priority=1)
	public void UploadMultipleFilesInFolder() throws InterruptedException {
		log.info("UploadMultipleFilesInFolder() Test Started");
		softAssert = new SoftAssert();	
		commonPage.WaitForLogo(driver);

		//create Folder
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Folder");
		commonPage.enterName(driver, createfolderName);
		folderActionPage.clickOnCreateBtn(driver);		
		//Verify Created Folder Data
		String actualFolderName=folderActionPage.getFolderName(driver, folderName);
		softAssert.assertEquals(actualFolderName, folderName,"Folder Name Is Not Same As Expected.");

		//Upload File In Specified Folder
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.openFolder(driver, createfolderName);
		commonPage.clickOnNewButton(driver);
		int totalfilesInDir=fileOperations.getFileCountOnDir(fileAttachmentPath);
		int actualfileInFolder=fileActionsPage.getCountOFFilesInFolder(driver);
		fileActionsPage.uploadMultipleFileAttachments(driver,fileAttachmentPath,pngFile, fileAttachmentPath,jpgFile, fileAttachmentPath, zipFile, fileAttachmentPath,pdfFile);
		commonPage.hardWait(3000);
		fileActionsPage.closeMultipleFileUploadContainerCloseBtn(driver);
		int totalFilesInFolderAfterUploading=totalfilesInDir+actualfileInFolder;
		int expectedUploadedFileCount=totalFilesInFolderAfterUploading-actualfileInFolder;
		//Assertion for checking files count after uploading files in folder
		//softAssert.assertEquals(totalfilesInDir, expectedUploadedFileCount,"Uploaded Files Count are not Same as Expected");

		//Delete Folder
		//commonPage.SelectSideBarMenu(driver, "My Documents");
		//folderActionPage.deleteUploadedFolder(driver,createfolderName, "Remove");
		//trashSectionPage.emptyTrashSection(driver);
		//softAssert.assertAll();
		//ReportListener.logToReport("Verified UploadMultipleFilesInFolder() Tests");	
		log.info("UploadMultipleFilesInFolder() Test Completed");
	}

	@Test(description="Verify that User is able to Rename a file",priority=2)
	public void RenameFile() throws InterruptedException, ParseException {
		log.info("RenameFile() Test Started");
		softAssert = new SoftAssert();
		fileExactName=jpgFile.trim().split("\\.")[0];	
		String newFileName=testDataObj.getNewFileName();
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath, jpgFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,jpgFile);
		String actualFilesName=fileActionsPage.getFileName(driver, jpgFile);
		softAssert.assertTrue(actualFilesName.contains(fileExactName),"File is not Uploaded");	
		int actualFileCountOnFolder=fileActionsPage.getCountOFFilesInFolder(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, jpgFile, "Rename");

		//Verify Dialogue Box heading
		String actualHeading=commonPage.getDialogueContainerHeading(driver);
		softAssert.assertEquals(actualHeading,"Rename File","Dialouge Container Heading is not Same As Expected");
		commonPage.enterName(driver, newFileName);
		folderActionPage.clickOnOKBtn(driver);
		String actualSuccessfullMsg=commonPage.getFlashMsg(driver);
		softAssert.assertEquals(actualSuccessfullMsg,testDataObj.getExpectedFileRenamedMsg(), "File Renamed Succesfully Msg is not As Expected");

		int expectedFileCountAfterRename=fileActionsPage.getCountOFFilesInFolder(driver);
		//verify File Name
		String actualFileName=fileActionsPage.getFileName(driver, newFileName);
		softAssert.assertEquals(actualFileName, newFileName,"File Name Is Not Same As Expected.");	

		//Verify File Count After Renaming
		//softAssert.assertEquals(actualFileCountOnFolder, expectedFileCountAfterRename, "File Count is not Same After Renaming the file");

		//Remove Uploaded File
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver,newFileName, "Remove");
	    trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		//ReportListener.logToReport("Verified RenameFile Tests");	
		log.info("RenameFile() Test Completed");
	}


	//@Test(description="Verify that User is able to set Expiry Date on File",priority=3)
	public void SetExpiryDateOnFile() throws InterruptedException {
		log.info("SetExpiryDateOnFile() Test Started");
		softAssert = new SoftAssert();	
		fileExactName=pdfFile.trim().split("\\.")[0];	

		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath, pdfFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath, pdfFile);
		String actualFilesName=fileActionsPage.getFileName(driver, pdfFile);
		softAssert.assertTrue(actualFilesName.contains(fileExactName),"File is not Uploaded");	
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, pdfFile, "Set Expiry");

		//Verify Dialogue Box heading
		String actualHeading=commonPage.getDialogueContainerHeading(driver);
		softAssert.assertEquals(actualHeading,"Set Expiry","Dialouge Container Heading is not Same As Expected");

		fileActionsPage.clickOnSetExpiryCheckBox(driver);
		fileActionsPage.clickOnEnterDateField(driver);
		fileActionsPage.selectDateFromDatePicker(driver,0);
		fileActionsPage.clickOnSaveChangesBtn(driver);
		//Verify Successful Msg
		String actualSuccessfullMsg=commonPage.getFlashMsg(driver);
		softAssert.assertEquals(actualSuccessfullMsg,testDataObj.getExpectedFileSetExpiryMsg(), "File Expiry Date Set Succesfully Msg is not As Expected");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, pdfFile, "Set Expiry");
		String actualDate=fileActionsPage.getEnteredDate(driver);			
		String expDate=genericMethods.getEndDate(driver,0);
		softAssert.assertTrue(actualDate.contains(expDate), "Expiry Date is not as expected");
		fileActionsPage.clickOnSaveChangesBtn(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver,pdfFile,"Preview");	
		commonPage.switchWindows(driver, 1);
		softAssert.assertFalse(videoProofingPage.IsCommentIconDisplayed(driver), "Comment Option is not Disabled");
		softAssert.assertFalse(videoProofingPage.IsStickyNoteIconDisplayed(driver),"Drop Pin Msg Icon is not Disabled");
		commonPage.closeCurrentWindow(driver);
		commonPage.switchWindows(driver, 0);

		//Remove Uploaded File
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver,pdfFile, "Remove");
//		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		ReportListener.logToReport("Verified SetExpiryDateOnFile Tests");	
		log.info("SetExpiryDateOnFile()Test Completed");
	}

	//@Test(description="Verify that User is able to move File into specific folder",priority=4)
	public void MoveFileIntoSpecificFolder() {
		log.info("MoveFileIntoSpecificFolder() Test Started");
		softAssert = new SoftAssert();	
		fileExactName=pngFile.trim().split("\\.")[0];	

		//Create Folder
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Folder");
		commonPage.enterName(driver, folderName);
		folderActionPage.clickOnCreateBtn(driver);
		List<String> allFoldersName = folderActionPage.checkIfNewFolderCreatedOrNot(driver, folderName);
		softAssert.assertTrue(allFoldersName.contains(folderName),"Folder doesn't get created");

		//Uploading a File
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,pngFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,pngFile);
		String actualFilesName=fileActionsPage.getFileName(driver, pngFile);
		softAssert.assertTrue(actualFilesName.contains(fileExactName),"File is not Uploaded");
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, pngFile, "Move File");
		fileActionsPage.selectFolderNameFromDocumentContainer(driver, folderName);
		fileActionsPage.clickOnMoveToBtn(driver);
		String actualSuccessfullMsg=commonPage.getFlashMsg(driver);
		String expectedSuccesfullMsg=testDataObj.getExpectedFileMovedMsg();
		softAssert.assertEquals(actualSuccessfullMsg, expectedSuccesfullMsg, "File Moved Succesfully Msg is not As Expected");

		//verify Moved file into that folder
		folderActionPage.openFolder(driver, folderName);		
		commonPage.hardWait(2000);
		String actualFileName=fileActionsPage.getFileName(driver, pngFile);
		softAssert.assertTrue(actualFileName.contains(fileExactName),"File Name Is Not Same As Expected.");	

		//delete folder
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.deleteUploadedFolder(driver,folderName, "Remove");
		commonPage.pageRefresh(driver);
		softAssert.assertAll();
		//ReportListener.logToReport("Verified MoveFileIntoSpecificFolder Tests");	
		log.info("MoveFileIntoSpecificFolder() Test Completed");
	}


	//@Test(description="Verify that User is able to move File into My Documents section",priority=5)
	public void MoveFileToMyDocumentsSection() {
		log.info("MoveFileToMyDocumentsSection() Test Started");
		softAssert = new SoftAssert();	
        String createdFolderName="FolderTest"+randInt;
		fileExactName=pngFile.trim().split("\\.")[0];	

		//Create Folder
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Folder");
		commonPage.enterName(driver, createdFolderName);
		folderActionPage.clickOnCreateBtn(driver);
		List<String> allFoldersName = folderActionPage.checkIfNewFolderCreatedOrNot(driver, createdFolderName);
		softAssert.assertTrue(allFoldersName.contains(createdFolderName),"Folder doesn't get created");

		//Uploading a File
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,pngFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,pngFile);
		String actualFilesName=fileActionsPage.getFileName(driver, pngFile);
		softAssert.assertTrue(actualFilesName.contains(fileExactName),"File is not Uploaded");

		//move file into Folder'
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, pngFile, "Move File");
		fileActionsPage.selectFolderNameFromDocumentContainer(driver, createdFolderName);
		fileActionsPage.clickOnMoveToBtn(driver);
		String actualSuccessfullMsg=commonPage.getFlashMsg(driver);
		softAssert.assertEquals(actualSuccessfullMsg,testDataObj.getExpectedFileMovedMsg(), "File Moved Succesfully Msg is not As Expected");

		//verify Moved file into that folder
		folderActionPage.openFolder(driver, createdFolderName);		
		commonPage.hardWait(4000);
		String actualFileName=fileActionsPage.getFileName(driver, pngFile);
		softAssert.assertTrue(actualFileName.contains(fileExactName),"File Name Is Not Same As Expected.");	
		commonPage.hardWait(1000);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, pngFile, "Move File");
		fileActionsPage.clickOnArrowIcon(driver);
		commonPage.hardWait(3000);
		String actualDirName=fileActionsPage.getCurrentDirectoryName(driver);
		String expectedDirName=testDataObj.getExpectedDirName();
		softAssert.assertEquals(actualDirName, expectedDirName, "Directory name is not As Expected");
		fileActionsPage.clickOnMoveToBtn(driver);

		//verify File is Moved on My Documents Section
		commonPage.SelectSideBarMenu(driver, "My Documents");
		String actualName=fileActionsPage.getFileName(driver, pngFile);
		softAssert.assertTrue(actualName.contains(fileExactName),"File is not moved to My Documents Sections");	

		//delete folder & File
		folderActionPage.deleteUploadedFolder(driver,createdFolderName, "Remove");
		fileActionsPage.deleteUploadedFile(driver,pngFile, "Remove");
		trashSectionPage.emptyTrashSection(driver);

		softAssert.assertAll();
		ReportListener.logToReport("Verified MoveFileToMyDocumentsSection Tests");	
		log.info("MoveFileToMyDocumentsSection() Test Completed");
	}


	@Test(description="Verify that User is able to download Uploaded file or not",priority=6)
	public void DownloadUploadedFile() {
		log.info("DownloadUploadedFile() Test Started");
		fileExactName=newJpgFile.trim().split("\\.")[0];	

		softAssert = new SoftAssert();	
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");

		//Upload a File
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, testDataFilePath,newJpgFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,testDataFilePath,newJpgFile);
		String actualFileName=fileActionsPage.getFileName(driver, newJpgFile);
		softAssert.assertTrue(actualFileName.contains(fileExactName),"File Name Is Not Same As Expected.");	
		String actualUploadedFileName=fileActionsPage.getFirstFileName(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");        
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, newJpgFile, "Download");
		commonPage.hardWait(8000);
		fileActionsPage.deleteUploadedFile(driver, newJpgFile, "Remove");
		trashSectionPage.emptyTrashSection(driver);

		//Verify File is Downloaded or not
		boolean isFileDownloaded=fileOperations.isFileExist(actualUploadedFileName, downloadDataPath);
		softAssert.assertTrue(isFileDownloaded, "Downloaded Files Does not Exist in Specified Path");
		softAssert.assertAll();
		//ReportListener.logToReport("Verified DownloadUploadedFile Tests");	
		log.info("DownloadUploadedFile() Test Completed");
	}

	//@Test(description="Verify that User is able to share file with Other User",priority=7)
	public void ShareFile() throws Exception {
		log.info("ShareFile() Test Started");
		softAssert = new SoftAssert();	
		fileExactName=pngFile.trim().split("\\.")[0];	
		String smtpHost=testDataObj.getSmtpHostName();
		String smtpUser=testDataObj.getSmtpUserName();
		String smtpPwd=testDataObj.getSmtpPwd();
		String smtpPortNo=testDataObj.getSmtpPortNo();

		//Uploading a File
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "Mail Settings");
		emailSettingsPage.clickOnMailSettingsHeaderTab(driver,"SMTP Settings");
		emailSettingsPage.clickOnCustomSMTPCheckBox(driver);
		emailSettingsPage.clickOnResetBtn(driver);
		emailSettingsPage.clickOnSaveBtn(driver);
		commonPage.SelectSideBarMenu(driver, "Mail Settings");
		emailSettingsPage.VerifyIsEmailSettingsFormReset(driver, softAssert, smtpHost, smtpUser, smtpPwd, smtpPortNo);

		emailSettingsPage.clickOnMailSettingsHeaderTab(driver,"Templates");
		templatePage.clickDeleteAllExistingTemplate(driver);
		
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,pngFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,pngFile);
		String actualFileName=fileActionsPage.getFileName(driver,pngFile);
		softAssert.assertTrue(actualFileName.contains(fileExactName),"File Name Is Not Same As Expected.");	
		String actualUploadedFileName=fileActionsPage.getFirstFileName(driver);

		//share file With other User
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, pngFile, "Share");
		folderActionPage.enterInviteeName(driver, inviteeEmail);
		folderActionPage.clickOninvitePeopleHeading(driver);
		String actualCopyLink=folderActionPage.getShareLinkText(driver);
		System.out.println("Link is"+actualCopyLink);
		folderActionPage.enterSharedNote(driver, sharedNoteMsg);
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
		softAssert.assertTrue(actualCopyLink.contains(testDataObj.getUrlForNonPaidUsers()),"App Url is not Same as Expected");
		
		driverIncognito=folderActionPage.openNewIncognitoTab();
		driverIncognito.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driverIncognito, inviteeEmail, testDataObj.getInviteePassword());
		commonPage.SelectSideBarMenu(driverIncognito, "Shared With Me");
		commonPage.hardWait(2000);
		//verify File Name
		List<String> allFileNames = fileActionsPage.getAllFileNames(driverIncognito);
		softAssert.assertTrue(allFileNames.contains(actualUploadedFileName),"File Name Is Not Same As Expected.");	

		//Verify Email Is Displayed Or not.
		boolean status=readingEmails.isMailBodyContentDisplayed(gmailLogin, gmailPassword, subject,actualUploadedFileName);
		softAssert.assertTrue(status,"Default File Share Mail is not Coming.");
		folderActionPage.closeCurrentWindow(driverIncognito);

		//Delete Shared File
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver,actualUploadedFileName, "Remove");
	//	trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		//ReportListener.logToReport("Verified ShareFile Tests");	
		log.info("ShareFile() Test Completed");
	}

	@Test(description="disable the download permission",priority=8)
	public void ShareFileWithoutDownloadPermission() throws Exception {
		log.info("ShareFileWithoutDownloadPermission() Test Started");
		softAssert = new SoftAssert();	
		String pngFile=testDataObj.getPngFile();
		fileExactName=pngFile.trim().split("\\.")[0];	

		//Uploading a File
		commonPage.closeIncognitoWindow(driverIncognito);
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver,"My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,pngFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,pngFile);
		String actualFileName=fileActionsPage.getFileName(driver, pngFile);
		softAssert.assertTrue(actualFileName.contains(fileExactName),"File Name Is Not Same As Expected.");	

		//share file With other User
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, pngFile, "Share");
		folderActionPage.enterInviteeName(driver, inviteeEmail);
		folderActionPage.clickOninvitePeopleHeading(driver);	
		folderActionPage.enterSharedNote(driver, sharedNoteMsg);
		folderActionPage.clickOnDisableDownloadCheckBox(driver);
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
	//	myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");

		//verify shared file on invitee side
		driverIncognito=folderActionPage.openNewIncognitoTab();
		driverIncognito.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driverIncognito, inviteeEmail, testDataObj.getInviteePassword());		commonPage.SelectSideBarMenu(driver, "Shared With Me");
		commonPage.hardWait(3000);
		commonPage.SelectSideBarMenu(driverIncognito, "Shared With Me");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driverIncognito, pngFile, "Preview");
		commonPage.switchWindows(driverIncognito, 1);
		softAssert.assertFalse(videoProofingPage.IsDownloadBtnDisplayed(driverIncognito),"Download Option is Not Disabled");
		softAssert.assertTrue(videoProofingPage.IsCommentIconDisplayed(driverIncognito), "comment icon is not displayed");
		softAssert.assertTrue(videoProofingPage.IsStickyNoteIconDisplayed(driverIncognito),"Sticky Note icon is not displayed");
		commonPage.closeExtraTab(driverIncognito);
	//	commonPage.switchWindows(driverIncognito, 0);
		//myProfilePage.SelectProfileSubMenuValue(driverIncognito, "Sign Out");

		//Delete Shared File
		//loginPage.loginIntoApp(driver, loginEmail, loginPassword);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver, pngFile, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		//ReportListener.logToReport("Verified ShareFileWithoutDownloadPermission Tests");	
		log.info("ShareFileWithoutDownloadPermission() Test Completed");
	}

	//@Test(description="verify that if user share a file and delete it,it is removed from other user side or not",priority=9)
	public void ShareThenDeleteFile() {
		log.info("ShareThenDeleteFile() Test Started");
		softAssert = new SoftAssert();	
		String pdfFile=testDataObj.getPdfFile();
		fileExactName=pdfFile.trim().split("\\.")[0];	

		//Uploading a File
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver,"My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,pdfFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,pdfFile);
		String uploadedFileName=fileActionsPage.getFirstFileName(driver);
		String actualFileName=fileActionsPage.getFileName(driver, pdfFile);
		softAssert.assertTrue(actualFileName.contains(fileExactName),"File Name Is Not Same As Expected.");	
		commonPage.SelectSideBarMenu(driver,"My Documents");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, pdfFile,"Share");
		folderActionPage.enterInviteeName(driver, inviteeEmail);
		folderActionPage.clickOninvitePeopleHeading(driver);
		folderActionPage.enterSharedNote(driver, sharedNoteMsg);
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
	//	myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");

		//verify shared file on invitee side
	//	loginPage.loginIntoApp(driver, inviteeEmail, testDataObj.getInviteePassword());
		driverIncognito=folderActionPage.openNewIncognitoTab();
		driverIncognito.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driverIncognito, inviteeEmail, testDataObj.getInviteePassword());		commonPage.SelectSideBarMenu(driver, "Shared With Me");
		commonPage.hardWait(3000);
		commonPage.SelectSideBarMenu(driverIncognito, "Shared With Me");
		commonPage.hardWait(2000);
		String actualName=fileActionsPage.getFileName(driverIncognito, uploadedFileName);
		softAssert.assertEquals(actualName, uploadedFileName,"File Name Is Not Same As Expected.");	
	//	myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");
		commonPage.closeCurrentWindow(driverIncognito);

		//Removed File From Inviter side
	//	loginPage.loginIntoApp(driver, loginEmail, loginPassword);
		commonPage.SelectSideBarMenu(driver,"My Documents");
		fileActionsPage.deleteUploadedFile(driver,pdfFile, "Remove");
		trashSectionPage.emptyTrashSection(driver);
	//	myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");

		//Verify File is also removed from user2 side
		driverIncognito=folderActionPage.openNewIncognitoTab();
		driverIncognito.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driverIncognito, inviteeEmail, testDataObj.getInviteePassword());		commonPage.SelectSideBarMenu(driver, "Shared With Me");
		commonPage.hardWait(3000);
		commonPage.SelectSideBarMenu(driverIncognito, "Shared With Me");
		List<String> allFileNames = fileActionsPage.getAllFileNames(driverIncognito);
		softAssert.assertFalse(allFileNames.contains(pdfFile),"File is not deleted from invitee side");
	//	myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");
		commonPage.closeCurrentWindow(driverIncognito);

		//login into App
	//	loginPage.loginIntoApp(driver, loginEmail, loginPassword);
		commonPage.SelectSideBarMenu(driver,"My Documents");
		softAssert.assertAll();
		ReportListener.logToReport("Verified ShareThenDeleteFile Tests");	
		log.info("ShareThenDeleteFile() Test Completed");
	}

	@Test(description="Share file With Only View Permission",priority=10)
	public void ShareWithOnlyViewPermission() throws InterruptedException {
		log.info("ShareWithOnlyViewPermission() Test Started");
		softAssert = new SoftAssert();	
		String pdfFile=testDataObj.getPdfFile();
		fileExactName=pdfFile.trim().split("\\.")[0];	

		//Uploading a File
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver,"My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,pdfFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,pdfFile);
		String actualFileName=fileActionsPage.getFileName(driver,pdfFile);
		softAssert.assertTrue(actualFileName.contains(fileExactName),"File Name Is Not Same As Expected.");
		commonPage.hardWait(2000);	
		//share file With other User
		commonPage.SelectSideBarMenu(driver,"My Documents");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, pdfFile, "Share");
		folderActionPage.enterInviteeName(driver, inviteeEmail);
		folderActionPage.clickOninvitePeopleHeading(driver);
		folderActionPage.SelectShareAction(driver, "Viewer");
		folderActionPage.enterSharedNote(driver, sharedNoteMsg);
		folderActionPage.clickOnDisableDownloadCheckBox(driver);
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
	//	myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");

		//Login From Invitee's Account
		driverIncognito=folderActionPage.openNewIncognitoTab();
		driverIncognito.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driverIncognito, inviteeEmail, testDataObj.getInviteePassword());		commonPage.SelectSideBarMenu(driver, "Shared With Me");
		commonPage.SelectSideBarMenu(driverIncognito, "Shared With Me");
		commonPage.hardWait(3000);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driverIncognito, pdfFile, "Preview");
		commonPage.switchWindows(driverIncognito, 1);
		softAssert.assertFalse(videoProofingPage.IsDownloadBtnDisplayed(driverIncognito),"Download Button is not Displayed");
		softAssert.assertFalse(videoProofingPage.IsCommentIconDisplayed(driverIncognito), "comment icon is not disabled");
		softAssert.assertFalse(videoProofingPage.IsStickyNoteIconDisplayed(driverIncognito),"Sticky Note icon is not disabled");
		commonPage.closeExtraTab(driverIncognito);
		commonPage.closeCurrentWindow(driverIncognito);

		//Delete Shared File
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver,pdfFile, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		ReportListener.logToReport("Verified ShareWithOnlyViewPermission Tests");	
		log.info("ShareWithOnlyViewPermission() Test Completed");
	}

	@Test(description="Share file With Only Comment Permission",priority=11)
	public void ShareWithCommentPermission() {
		log.info("ShareWithCommentPermission() Test Started");
		softAssert = new SoftAssert();	
		String pdfFile=testDataObj.getPdfFile();
		fileExactName=pdfFile.trim().split("\\.")[0];	

		//Uploading a File
		commonPage.pageRefresh(driver);
		commonPage.hardWait(2000);	
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver,"My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,pdfFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,pdfFile);
		String actualFileName=fileActionsPage.getFileName(driver,pdfFile);
		softAssert.assertTrue(actualFileName.contains(fileExactName),"File Name Is Not Same As Expected.");	

		//share file With other User
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, pdfFile, "Share");
		folderActionPage.enterInviteeName(driver, inviteeEmail);
		folderActionPage.clickOninvitePeopleHeading(driver);
		folderActionPage.SelectShareAction(driver, "Commenter");
		folderActionPage.enterSharedNote(driver, sharedNoteMsg);
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
	//	myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");

		//Login From Invitee's Account
		driverIncognito=folderActionPage.openNewIncognitoTab();
		driverIncognito.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driverIncognito, inviteeEmail, testDataObj.getInviteePassword());		commonPage.SelectSideBarMenu(driver, "Shared With Me");
		commonPage.SelectSideBarMenu(driverIncognito, "Shared With Me");
		commonPage.hardWait(3000);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driverIncognito, pdfFile, "Preview");
		commonPage.switchWindows(driverIncognito, 1);
		softAssert.assertTrue(videoProofingPage.IsCommentIconDisplayed(driverIncognito), "comment icon is not displayed");
		softAssert.assertTrue(videoProofingPage.IsStickyNoteIconDisplayed(driverIncognito),"Sticky Note icon is not displayed");
		commonPage.closeExtraTab(driverIncognito);
		commonPage.closeCurrentWindow(driverIncognito);

		//Delete Shared File
	//	loginPage.loginIntoApp(driver, loginEmail, loginPassword);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver,pdfFile, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		ReportListener.logToReport("Verified ShareWithCommentPermission Tests");	
		log.info("ShareWithCommentPermission() Test Completed");
	}


	@Test(description = "Unshare File With User", priority = 12)
	public void unShareFileWithUser() throws Exception {
		log.info("unShareFileWithUser() Test Started");
		softAssert = new SoftAssert();
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath, pngFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver, fileAttachmentPath, pngFile);
		String uploadedFileName = fileActionsPage.getFirstFileName(driver);
		List<String> uploadedFileList = fileActionsPage.getAllFileNames(driver);
		softAssert.assertTrue(uploadedFileList.contains(uploadedFileName), "File is Not Uploaded.");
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
		List<String> sharedFileList = fileActionsPage.getAllFileNames(driverIncognito);
		softAssert.assertTrue(sharedFileList.contains(uploadedFileName), "Shared File is Not available");
        commonPage.closeCurrentWindow(driverIncognito);

		//loginPage.loginIntoApp(driver, loginEmail, loginPassword);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, pngFile, "Share");
		folderActionPage.removeInviteeNameFromList(driver, inviteeEmail);
		folderActionPage.clickOnSaveChangesBtn(driver);
		folderActionPage.clickOnCancelBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
	//	myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");

		driverIncognito=folderActionPage.openNewIncognitoTab();
		driverIncognito.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driverIncognito, inviteeEmail, testDataObj.getInviteePassword());
		List<String> unSharedFileList = fileActionsPage.getAllFileNames(driverIncognito);
		softAssert.assertFalse(unSharedFileList.contains(uploadedFileName), "File is Available in Shared With Me Section");
		commonPage.closeCurrentWindow(driverIncognito);

	//	loginPage.loginIntoApp(driver, loginEmail, loginPassword);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver,pngFile, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		ReportListener.logToReport("Verified unShareFileWithUser Tests");	
		log.info("unShareFileWithUser() Test Completed");
	}

	//	@Test(description="Verify that User is able to Rename a file",priority=13)
	public void updateVersionOfFile() throws InterruptedException, ParseException {
		log.info("updateVersionOfFile() Test Started");
		softAssert = new SoftAssert();
		//	commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		//	commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath, jpgFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,jpgFile);
		String actualFileName=fileActionsPage.getFirstFileName(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		//	commonPage.rightClickOnParticularFile(driver,jpgFile);
		fileActionsPage.selectFileAndClickOnMoreActions(driver, actualFileName);
		//		fileActionsPage.clickOnParticularFile(driver, actualFileName);
		//	commonPage.hardWait(7000);
		//	fileActionsPage.updateFileRevision(driver, fileAttachmentPath, pngFile);


		//Remove Uploaded File
		//	commonPage.deleteUploadedFile(driver, "My Documents", jpgFile, "Remove");

		softAssert.assertAll();
		ReportListener.logToReport("Verified updateVersionOfFile Tests");	
		log.info("updateVersionOfFile() Test Completed");
	}

	@Test(description = "Verify that User is able to Access Shared File Through Mail", priority = 13)
	public void AccessSharedFileFromMail() throws Exception {
		log.info("AccessSharedFileFromMail() Test Started");
		softAssert = new SoftAssert();
		//Uploading a File
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "Mail Settings");
		emailSettingsPage.clickOnMailSettingsHeaderTab(driver,"Templates");
		templatePage.clickDeleteAllExistingTemplate(driver);
		
		commonPage.SelectSideBarMenu(driver,"My Documents");	
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,jpgFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,jpgFile);
		commonPage.hardWait(2000);
		String actualFileName=fileActionsPage.getFirstFileName(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, jpgFile, "Share");
		folderActionPage.enterInviteeName(driver, inviteeEmail);
		folderActionPage.clickOninvitePeopleHeading(driver);	
		folderActionPage.enterSharedNote(driver, sharedNoteMsg);
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
	//	myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");

		String link=readingEmails.getViewFileLink(subject,actualFileName);
		//loginPage.loginIntoApp(driver,inviteeEmail,testDataObj.getInviteePassword());
		driverIncognito=folderActionPage.openNewIncognitoTab();
		driverIncognito.get(link);

		//driverIncognito.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driverIncognito, inviteeEmail, testDataObj.getInviteePassword());
		//verify page heading
		String actualPageHeading=commonPage.getPageHeading(driverIncognito);
		softAssert.assertEquals(actualPageHeading, "Shared With Me","Page is not Redirected to shared with me section");
	//	myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");
		commonPage.closeCurrentWindow(driverIncognito);

	//	loginPage.loginIntoApp(driver,loginEmail,loginPassword);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver,jpgFile, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		ReportListener.logToReport("Verified AccessSharedFileFromMail Tests");	
		log.info("AccessSharedFileFromMail() Test Completed");
	}

	@Test(description="Change File Share Permission",priority=14)
	public void changeFileSharePermission() throws Exception {
		log.info("changeFileSharePermission() Test Started");
		softAssert = new SoftAssert();	
		String gifFile=testDataObj.getAnimatedGifFile();
		String sharedNoteMsg=testDataObj.getFolderSharedNoteMsg();
		String inviteeEmail=testDataObj.getInviteeEmail();
		String fileExactName=gifFile.trim().split("\\.")[0];	

		//Create a new folder
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");		
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath, gifFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver, fileAttachmentPath, gifFile);
		String actualFilesName=fileActionsPage.getFileName(driver, gifFile);
		softAssert.assertTrue(actualFilesName.contains(fileExactName),"File is not Uploaded");	
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, fileExactName, "Share");
		folderActionPage.enterInviteeName(driver, inviteeEmail);
		folderActionPage.clickOninvitePeopleHeading(driver);
		folderActionPage.SelectShareAction(driver, "Viewer");
		folderActionPage.enterSharedNote(driver, sharedNoteMsg);
		folderActionPage.clickOnDisableDownloadCheckBox(driver);
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
	//	myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");

		//verify shared folder on invitee Account
		driverIncognito=folderActionPage.openNewIncognitoTab();
		driverIncognito.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driverIncognito, inviteeEmail, testDataObj.getInviteePassword());
		commonPage.SelectSideBarMenu(driverIncognito, "Shared With Me");
		String actualFileName=fileActionsPage.getFileName(driverIncognito, gifFile);
		softAssert.assertTrue(actualFileName.contains(fileExactName),"File Name Is Not Same As Expected.");	
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driverIncognito, fileExactName,"Preview");
		commonPage.switchWindows(driverIncognito, 1);
		softAssert.assertFalse(previewPage.IsCommentIconDisplayed(driverIncognito), "comment icon is not Disabled");
		softAssert.assertFalse(previewPage.IsStickyNoteIconDisplayed(driverIncognito),"Sticky Note icon is not Disabled");
		commonPage.closeExtraTab(driverIncognito);
		commonPage.closeCurrentWindow(driverIncognito);
	//	myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");

		//Change Folder Permission
	//	loginPage.loginIntoApp(driver, loginEmail,loginPassword);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, fileExactName, "Share");
		folderActionPage.changeSharePermission(driver, "Comment");
		folderActionPage.clickOnSaveChangesBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
	//	myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");

		//verify shared folder on invitee Account
		driverIncognito1=folderActionPage.openNewIncognitoTab();
		driverIncognito1.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driverIncognito1, inviteeEmail, testDataObj.getInviteePassword());
	//	loginPage.loginIntoApp(driver, inviteeEmail, testDataObj.getInviteePassword());
		commonPage.SelectSideBarMenu(driverIncognito1, "Shared With Me");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driverIncognito1, fileExactName,"Preview");
		commonPage.switchWindows(driverIncognito1, 1);
		softAssert.assertTrue(previewPage.IsCommentIconDisplayed(driverIncognito1), "comment icon is not Enabled");
		softAssert.assertTrue(previewPage.IsStickyNoteIconDisplayed(driverIncognito1),"Sticky Note icon is not Enabled");
		commonPage.closeExtraTab(driverIncognito1);
		commonPage.closeCurrentWindow(driverIncognito1);
	//	commonPage.switchWindows(driverIncognito1, 0);
	//	myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");

		//Delete Folder
	//	loginPage.loginIntoApp(driver, loginEmail,loginPassword);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver,fileExactName, "Remove");
//		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		ReportListener.logToReport("Verified changeFileSharePermission Tests");	
		log.info("changeFileSharePermission() Test Completed");
	}

	@Test(description="Verify that User is able to Share Multiples Files With User",priority=15)
	public void ShareMultipleFiles() throws InterruptedException {
		log.info("ShareMultipleFiles() Test Started");
		softAssert = new SoftAssert();
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);

		//create Folder
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Folder");
		commonPage.enterName(driver, createfolderName);
		folderActionPage.clickOnCreateBtn(driver);		
		commonPage.SelectSideBarMenu(driver, "My Documents");
		List<String> allFoldersName = folderActionPage.checkIfNewFolderCreatedOrNot(driver, folderName);
		softAssert.assertTrue(allFoldersName.contains(createfolderName),"Folder doesn't get created");
		folderActionPage.openFolder(driver, createfolderName);		
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadMultipleFileAttachments(driver,fileAttachmentPath,pngFile, fileAttachmentPath,jpgFile, fileAttachmentPath, zipFile, fileAttachmentPath,pdfFile);
		commonPage.hardWait(3000);
		fileActionsPage.closeMultipleFileUploadContainerCloseBtn(driver);
		List<String>actualUploadedFiles=fileActionsPage.getFileNamesInList(driver);
		fileActionsPage.selectFiles(driver,actualUploadedFiles);
		commonPage.clickOnShareBtn(driver);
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
		List<String> actualSharedFileNames=fileActionsPage.getFileNames(driverIncognito);
		for(int i=0;i<actualUploadedFiles.size();i++) {
			softAssert.assertTrue(actualSharedFileNames.get(i).contains(actualUploadedFiles.get(i)),actualSharedFileNames.get(i)+" is Not Same As Expected");
		}
		commonPage.closeCurrentWindow(driverIncognito);
	//	myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");

	//	loginPage.loginIntoApp(driver, loginEmail, loginPassword);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.deleteUploadedFolder(driver,createfolderName, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		ReportListener.logToReport("Verified ShareMultipleFiles() Tests");	
		log.info("ShareMultipleFiles() Test Completed");
	}

	@Test(description="Verify that User is able to add multiples Files into Starred Section",priority=16)
	public void addMultipleFilesToStarredSection() throws InterruptedException {
		log.info("addMultipleFilesToStarredSection() Test Started");
		softAssert = new SoftAssert();
		String folderName="FolderData"+randInt;
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);

		//create Folder
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Folder");
		commonPage.enterName(driver, folderName);
		folderActionPage.clickOnCreateBtn(driver);	
		List<String> allFoldersName = folderActionPage.checkIfNewFolderCreatedOrNot(driver, folderName);
		softAssert.assertTrue(allFoldersName.contains(folderName),"Folder doesn't get created");
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.openFolder(driver, folderName);
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadMultipleFileAttachments(driver,fileAttachmentPath,pngFile, fileAttachmentPath,jpgFile, fileAttachmentPath, zipFile, fileAttachmentPath,pdfFile);
		commonPage.hardWait(3000);
		fileActionsPage.closeMultipleFileUploadContainerCloseBtn(driver);
		List<String>actualUploadedFiles=fileActionsPage.getFileNamesInList(driver);
		fileActionsPage.selectFiles(driver,actualUploadedFiles);
		fileActionsPage.clickOnMoreActionsBtn(driver);
		fileActionsPage.selectFileActionsMenufromTopBar(driver, "Add to Starred");

		commonPage.SelectSideBarMenu(driver, "Starred");
		List<String> actualSharedFileNames=fileActionsPage.getFileNames(driver);
		System.out.println(actualSharedFileNames);
		for(int i=0;i<actualUploadedFiles.size();i++) {
			softAssert.assertTrue(actualSharedFileNames.get(i).contains(actualUploadedFiles.get(i)),actualSharedFileNames.get(i)+" is Not Same As Expected");
		}
		System.out.println(actualUploadedFiles);

		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.deleteUploadedFolder(driver,folderName, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		ReportListener.logToReport("Verified ShareMultipleFiles() Tests");	
		log.info("addMultipleFilesToStarredSection() Test Completed");
	}

	@Test(description="Verify that User is able to download Multiples Files",priority=17)
	public void downloadMultipleFiles() throws InterruptedException, IOException {
		log.info("downloadMultipleFiles() Test Started");
		softAssert = new SoftAssert();
		fileOperations.makeDirectoryEmpty(downloadDataPath);
		String folderName="DataFolder"+randInt; 
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);

		//create Folder
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Folder");
		commonPage.enterName(driver, folderName);
		folderActionPage.clickOnCreateBtn(driver);		
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.openFolder(driver, folderName);
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadMultipleFileAttachments(driver,fileAttachmentPath,gifFile, testDataFilePath,newPngFile, fileAttachmentPath, zipFile, fileAttachmentPath,pdfFile);
		commonPage.hardWait(3000);
		fileActionsPage.closeMultipleFileUploadContainerCloseBtn(driver);
		List<String>actualUploadedFiles=fileActionsPage.getFileNamesInList(driver);
		System.out.println("File is"+actualUploadedFiles.size());
		fileActionsPage.selectFiles(driver,actualUploadedFiles);
		fileActionsPage.clickOnMoreActionsBtn(driver);
		fileActionsPage.selectFileActionsMenufromTopBar(driver, "Download");
		commonPage.hardWait(15000);	
		int fileCount=fileOperations.getFileCountOnDir(downloadDataPath);
		softAssert.assertEquals(fileCount,actualUploadedFiles.size(),"All Files Are Not Downloaded");
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.deleteUploadedFolder(driver,folderName, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		ReportListener.logToReport("Verified downloadMultipleFiles() Tests");	
		log.info("downloadMultipleFiles() Test Completed");
	}

//	@Test(description="Verify that User is able to move Multiple Files into Folder",priority=18)
	public void moveMultipleFilesIntoFolder() throws InterruptedException {
		log.info("moveMultipleFilesIntoFolder() Test Started");
		softAssert = new SoftAssert();
		String folderName="FolderTestt"+randInt;
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		//create Folder
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Folder");
		commonPage.enterName(driver, folderName);
		folderActionPage.clickOnCreateBtn(driver);	
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadMultipleFileAttachments(driver,fileAttachmentPath,pngFile, fileAttachmentPath,jpgFile, fileAttachmentPath, zipFile, fileAttachmentPath,pdfFile);
		commonPage.hardWait(3000);
		fileActionsPage.closeMultipleFileUploadContainerCloseBtn(driver);
		int countOfUploadedFiles=fileActionsPage.getSizeOfTickMarkIcon(driver);
		System.out.println(countOfUploadedFiles);
//
		List<String>actualUploadedFiles=fileActionsPage.getFileNamesInList(driver);
//
//		List<String>reverseListOfFiles=FileActionsPage.getreverseList(actualUploadedFiles);
		fileActionsPage.selectFiles(driver,actualUploadedFiles);
		fileActionsPage.clickOnMoreActionsBtn(driver);
		fileActionsPage.selectFileActionsMenufromTopBar(driver, "Move File");
		fileActionsPage.selectFolderNameFromDocumentContainer(driver, folderName);
		fileActionsPage.clickOnMoveToBtn(driver);

		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.openFolder(driver, folderName);
		List<String> actualMovedFileNames=fileActionsPage.getFileNames(driver);
//		for(int i=0;i<reverseListOfFiles.size();i++) {
//			softAssert.assertTrue(reverseListOfFiles.get(i).contains(reverseListOfFiles.get(i)),actualMovedFileNames.get(i)+" is Not Same As Expected");
//		}
		softAssert.assertEquals(countOfUploadedFiles, actualMovedFileNames.size(),"All selected files are not moved.");
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.deleteUploadedFolder(driver,folderName, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		ReportListener.logToReport("Verified moveMultipleFilesIntoFolder() Tests");	
		log.info("moveMultipleFilesIntoFolder() Test Completed");
	}

	@Test(description = "Copy file Shareable Link With Can Comment Permission", priority =19)
	public void CopyShareFileLinkWithCanCommentPermission() throws Exception {
		log.info("CopyShareFileLinkWithCanCommentPermission() Test Started");
		softAssert = new SoftAssert();
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath, pngFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver, fileAttachmentPath, pngFile);
		String uploadedFileName = fileActionsPage.getFirstFileName(driver);
		List<String> uploadedFileList = fileActionsPage.getAllFileNames(driver);
		softAssert.assertTrue(uploadedFileList.contains(uploadedFileName), "File is Not Uploaded.");
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, pngFile, "Share");
		String actualCopyLink=folderActionPage.getShareLinkText(driver);
		folderActionPage.clickOnCancelBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
		myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");
		commonPage.hardWait(3000);
		driver.get(actualCopyLink);
		videoProofingPage.enterAnonymousName(driver, testDataObj.getUserName());
		videoProofingPage.clickOnStartReviewingBtn(driver);
		softAssert.assertTrue(videoProofingPage.IsCommentIconDisplayed(driver), "comment icon is not displayed");
		softAssert.assertTrue(videoProofingPage.IsStickyNoteIconDisplayed(driver),"Sticky Note icon is not displayed");
		softAssert.assertTrue(videoProofingPage.IsDownloadBtnDisplayed(driver),"Download Option is Not displayed");
		commonPage.closeExtraTab(driver);

		//Delete Shared File4
		driver.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
	//	loginPage.loginIntoApp(driver, loginEmail, loginPassword);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver,pngFile, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		ReportListener.logToReport("Verified CopyShareFileLinkWithCanCommentPermission Tests");	
		log.info("CopyShareFileLinkWithCanCommentPermission() Test Completed");
	}

	@Test(description = "Copy File shareable Link With Can View Permission", priority =20)
	public void CopyShareFileLinkWithCanViewPermission() throws Exception {
		log.info("CopyShareFileLinkWithCanViewPermission() Test Started");
		softAssert = new SoftAssert();
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath, pdfFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver, fileAttachmentPath, pdfFile);
		String uploadedFileName = fileActionsPage.getFirstFileName(driver);
		List<String> uploadedFileList = fileActionsPage.getAllFileNames(driver);
		softAssert.assertTrue(uploadedFileList.contains(uploadedFileName), "File is Not Uploaded.");
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, pdfFile, "Share");
		fileActionsPage.SelectCopyLinkOption(driver,"View");
		String actualCopyLink=folderActionPage.getShareLinkText(driver);
		folderActionPage.clickOnCancelBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
		myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");
		commonPage.hardWait(3000);
		driver.get(actualCopyLink);
		softAssert.assertFalse(videoProofingPage.IsStartRevieweingBtnDisplayed(driver),"PopUp For Enter name is Displayed");
		softAssert.assertTrue(videoProofingPage.IsDownloadBtnDisplayed(driver),"Download Button is not Displayed");
		softAssert.assertFalse(videoProofingPage.IsCommentIconDisplayed(driver), "comment icon is not displayed");
		softAssert.assertFalse(videoProofingPage.IsStickyNoteIconDisplayed(driver),"Sticky Note icon is not displayed");
		commonPage.closeExtraTab(driver);

		//Delete Shared File4
		driver.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
	//	loginPage.loginIntoApp(driver, loginEmail, loginPassword);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver,pdfFile, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		ReportListener.logToReport("Verified CopyShareFileLinkWithCanViewPermission Tests");	
		log.info("CopyShareFileLinkWithCanViewPermission() Test Completed");
	}

	@Test(description = "Copy Sharable file Link With Disable Download Permission", priority =21)
	public void CopyShareFileLinkWithDisableDownloadPermission() throws Exception {
		log.info("CopyShareFileLinkWithDisableDownloadPermission() Test Started");
		softAssert = new SoftAssert();
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath, pngFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver, fileAttachmentPath, pngFile);
		String uploadedFileName = fileActionsPage.getFirstFileName(driver);
		List<String> uploadedFileList = fileActionsPage.getAllFileNames(driver);
		softAssert.assertTrue(uploadedFileList.contains(uploadedFileName), "File is Not Uploaded.");
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, pngFile, "Share");
		folderActionPage.clickOnDisableDownloadCheckBox(driver);
		
		String actualCopyLink=folderActionPage.getShareLinkText(driver);
		folderActionPage.clickOnCancelBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
		myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");
		commonPage.hardWait(3000);
		driver.get(actualCopyLink);
		videoProofingPage.enterAnonymousName(driver, testDataObj.getUserName());
		videoProofingPage.clickOnStartReviewingBtn(driver);
		softAssert.assertTrue(videoProofingPage.IsCommentIconDisplayed(driver), "comment icon is not displayed");
		softAssert.assertTrue(videoProofingPage.IsStickyNoteIconDisplayed(driver),"Sticky Note icon is not displayed");
		softAssert.assertFalse(videoProofingPage.IsDownloadBtnDisplayed(driver),"Download Option is Not Disabled");
		commonPage.closeExtraTab(driver);

		//Delete Shared File4
		driver.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
	//	loginPage.loginIntoApp(driver, loginEmail, loginPassword);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver,pngFile, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		ReportListener.logToReport("Verified CopyShareFileLinkWithDisableDownloadPermission Tests");	
		log.info("CopyShareFileLinkWithDisableDownloadPermission() Test Completed");
	}


	@Test(description="Share file With Allow Comment Functionality",priority=22)
	public void ShareFileWithAllowCommentWithoutLoginPermission() throws Exception {
		log.info("ShareFileWithAllowCommentWithoutLoginPermission() Test Started");
		softAssert = new SoftAssert();	
		String pngFile=testDataObj.getVideoFile();

		//Uploading a File
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver,"Mail Settings");
		emailSettingsPage.clickOnMailSettingsHeaderTab(driver,"Templates");
		templatePage.clickDeleteAllExistingTemplate(driver);
		
		commonPage.SelectSideBarMenu(driver,"My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,pngFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,pngFile);
		commonPage.hardWait(2000);
		String actualFileName=fileActionsPage.getFirstFileName(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, pngFile, "Share");
		folderActionPage.enterInviteeName(driver, inviteeEmail);
		folderActionPage.clickOninvitePeopleHeading(driver);	
		folderActionPage.enterSharedNote(driver, sharedNoteMsg);
		folderActionPage.clickOnAllowCommentCheckBox(driver);
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
		myProfilePage.SelectProfileSubMenuValue(driver, "Logout");

		String link=readingEmails.getViewFileLink(subject,actualFileName);
		System.out.print("testung"+link);
		driver.get(link);
		videoProofingPage
		.enterAnonymousName(driver, testDataObj.getUserName());
		videoProofingPage.clickOnStartReviewingBtn(driver);
		videoProofingPage.selectValueFromDownloadDropDown(driver,"File");
		videoProofingPage.clickOnApproveBtn(driver);
		videoProofingPage.clickOnYesBtn(driver);
		softAssert.assertTrue(videoProofingPage.IsCommentIconDisplayed(driver), "comment icon is not displayed");
		softAssert.assertTrue(videoProofingPage.IsStickyNoteIconDisplayed(driver),"Sticky Note icon is not displayed");
		softAssert.assertTrue(videoProofingPage.IsFreeHandToolDisplayed(driver), "Free Hand Tool is not Displayed");
		softAssert.assertTrue(videoProofingPage.IsArrowIconDisplayed(driver),"Arrow Icon is not Displayed");
		commonPage.closeExtraTab(driver);

		//Delete Shared File
		driver.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driver, loginEmail, loginPassword);
		boolean isFileDownloaded=fileOperations.isFileExist(actualFileName, downloadDataPath);
		softAssert.assertTrue(isFileDownloaded, "Downloaded Files Does not Exist in Specified Path");	
		String actualName=previewPage.getApproveRejectList(driver);
		softAssert.assertTrue(actualName.contains(testDataObj.getUserName()),"Shared User Name is not Same As Expected");
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver,pngFile, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		ReportListener.logToReport("Verified ShareFileWithAllowCommentWithoutLoginPermission Tests");	
		log.info("ShareFileWithAllowCommentWithoutLoginPermission() Test Completed");
	}
	
	@Test(description="Share file With Allow Comment Functionality And Can View permission",priority=23)
	public void ShareFileWithAllowCommentWithoutLoginAndCanViewPermission() throws Exception {
		log.info("ShareFileWithAllowCommentWithoutLoginPermission() Test Started");
		softAssert = new SoftAssert();	
		String pdfFile=testDataObj.getPdfFile();

		//Uploading a File
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver,"Mail Templates");
		templatePage.clickDeleteAllExistingTemplate(driver);
		commonPage.SelectSideBarMenu(driver,"My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,pdfFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,pdfFile);
		commonPage.hardWait(2000);
		String actualFileName=fileActionsPage.getFirstFileName(driver);

		//share file With other User
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, pdfFile, "Share");
		folderActionPage.enterInviteeName(driver, inviteeEmail);
		folderActionPage.clickOninvitePeopleHeading(driver);	
		folderActionPage.SelectShareAction(driver, "Viewer");
		folderActionPage.enterSharedNote(driver, sharedNoteMsg);
		folderActionPage.clickOnAllowCommentCheckBox(driver);
		//folderActionPage.clickOnDisableDownloadCheckBox(driver);
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
		myProfilePage.SelectProfileSubMenuValue(driver, "Logout");

		String link=readingEmails.getViewFileLink(subject,actualFileName);
		driver.get(link);
		videoProofingPage.enterAnonymousName(driver, testDataObj.getUserName());
		videoProofingPage.clickOnStartReviewingBtn(driver);
		softAssert.assertFalse(videoProofingPage.IsCommentIconDisplayed(driver), "comment icon is not displayed");
		softAssert.assertFalse(videoProofingPage.IsStickyNoteIconDisplayed(driver),"Sticky Note icon is not displayed");
		softAssert.assertFalse(videoProofingPage.IsFreeHandToolDisplayed(driver), "Free Hand Tool is not Displayed");
		softAssert.assertFalse(videoProofingPage.IsArrowIconDisplayed(driver),"Arrow Icon is not Displayed");
		commonPage.closeExtraTab(driver);

		//Delete Shared File
		driver.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driver, loginEmail, loginPassword);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver,pdfFile, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		ReportListener.logToReport("Verified ShareFileWithAllowCommentWithoutLoginPermission Tests");	
		log.info("ShareFileWithAllowCommentWithoutLoginPermission() Test Completed");
	}

	@AfterClass (alwaysRun = true)
	public void tearDown()
	{
		this.driver.quit();
		this.driver = null;
	}
}
