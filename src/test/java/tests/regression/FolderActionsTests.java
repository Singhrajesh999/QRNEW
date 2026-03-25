package tests.regression;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.ParseException;
import java.util.ArrayList;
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
import pages.EmailSettingsPage;
import pages.FileActionsPage;
import pages.FolderActionPage;
import pages.LoginPage;
import pages.MyProfilePage;
import pages.PreviewPage;
import pages.TemplatePage;
import pages.TrashSectionPage;
import pages.VideoProofingPage;
import testData.TestData;
import utils.FileOperations;
import utils.GenericMethods;
import utils.ReadingEmails;

public class FolderActionsTests {
	SoftAssert softAssert;
	Logger log=null;
	public RemoteWebDriver driver;
	public DriverFactory driverFactory;

	Constants constants = new Constants();
	FileOperations fileOperations = new FileOperations();
	GenericMethods genericMethods= new GenericMethods();
	FolderActionPage folderActionPage= new FolderActionPage();
	TrashSectionPage trashSectionPage=new TrashSectionPage();
	ReadingEmails readingEmails=new ReadingEmails();
	EmailSettingsPage emailSettingsPage=new EmailSettingsPage();
	FileActionsPage fileActionsPage=new FileActionsPage();
	PreviewPage previewPage=new PreviewPage();
	TestData testDataObj= new TestData();
	LoginPage loginPage=new LoginPage();
	MyProfilePage myProfilePage=new MyProfilePage();
	CommonPage commonPage= new CommonPage();
	VideoProofingPage videoProofingPage= new VideoProofingPage();
	TemplatePage templatePage=new TemplatePage();

	int randInt=commonPage.generateRndmInt(driver);
	String loginEmail=testDataObj.getUserLoginEmail();
	String loginpassword=testDataObj.getLoginPassword();
	String gmailLogin=testDataObj.getGmailId();
	String gmailPassword=testDataObj.getGmailPwd();
	String jpgFile=testDataObj.getJpgFile();
	String folderName="TestFolder"+randInt;
	String newFolderName="TestNewFolder"+randInt;
	String subject=testDataObj.getFolderSharedDefaultMailSubject();


	//Bulk data file Path
	String fileAttachmentPath=System.getProperty("user.dir")+File.separator +"bulkData"+File.separator;
	//test Data Download Path
	Path currentRelativePath = Paths.get("");
	String path = currentRelativePath.toAbsolutePath().toString();
	String downloadDataPath = path + File.separator + "testDownloadedItems" + File.separator;
	RemoteWebDriver driverIncognito=null;
	RemoteWebDriver driverIncognito1=null;


	@BeforeClass(alwaysRun = true)
	public void loginIntoApp() throws Exception 
	{
		log = Logger.getLogger(FolderActionsTests.class);
		PropertyConfigurator.configure(constants.CONFIG_LOG4J_FILE_PATH);
		this.driverFactory = new DriverFactory();
		this.driver = DriverFactory.getDriver();
		DriverFactory.setDriverFactory(this.driverFactory);
		this.driver.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		log.info("URL is entered in browser");
		loginPage.loginIntoApp(driver, loginEmail, loginpassword);
		commonPage.waitForInvisibilityOfLoader(driver);
	}

	@Test(description="Verify that User is able to Create,Rename,Delete Folder",priority=1)
	public void CreateRenameDeleteFolder() throws ConfigurationException, IOException, ParseException {
		log.info("CreateRenameDeleteFolder() Test Started");
		softAssert = new SoftAssert();	

		commonPage.WaitForLogo(driver);
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Folder");
		commonPage.enterName(driver, folderName);
		folderActionPage.clickOnCreateBtn(driver);
		String actualSuccessfullMsg=commonPage.getFlashMsg(driver);
		softAssert.assertEquals(actualSuccessfullMsg,testDataObj.getExpectedFolderCreatedMsg(), "Folder created Succesfully Msg is not As Expected");
		commonPage.SelectSideBarMenu(driver,"My Documents");
		//Verify Created Folder Data
		String actualFolderName=folderActionPage.getFolderName(driver, folderName);
		softAssert.assertEquals(actualFolderName, folderName,"Folder Name Is Not Same As Expected.");

		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.hardWait(2000);
		folderActionPage.rightClickOnParticularFolderAndSelectOption(driver, folderName, "Rename");
		softAssert.assertEquals(commonPage.getDialogueContainerHeading(driver),"Rename Folder","Dialouge Container Heading is Not Same As Expected");
		commonPage.enterName(driver,newFolderName);
		folderActionPage.clickOnOKBtn(driver);
		String actualMsg=commonPage.getFlashMsg(driver);
		softAssert.assertEquals(actualMsg,testDataObj.getExpectedFolderRenamedMsg(), "Folder Renamed Succesfully Msg is not As Expected");
		String actualFoldersName=folderActionPage.getFolderName(driver, newFolderName);
		softAssert.assertEquals(actualFoldersName, newFolderName,"Updated Folder Name Is Not Same As Expected.");

		//Delete Folder
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.hardWait(2000);
		folderActionPage.rightClickOnParticularFolderAndSelectOption(driver, newFolderName, "Remove");
		String actualDeleteHeading=commonPage.getDialogueContainerHeading(driver);
		softAssert.assertEquals(actualDeleteHeading,"Delete Folder","Dialouge Container Heading is Not Same As Expected");
		folderActionPage.clickOnOKBtn(driver);	
		String actualDeleteMsg=commonPage.getFlashMsg(driver);
		softAssert.assertEquals(actualDeleteMsg,testDataObj.getExpectedFolderTrashedMsg(), "Folder Trashed Succesfully Msg is not As Expected");
		commonPage.clickChangeToListView(driver);
		List<String> allFolderNames = folderActionPage.getAllFolderNames(driver);
		softAssert.assertFalse(allFolderNames.contains(newFolderName),"Folder Is Not Removed From My Documents");	
		softAssert.assertAll();
		ReportListener.logToReport("Verified CreateRenameDeleteFolder Tests");	
		log.info("CreateRenameDeleteFolder() Test Completed");
	}

	@Test(description="Verify that User is able to Create a Folder From My Documents link",priority=2)
	public void CreatefolderWithMyDocumentsLink() throws ConfigurationException, IOException, ParseException {
		log.info("CreatefolderWithMyDocumentsLink() Test Started");
		softAssert = new SoftAssert();	
		String CreateFolderName="Folder"+randInt;
		commonPage.WaitForLogo(driver);
		folderActionPage.hardWait(5000);
		commonPage.waitForInvisibilityOfLoader(driver);
		folderActionPage.rightclickOnMyDocumentLinkAndClickOnNewFolder(driver);
		commonPage.enterName(driver, CreateFolderName);
		folderActionPage.clickOnCreateBtn(driver);
		commonPage.SelectSideBarMenu(driver,"My Documents");
		String actualFolderName=folderActionPage.getFolderName(driver, CreateFolderName);
		softAssert.assertEquals(actualFolderName, CreateFolderName,"Folder Name Is Not Same As Expected.");

		//Delete Folder
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.deleteUploadedFolder(driver,CreateFolderName, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		ReportListener.logToReport("Verified CreatefolderWithMyDocumentsLink Tests");	
		log.info("CreatefolderWithMyDocumentsLink() Test Completed");
	}

	@Test(description="Share a Folder",priority=3)
	public void Sharefolder() throws Exception {
		log.info("Sharefolder() Test Started");
		softAssert = new SoftAssert();	
		String folderName="FolderTest"+randInt;
		String sharedNoteMsg=testDataObj.getFolderSharedNoteMsg();
		String inviteeEmail=testDataObj.getInviteeEmail();
		String fileExactName=jpgFile.trim().split("\\.")[0];	
		String smtpHost=testDataObj.getSmtpHostName();
		String smtpUser=testDataObj.getSmtpUserName();
		String smtpPwd=testDataObj.getSmtpPwd();
		String smtpPortNo=testDataObj.getSmtpPortNo();

		//Create a new folder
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
		commonPage.SelectNewBtnMenuValue(driver, "Folder");
		commonPage.enterName(driver, folderName);
		folderActionPage.clickOnCreateBtn(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		String actualFolderName=folderActionPage.getFolderName(driver, folderName);
		softAssert.assertEquals(actualFolderName, folderName,"Folder Name Is Not Same As Expected.");
		folderActionPage.openFolder(driver, folderName);
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath, jpgFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver, fileAttachmentPath, jpgFile);
		String actualFilesName=fileActionsPage.getFileName(driver, jpgFile);
		softAssert.assertTrue(actualFilesName.contains(fileExactName),"File is not Uploaded");	
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.rightClickOnParticularFolderAndSelectOption(driver, folderName, "Share");
		folderActionPage.enterInviteeName(driver, inviteeEmail);
		String actualCopyLink=folderActionPage.getShareLinkText(driver);
		folderActionPage.clickOninvitePeopleHeading(driver);
		folderActionPage.enterSharedNote(driver, sharedNoteMsg);
		folderActionPage.clickOnShareBtn(driver);
		softAssert.assertTrue(actualCopyLink.contains(testDataObj.getUrl()),"App Url is not Same as Expected");		//Verify SuccessFull Msg
		folderActionPage.clickOnDoneBtn(driver);

		driverIncognito=folderActionPage.openNewIncognitoTab();
		driverIncognito.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driverIncognito, inviteeEmail, testDataObj.getInviteePassword());
		commonPage.SelectSideBarMenu(driverIncognito, "Shared With Me");
		commonPage.hardWait(2000);
		//Verify Folder Name
		String actualFolderOnInviteeSide=folderActionPage.getFolderName(driverIncognito, folderName);
		softAssert.assertEquals(actualFolderOnInviteeSide, folderName,"Folder Name Is Not Same As Expected.");
		folderActionPage.openFolder(driverIncognito, folderName);
		commonPage.hardWait(2000);
		//verify File Name
		String actualFileName=fileActionsPage.getFileName(driverIncognito, jpgFile);
		softAssert.assertTrue(actualFileName.contains(fileExactName),"File Name Is Not Same As Expected.");	
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driverIncognito, jpgFile, "Preview");
		commonPage.switchWindows(driverIncognito, 1);
		softAssert.assertTrue(previewPage.IsCommentIconDisplayed(driverIncognito), "comment icon is not displayed");
		softAssert.assertTrue(previewPage.IsStickyNoteIconDisplayed(driverIncognito),"Sticky Note icon is not displayed");
		commonPage.closeExtraTab(driverIncognito);
		commonPage.closeCurrentWindow(driverIncognito);	
		boolean status=readingEmails.isMailBodyContentDisplayed(gmailLogin, gmailPassword, subject,folderName);
		softAssert.assertTrue(status,"Default folder Share Mail is not coming");

		//Delete Share Folder
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.deleteUploadedFolder(driver,folderName, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		ReportListener.logToReport("Verified Sharefolder Tests");	
		log.info("Sharefolder() Test Completed");
	}

	@Test(description="UnShare a Folder",priority=4)
	public void UnSharefolder() throws Exception {
		log.info("UnSharefolder() Test Started");
		softAssert = new SoftAssert();	
		String folderName="TestData"+randInt;
		String sharedNoteMsg=testDataObj.getFolderSharedNoteMsg();
		String inviteeEmail=testDataObj.getInviteeEmail();

		//Create a new folder
		folderActionPage.closeIncognitoWindow(driverIncognito);
		commonPage.WaitForLogo(driver);
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Folder");
		commonPage.enterName(driver, folderName);
		folderActionPage.clickOnCreateBtn(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		String actualFolderName=folderActionPage.getFolderName(driver, folderName);
		softAssert.assertEquals(actualFolderName, folderName,"Folder Name Is Not Same As Expected.");
		folderActionPage.rightClickOnParticularFolderAndSelectOption(driver, folderName, "Share");
		folderActionPage.enterInviteeName(driver, inviteeEmail);
		folderActionPage.clickOninvitePeopleHeading(driver);
		folderActionPage.enterSharedNote(driver, sharedNoteMsg);
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);

		driverIncognito=folderActionPage.openNewIncognitoTab();
		driverIncognito.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driverIncognito, inviteeEmail, testDataObj.getInviteePassword());
		commonPage.SelectSideBarMenu(driverIncognito, "Shared With Me");
		commonPage.hardWait(2000);
		String actualFolderOnInviteeSide=folderActionPage.getFolderName(driverIncognito, folderName);
		softAssert.assertEquals(actualFolderOnInviteeSide, folderName,"Folder Name Is Not Same As Expected.");
		folderActionPage.closeCurrentWindow(driverIncognito);
		folderActionPage.rightClickOnParticularFolderAndSelectOption(driver, folderName, "Share");
		folderActionPage.removeInviteeNameFromList(driver, inviteeEmail);
		folderActionPage.clickOnSaveChangesBtn(driver);
		folderActionPage.clickOnCancelBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);

		driverIncognito1=folderActionPage.openNewIncognitoTab();
		driverIncognito1.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driverIncognito1, inviteeEmail, testDataObj.getInviteePassword());
		commonPage.SelectSideBarMenu(driverIncognito1, "Shared With Me");
		List<String> actualName=folderActionPage.getAllFolderNames(driverIncognito1);
		softAssert.assertFalse(actualName.contains(folderName),"Specified Folder is not UnShared");
		folderActionPage.closeCurrentWindow(driverIncognito1);

		//Delete Share Folder	
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.deleteUploadedFolder(driver,folderName, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		ReportListener.logToReport("Verified UnSharefolder Tests");	
		log.info("UnSharefolder() Test Completed");
	}

	@Test(description="Share Folder With Disable Download Permission",priority=5)
	public void SharefolderWithDisableDownloadPermision() throws Exception {
		log.info("SharefolderWithDisableDownloadPermision() Test Started");
		softAssert = new SoftAssert();	
		String folderName="Data"+randInt;
		String sharedNoteMsg=testDataObj.getFolderSharedNoteMsg();
		String inviteeEmail=testDataObj.getInviteeEmail();
		String fileExactName=jpgFile.trim().split("\\.")[0];
		String smtpHost=testDataObj.getSmtpHostName();
		String smtpUser=testDataObj.getSmtpUserName();
		String smtpPwd=testDataObj.getSmtpPwd();
		String smtpPortNo=testDataObj.getSmtpPortNo();


		//Create a new folder
		folderActionPage.closeIncognitoWindow(driverIncognito1);
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "Mail Settings");
		emailSettingsPage.clickOnMailSettingsHeaderTab(driver,"SMTP Settings");
		emailSettingsPage.clickOnCustomSMTPCheckBox(driver);
		emailSettingsPage.clickOnResetBtn(driver);
		emailSettingsPage.clickOnSaveBtn(driver);
		commonPage.SelectSideBarMenu(driver, "Mail Settings");
		emailSettingsPage.VerifyIsEmailSettingsFormReset(driver, softAssert, smtpHost, smtpUser, smtpPwd, smtpPortNo);
		emailSettingsPage.clickOnMailSettingsHeaderTab(driver, "Templates");
		templatePage.clickDeleteAllExistingTemplate(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Folder");
		commonPage.enterName(driver, folderName);
		folderActionPage.clickOnCreateBtn(driver);
		String actualName=folderActionPage.getFolderName(driver, folderName);
		softAssert.assertEquals(actualName, folderName,"Folder Is Not Created");
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.openFolder(driver, folderName);
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath, jpgFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver, fileAttachmentPath, jpgFile);
		String actualFilesName=fileActionsPage.getFileName(driver, jpgFile);
		softAssert.assertTrue(actualFilesName.contains(fileExactName),"File is not Uploaded");	
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.rightClickOnParticularFolderAndSelectOption(driver, folderName, "Share");
		folderActionPage.enterInviteeName(driver, inviteeEmail);
		folderActionPage.clickOninvitePeopleHeading(driver);
		folderActionPage.clickOnDisableDownloadCheckBox(driver);
		folderActionPage.enterSharedNote(driver, sharedNoteMsg);
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);

		//verify shared folder on invitee Account
		driverIncognito=folderActionPage.openNewIncognitoTab();
		driverIncognito.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driverIncognito, inviteeEmail, testDataObj.getInviteePassword());
		commonPage.SelectSideBarMenu(driverIncognito, "Shared With Me");
		commonPage.hardWait(2000);
		//Verify Folder Name
		String actualFolderOnInviteeSide=folderActionPage.getFolderName(driverIncognito, folderName);
		softAssert.assertEquals(actualFolderOnInviteeSide, folderName,"Folder Name Is Not Same As Expected.");
		folderActionPage.openFolder(driverIncognito, folderName);
		commonPage.hardWait(2000);
		String actualFileName=fileActionsPage.getFileName(driverIncognito, jpgFile);
		softAssert.assertTrue(actualFileName.contains(fileExactName),"File Name Is Not Same As Expected.");	
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driverIncognito, fileExactName,"Preview");
		commonPage.switchWindows(driverIncognito, 1);
		softAssert.assertFalse(videoProofingPage.IsDownloadBtnDisplayed(driverIncognito),"Download Option is Not Disabled");
		softAssert.assertTrue(videoProofingPage.IsCommentIconDisplayed(driverIncognito), "comment icon is not displayed");
		softAssert.assertTrue(videoProofingPage.IsStickyNoteIconDisplayed(driverIncognito),"Sticky Note icon is not displayed");
		commonPage.closeExtraTab(driverIncognito);
		commonPage.closeCurrentWindow(driverIncognito);
		boolean status=readingEmails.isMailBodyContentDisplayed(gmailLogin, gmailPassword, subject,folderName);
		softAssert.assertTrue(status,"Default folder Share Mail is not coming");

		//Delete Share Folder
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.deleteUploadedFolder(driver,folderName, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		ReportListener.logToReport("Verified SharefolderWithDisableDownloadPermision Tests");	
		log.info("SharefolderWithDisableDownloadPermision() Test Completed");
	}

	@Test(description="Share Folder With Can View Permission",priority=6)
	public void SharefolderWithCanViewPermission() throws Exception {
		log.info("SharefolderWithCanViewPermission() Test Started");
		softAssert = new SoftAssert();	
		String gifFile=testDataObj.getAnimatedGifFile();
		String folderName="NewFolder"+randInt;
		String sharedNoteMsg=testDataObj.getFolderSharedNoteMsg();
		String inviteeEmail=testDataObj.getInviteeEmail();
		String fileExactName=gifFile.trim().split("\\.")[0];	

		//Create a new folder
		folderActionPage.closeIncognitoWindow(driverIncognito);
		//	commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Folder");
		commonPage.enterName(driver, folderName);
		folderActionPage.clickOnCreateBtn(driver);
		//Verify Folder Name
		String actualName=folderActionPage.getFolderName(driver, folderName);
		softAssert.assertEquals(actualName, folderName,"Folder Is Not Created");
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.openFolder(driver, folderName);
	//	commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath, gifFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver, fileAttachmentPath, gifFile);
		String actualFilesName=fileActionsPage.getFileName(driver, gifFile);
		softAssert.assertTrue(actualFilesName.contains(fileExactName),"File is not Uploaded");	
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.rightClickOnParticularFolderAndSelectOption(driver, folderName, "Share");
		folderActionPage.enterInviteeName(driver, inviteeEmail);
		folderActionPage.clickOninvitePeopleHeading(driver);
		folderActionPage.SelectShareAction(driver, "Viewer");
		folderActionPage.enterSharedNote(driver, sharedNoteMsg);		
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);

		//verify shared folder on invitee Account
		driverIncognito=folderActionPage.openNewIncognitoTab();
		driverIncognito.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driverIncognito, inviteeEmail, testDataObj.getInviteePassword());
		commonPage.SelectSideBarMenu(driverIncognito, "Shared With Me");
		commonPage.hardWait(2000);
		//Verify Folder Name
		String actualFolderOnInviteeSide=folderActionPage.getFolderName(driverIncognito, folderName);
		softAssert.assertEquals(actualFolderOnInviteeSide, folderName,"Folder Name Is Not Same As Expected.");
		folderActionPage.openFolder(driverIncognito, folderName);
		commonPage.hardWait(2000);
		String actualFileName=fileActionsPage.getFileName(driverIncognito, gifFile);
		softAssert.assertTrue(actualFileName.contains(fileExactName),"File Name Is Not Same As Expected.");	
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driverIncognito, fileExactName,"Preview");
		commonPage.switchWindows(driverIncognito, 1);
		softAssert.assertTrue(previewPage.IsDownloadBtnDisplayed(driverIncognito),"Download Option is Not displayed");
		softAssert.assertFalse(previewPage.IsCommentIconDisplayed(driverIncognito), "comment icon is not Disabled");
		softAssert.assertFalse(previewPage.IsStickyNoteIconDisplayed(driverIncognito),"Sticky Note icon is not Disabled");
		commonPage.closeExtraTab(driverIncognito);
		commonPage.closeCurrentWindow(driverIncognito);

		//Delete Share Folder
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.deleteUploadedFolder(driver,folderName, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		ReportListener.logToReport("Verified SharefolderWithCanViewPermission Tests");	
		log.info("SharefolderWithCanViewPermission() Test Completed");
	}

	@Test(description="Share Folder With Can Comment Permission",priority=7)
	public void SharefolderWithCanCommentPermision() throws Exception {
		log.info("SharefolderWithCanCommentPermision() Test Started");
		softAssert = new SoftAssert();	
		String pngFile=testDataObj.getPngFile();
		String folderName="folderNew"+randInt;
		String sharedNoteMsg=testDataObj.getFolderSharedNoteMsg();
		String inviteeEmail=testDataObj.getInviteeEmail();
		String fileExactName=pngFile.trim().split("\\.")[0];	

		//Create a new folder
		folderActionPage.closeIncognitoWindow(driverIncognito);
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Folder");
		commonPage.enterName(driver, folderName);
		folderActionPage.clickOnCreateBtn(driver);
		//Verify Folder Name
		String actualName=folderActionPage.getFolderName(driver, folderName);
		softAssert.assertEquals(actualName, folderName,"Folder Is Not Created");
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.openFolder(driver, folderName);
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath, pngFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver, fileAttachmentPath, pngFile);
		String actualFilesName=fileActionsPage.getFileName(driver, pngFile);
		softAssert.assertTrue(actualFilesName.contains(fileExactName),"File is not Uploaded");	
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.rightClickOnParticularFolderAndSelectOption(driver, folderName, "Share");
		folderActionPage.enterInviteeName(driver, inviteeEmail);
		folderActionPage.clickOninvitePeopleHeading(driver);
		folderActionPage.SelectShareAction(driver, "Commenter");
		folderActionPage.enterSharedNote(driver, sharedNoteMsg);	
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);

		//verify shared folder on invitee Account
		driverIncognito=folderActionPage.openNewIncognitoTab();
		driverIncognito.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driverIncognito, inviteeEmail, testDataObj.getInviteePassword());	
		commonPage.SelectSideBarMenu(driverIncognito, "Shared With Me");
		commonPage.hardWait(2000);
		//Verify Folder Name
		String actualFolderOnInviteeSide=folderActionPage.getFolderName(driverIncognito, folderName);
		softAssert.assertEquals(actualFolderOnInviteeSide, folderName,"Folder Name Is Not Same As Expected.");
		folderActionPage.openFolder(driverIncognito, folderName);
		commonPage.hardWait(2000);
		String actualFileName=fileActionsPage.getFileName(driverIncognito, pngFile);
		softAssert.assertTrue(actualFileName.contains(fileExactName),"File Name Is Not Same As Expected.");	
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driverIncognito, fileExactName,"Preview");
		commonPage.switchWindows(driverIncognito, 1);
		softAssert.assertTrue(videoProofingPage.IsDownloadBtnDisplayed(driverIncognito),"Download Option is Not Disabled");
		softAssert.assertTrue(videoProofingPage.IsCommentIconDisplayed(driverIncognito), "comment icon is not displayed");
		softAssert.assertTrue(videoProofingPage.IsStickyNoteIconDisplayed(driverIncognito),"Sticky Note icon is not displayed");
		commonPage.closeExtraTab(driverIncognito);
		commonPage.closeCurrentWindow(driverIncognito);

		//Delete Share Folder
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.deleteUploadedFolder(driver,folderName, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		ReportListener.logToReport("Verified SharefolderWithCanCommentPermision Tests");	
		log.info("SharefolderWithCanCommentPermision() Test Completed");
	}

	@Test(description="Change Folder Share Permission",priority=8)
	public void changeFolderSharePermission() throws Exception {
		log.info("changeFolderSharePermission() Test Started");
		softAssert = new SoftAssert();	
		String gifFile=testDataObj.getAnimatedGifFile();
		String folderName="Fol"+randInt;
		String sharedNoteMsg=testDataObj.getFolderSharedNoteMsg();
		String inviteeEmail=testDataObj.getInviteeEmail();
		String fileExactName=gifFile.trim().split("\\.")[0];	

		//Create a new folder
		folderActionPage.closeIncognitoWindow(driverIncognito);
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Folder");
		commonPage.enterName(driver, folderName);
		folderActionPage.clickOnCreateBtn(driver);
		//Verify Folder Name
		String actualName=folderActionPage.getFolderName(driver, folderName);
		softAssert.assertEquals(actualName, folderName,"Folder Is Not Created");
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.openFolder(driver, folderName);
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath, gifFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver, fileAttachmentPath, gifFile);
		String actualFilesName=fileActionsPage.getFileName(driver, gifFile);
		softAssert.assertTrue(actualFilesName.contains(fileExactName),"File is not Uploaded");	
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.rightClickOnParticularFolderAndSelectOption(driver, folderName, "Share");
		folderActionPage.enterInviteeName(driver, inviteeEmail);
		folderActionPage.clickOninvitePeopleHeading(driver);
		folderActionPage.SelectShareAction(driver, "Viewer");
		folderActionPage.enterSharedNote(driver, sharedNoteMsg);	
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);

		//verify shared folder on invitee Account
		driverIncognito=folderActionPage.openNewIncognitoTab();
		driverIncognito.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driverIncognito, inviteeEmail, testDataObj.getInviteePassword());	
		commonPage.SelectSideBarMenu(driverIncognito, "Shared With Me");
		commonPage.hardWait(2000);
		//Verify Folder Name
		String actualFolderOnInviteeSide=folderActionPage.getFolderName(driverIncognito, folderName);
		softAssert.assertEquals(actualFolderOnInviteeSide, folderName,"Folder Name Is Not Same As Expected.");
		folderActionPage.openFolder(driverIncognito, folderName);
		commonPage.hardWait(2000);
		String actualFileName=fileActionsPage.getFileName(driverIncognito, gifFile);
		softAssert.assertTrue(actualFileName.contains(fileExactName),"File Name Is Not Same As Expected.");	
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driverIncognito, fileExactName,"Preview");
		commonPage.switchWindows(driverIncognito, 1);
		softAssert.assertTrue(previewPage.IsDownloadBtnDisplayed(driverIncognito),"Download Option is Not displayed");
		softAssert.assertFalse(previewPage.IsCommentIconDisplayed(driverIncognito), "comment icon is not Disabled");
		softAssert.assertFalse(previewPage.IsStickyNoteIconDisplayed(driverIncognito),"Sticky Note icon is not Disabled");
		commonPage.closeExtraTab(driverIncognito);
		commonPage.closeCurrentWindow(driverIncognito);

		//Change Folder Permission
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.rightClickOnParticularFolderAndSelectOption(driver, folderName, "Share");
		folderActionPage.changeSharePermission(driver, "Comment");
		folderActionPage.clickOnSaveChangesBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);

		//verify shared folder on invitee Account
		driverIncognito1=folderActionPage.openNewIncognitoTab();
		driverIncognito1.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driverIncognito1, inviteeEmail, testDataObj.getInviteePassword());
		commonPage.SelectSideBarMenu(driverIncognito1, "Shared With Me");
		folderActionPage.openFolder(driverIncognito1, folderName);
		commonPage.hardWait(2000);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driverIncognito1, fileExactName,"Preview");
		commonPage.switchWindows(driverIncognito1, 1);
		softAssert.assertTrue(previewPage.IsDownloadBtnDisplayed(driverIncognito1),"Download Option is Not displayed");
		softAssert.assertTrue(previewPage.IsCommentIconDisplayed(driverIncognito1), "comment icon is not Disabled");
		softAssert.assertTrue(previewPage.IsStickyNoteIconDisplayed(driverIncognito1),"Sticky Note icon is not Disabled");
		commonPage.closeExtraTab(driverIncognito1);
		commonPage.closeCurrentWindow(driverIncognito1);
		//Delete Folder
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.deleteUploadedFolder(driver,folderName, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		ReportListener.logToReport("Verified changeFolderSharePermission Tests");	
		log.info("changeFolderSharePermission() Test Completed");
	}

	@Test(description = "Copy Folder shareable link With Can View Permission", priority =9)
	public void CopyFolderShareableLinkWithCanViewPermission() throws Exception {
		log.info("CopyFolderShareableLinkWithCanViewPermission() Test Started");
		softAssert = new SoftAssert();

		folderActionPage.closeIncognitoWindow(driverIncognito1);
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Folder");
		commonPage.enterName(driver, folderName);
		folderActionPage.clickOnCreateBtn(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		String actualFolderName=folderActionPage.getFolderName(driver, folderName);
		softAssert.assertEquals(actualFolderName, folderName,"Folder Name Is Not Same As Expected.");
		folderActionPage.openFolder(driver, folderName);
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath, jpgFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver, fileAttachmentPath, jpgFile);
		String actualFileName=fileActionsPage.getFirstFileName(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.rightClickOnParticularFolderAndSelectOption(driver, folderName, "Share");
		fileActionsPage.SelectCopyLinkOption(driver,"View");
		String actualCopyLink=folderActionPage.getShareLinkText(driver);
		folderActionPage.clickOnDisableDownloadCheckBox(driver);
		folderActionPage.clickOnCancelBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);

		driverIncognito=folderActionPage.openNewIncognitoTab();
		driverIncognito.get(actualCopyLink);
		fileActionsPage.viewFile(driverIncognito,actualFileName);
		commonPage.switchWindows(driverIncognito, 1);
		softAssert.assertFalse(videoProofingPage.IsStartRevieweingBtnDisplayed(driverIncognito),"PopUp For Enter name is Displayed");
		softAssert.assertFalse(videoProofingPage.IsCommentIconDisplayed(driverIncognito), "comment icon is not displayed");
		softAssert.assertFalse(videoProofingPage.IsStickyNoteIconDisplayed(driverIncognito),"Sticky Note icon is not displayed");
		commonPage.closeExtraTab(driverIncognito);
		folderActionPage.closeCurrentWindow(driverIncognito);

		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.deleteUploadedFolder(driver,folderName, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		ReportListener.logToReport("Verified CopyFolderShareableLinkWithCanViewPermission Tests");	
		log.info("CopyFolderShareableLinkWithCanViewPermission() Test Completed");
	}

	@Test(description = "Copy Folder shareable link With Can Comment Permission", priority =10)
	public void CopyFolderShareableLinkWithCanCommentPermission() throws Exception {
		log.info("CopyFolderShareableLinkWithCanCommentPermission() Test Started");
		softAssert = new SoftAssert();
		folderActionPage.closeIncognitoWindow(driverIncognito);
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Folder");
		commonPage.enterName(driver, folderName);
		folderActionPage.clickOnCreateBtn(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		String actualFolderName=folderActionPage.getFolderName(driver, folderName);
		softAssert.assertEquals(actualFolderName, folderName,"Folder Name Is Not Same As Expected.");
		folderActionPage.openFolder(driver, folderName);
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath, jpgFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver, fileAttachmentPath, jpgFile);
		String actualFileName=fileActionsPage.getFirstFileName(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.rightClickOnParticularFolderAndSelectOption(driver, folderName, "Share");
		fileActionsPage.SelectCopyLinkOption(driver,"Comment");
		String actualCopyLink=folderActionPage.getShareLinkText(driver);
		folderActionPage.clickOnCancelBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
		driverIncognito=folderActionPage.openNewIncognitoTab();
		driverIncognito.get(actualCopyLink);
		fileActionsPage.viewFile(driverIncognito,actualFileName);
		commonPage.switchWindows(driverIncognito, 1);	
		videoProofingPage.enterAnonymousName(driverIncognito, testDataObj.getUserName());
		videoProofingPage.clickOnStartReviewingBtn(driverIncognito);
		softAssert.assertTrue(videoProofingPage.IsCommentIconDisplayed(driverIncognito), "comment icon is not displayed");
		softAssert.assertTrue(videoProofingPage.IsStickyNoteIconDisplayed(driverIncognito),"Sticky Note icon is not displayed");
		softAssert.assertTrue(videoProofingPage.IsDownloadBtnDisplayed(driverIncognito),"Download Option is Not displayed");
		commonPage.closeExtraTab(driverIncognito);
		folderActionPage.closeCurrentWindow(driverIncognito);

		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.deleteUploadedFolder(driver,folderName, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		ReportListener.logToReport("Verified CopyFolderShareableLinkWithCanCommentPermission Tests");	
		log.info("CopyFolderShareableLinkWithCanCommentPermission() Test Completed");
	}

	@Test(description = "Copy Folder shareable link With Disable Download Permission", priority =11)
	public void CopyFolderShareableLinkWithDisableDownloadPermission() throws Exception {
		log.info("CopyFolderShareableLinkWithDisableDownloadPermission() Test Started");
		softAssert = new SoftAssert();
		int randInt=commonPage.generateRandomNumber(2);

		folderActionPage.closeIncognitoWindow(driverIncognito);
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Folder");
		commonPage.enterName(driver, folderName+randInt);
		folderActionPage.clickOnCreateBtn(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		String actualFolderName=folderActionPage.getFolderName(driver, folderName+randInt);
		softAssert.assertEquals(actualFolderName, folderName+randInt,"Folder Name Is Not Same As Expected.");
		folderActionPage.openFolder(driver,folderName+randInt);
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath, jpgFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver, fileAttachmentPath, jpgFile);
		String actualFileName=fileActionsPage.getFirstFileName(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.rightClickOnParticularFolderAndSelectOption(driver, folderName+randInt, "Share");
		folderActionPage.clickOnDisableDownloadCheckBox(driver);
		String actualCopyLink=folderActionPage.getShareLinkText(driver);
		folderActionPage.clickOnCancelBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);

		driverIncognito=folderActionPage.openNewIncognitoTab();
		driverIncognito.get(actualCopyLink);
		fileActionsPage.viewFile(driverIncognito,actualFileName);
		commonPage.switchWindows(driverIncognito, 1);	
		videoProofingPage.enterAnonymousName(driverIncognito, testDataObj.getUserName());
		videoProofingPage.clickOnStartReviewingBtn(driverIncognito);
		softAssert.assertTrue(videoProofingPage.IsCommentIconDisplayed(driverIncognito), "comment icon is not displayed");
		softAssert.assertTrue(videoProofingPage.IsStickyNoteIconDisplayed(driverIncognito),"Sticky Note icon is not displayed");
		softAssert.assertFalse(videoProofingPage.IsDownloadBtnDisplayed(driverIncognito), "Download button is displayed");
		commonPage.closeExtraTab(driverIncognito);
		folderActionPage.closeCurrentWindow(driverIncognito);

		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.deleteUploadedFolder(driver,folderName+randInt, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		ReportListener.logToReport("Verified CopyFolderShareableLinkWithDisableDownloadPermission Tests");	
		log.info("CopyFolderShareableLinkWithDisableDownloadPermission() Test Completed");
	}

	@Test(description="Share Folder With Allow Comment Without Login Permission",priority=12)
	public void SharefolderWithAllowCommentWithoutLoginPermission() throws Exception {
		log.info("SharefolderWithAllowCommentWithoutLoginPermission() Test Started");
		softAssert = new SoftAssert();	
		String folderName="Test"+randInt;
		String pdfFile=testDataObj.getPdfFile();
		String sharedNoteMsg=testDataObj.getFolderSharedNoteMsg();
		String inviteeEmail=testDataObj.getInviteeEmail();
		String fileExactName=pdfFile.trim().split("\\.")[0];	

		//Create a new folder
		folderActionPage.closeIncognitoWindow(driverIncognito);
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Folder");
		commonPage.enterName(driver, folderName);
		folderActionPage.clickOnCreateBtn(driver);
		String actualName=folderActionPage.getFolderName(driver, folderName);
		softAssert.assertEquals(actualName, folderName,"Folder Is Not Created");
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.openFolder(driver, folderName);
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath, pdfFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver, fileAttachmentPath, pdfFile);
		String UploadedFileName=fileActionsPage.getFirstFileName(driver);
		String actualFilesName=fileActionsPage.getFileName(driver, pdfFile);
		softAssert.assertTrue(actualFilesName.contains(fileExactName),"File is not Uploaded");	
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.rightClickOnParticularFolderAndSelectOption(driver, folderName, "Share");
		folderActionPage.enterInviteeName(driver,inviteeEmail);
		folderActionPage.clickOninvitePeopleHeading(driver);
		folderActionPage.enterSharedNote(driver, sharedNoteMsg);
		folderActionPage.clickOnAllowCommentCheckBox(driver);
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);

		driverIncognito1=folderActionPage.openNewIncognitoTab();
		String link=readingEmails.getViewFolderLink(subject,folderName);
		driverIncognito1.get(link);
		fileActionsPage.viewFile(driverIncognito1,UploadedFileName);
		folderActionPage.switchWindows(driverIncognito1, 1);
		videoProofingPage.enterAnonymousName(driverIncognito1, testDataObj.getUserName());
		videoProofingPage.clickOnStartReviewingBtn(driverIncognito1);
		softAssert.assertTrue(videoProofingPage.IsCommentIconDisplayed(driverIncognito1), "comment icon is not displayed");
		softAssert.assertTrue(videoProofingPage.IsStickyNoteIconDisplayed(driverIncognito1),"Sticky Note icon is not displayed");
		softAssert.assertTrue(videoProofingPage.IsDownloadBtnDisplayed(driverIncognito1),"Download Option is Not Disabled");
		videoProofingPage.selectValueFromDownloadDropDown(driverIncognito1,"File" );
		videoProofingPage.clickOnApproveBtn(driverIncognito1);
		videoProofingPage.clickOnYesBtn(driverIncognito1);
		folderActionPage.closeExtraTab(driverIncognito1);
		folderActionPage.closeCurrentWindow(driverIncognito1);

		//Delete Share Folder
		//		driver.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		//		loginPage.loginIntoApp(driver, loginEmail,loginpassword);
		boolean isFileDownloaded=fileOperations.isFileExist(UploadedFileName, downloadDataPath);
		softAssert.assertTrue(isFileDownloaded, "Downloaded Files Does not Exist in Specified Path");
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.openFolder(driver, folderName);
		String actualUserName=previewPage.getApproveRejectList(driver);
		softAssert.assertTrue(actualUserName.contains(testDataObj.getUserName()),"Shared User Name is not Same As Expected");
		String actualStatus = fileActionsPage.checkStatusForFile(driver, fileExactName);
		softAssert.assertEquals(actualStatus,testDataObj.getApprovedStatusName(), "Status Doesn't Matched");	
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.deleteUploadedFolder(driver,folderName, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		ReportListener.logToReport("Verified SharefolderWithAllowCommentWithoutLoginPermission Tests");	
		log.info("SharefolderWithAllowCommentWithoutLoginPermission() Test Completed");
	}

	@Test(description="Share Folder With Allow Comment Without Login And Can View Permission",priority=13)
	public void SharefolderWithAllowCommentWithoutLoginAndCanViewPermission() throws Exception {
		log.info("SharefolderWithAllowCommentWithoutLoginAndCanViewPermission() Test Started");
		softAssert = new SoftAssert();	
		String folderName="Test"+randInt;
		String pdfFile=testDataObj.getPdfFile();
		String sharedNoteMsg=testDataObj.getFolderSharedNoteMsg();
		String inviteeEmail=testDataObj.getInviteeEmail();
		String fileExactName=pdfFile.trim().split("\\.")[0];	

		//Create a new folder
		folderActionPage.closeIncognitoWindow(driverIncognito1);
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Folder");
		commonPage.enterName(driver, folderName);
		folderActionPage.clickOnCreateBtn(driver);
		String actualName=folderActionPage.getFolderName(driver, folderName);
		softAssert.assertEquals(actualName, folderName,"Folder Is Not Created");
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.openFolder(driver, folderName);
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath, pdfFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver, fileAttachmentPath, pdfFile);
		String UploadedFileName=fileActionsPage.getFirstFileName(driver);
		String actualFilesName=fileActionsPage.getFileName(driver, pdfFile);
		softAssert.assertTrue(actualFilesName.contains(fileExactName),"File is not Uploaded");	
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.rightClickOnParticularFolderAndSelectOption(driver, folderName, "Share");
		folderActionPage.enterInviteeName(driver,inviteeEmail);
		folderActionPage.clickOninvitePeopleHeading(driver);
		folderActionPage.SelectShareAction(driver, "Viewer");
		folderActionPage.enterSharedNote(driver, sharedNoteMsg);
		folderActionPage.clickOnDisableDownloadCheckBox(driver);
		folderActionPage.clickOnAllowCommentCheckBox(driver);
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);

		driverIncognito1=folderActionPage.openNewIncognitoTab();
		String link=readingEmails.getViewFolderLink(subject,folderName);
		driverIncognito1.get(link);
		fileActionsPage.viewFile(driverIncognito1,UploadedFileName);
		folderActionPage.switchWindows(driverIncognito1, 1);
		videoProofingPage.enterAnonymousName(driverIncognito1, testDataObj.getUserName());
		videoProofingPage.clickOnStartReviewingBtn(driverIncognito1);
		softAssert.assertFalse(videoProofingPage.IsCommentIconDisplayed(driverIncognito1), "comment icon is not Disabled");
		softAssert.assertFalse(videoProofingPage.IsStickyNoteIconDisplayed(driverIncognito1),"Sticky Note icon is not Disabled");
		softAssert.assertTrue(videoProofingPage.IsDownloadBtnDisplayed(driverIncognito1),"Download Option is Not displayed");
		folderActionPage.closeExtraTab(driverIncognito1);
		folderActionPage.closeCurrentWindow(driverIncognito1);

		//Delete Share Folder	
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.deleteUploadedFolder(driver,folderName, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		ReportListener.logToReport("Verified SharefolderWithAllowCommentWithoutLoginAndCanViewPermission Tests");	
		log.info("SharefolderWithAllowCommentWithoutLoginAndCanViewPermission() Test Completed");
	}

	@Test(description="Share Folder With Allow Comment Without Login And Disable Download Permission",priority=14)
	public void SharefolderWithAllowCommentWithoutLoginAndDisableDownloadPermission() throws Exception {
		log.info("SharefolderWithAllowCommentWithoutLoginAndDisableDownloadPermission() Test Started");
		softAssert = new SoftAssert();	
		String folderName="Test"+randInt;
		String pdfFile=testDataObj.getPdfFile();
		String sharedNoteMsg=testDataObj.getFolderSharedNoteMsg();
		String inviteeEmail=testDataObj.getInviteeEmail();
		String fileExactName=pdfFile.trim().split("\\.")[0];	

		//Create a new folder
		folderActionPage.closeIncognitoWindow(driverIncognito1);
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Folder");
		commonPage.enterName(driver, folderName);
		folderActionPage.clickOnCreateBtn(driver);
		String actualName=folderActionPage.getFolderName(driver, folderName);
		softAssert.assertEquals(actualName, folderName,"Folder Is Not Created");
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.openFolder(driver, folderName);
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath, pdfFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver, fileAttachmentPath, pdfFile);
		String UploadedFileName=fileActionsPage.getFirstFileName(driver);
		String actualFilesName=fileActionsPage.getFileName(driver, pdfFile);
		softAssert.assertTrue(actualFilesName.contains(fileExactName),"File is not Uploaded");	
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.rightClickOnParticularFolderAndSelectOption(driver, folderName, "Share");
		folderActionPage.enterInviteeName(driver,inviteeEmail);
		folderActionPage.clickOninvitePeopleHeading(driver);
		folderActionPage.enterSharedNote(driver, sharedNoteMsg);
		folderActionPage.clickOnDisableDownloadCheckBox(driver);
		folderActionPage.clickOnAllowCommentCheckBox(driver);
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);

		driverIncognito1=folderActionPage.openNewIncognitoTab();
		String link=readingEmails.getViewFolderLink(subject,folderName);
		driverIncognito1.get(link);
		fileActionsPage.viewFile(driverIncognito1,UploadedFileName);
		folderActionPage.switchWindows(driverIncognito1, 1);
		videoProofingPage.enterAnonymousName(driverIncognito1, testDataObj.getUserName());
		videoProofingPage.clickOnStartReviewingBtn(driverIncognito1);
		softAssert.assertFalse(videoProofingPage.IsDownloadBtnDisplayed(driverIncognito1),"Download Option is Not Disabled");
		folderActionPage.closeExtraTab(driverIncognito1);
		folderActionPage.closeCurrentWindow(driverIncognito1);

		//Delete Share Folder	
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.deleteUploadedFolder(driver,folderName, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		ReportListener.logToReport("Verified SharefolderWithAllowCommentWithoutLoginAndDisableDownloadPermission Tests");	
		log.info("SharefolderWithAllowCommentWithoutLoginAndDisableDownloadPermission() Test Completed");
	}


	@AfterClass (alwaysRun = true)
	public void tearDown() 
	{
		this.driver.quit();
		this.driver = null;
	}
}
