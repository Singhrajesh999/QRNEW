  package tests.regression;

import java.io.File;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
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
import pages.EmailSettingsPage;
import pages.FolderActionPage;
import pages.FileActionsPage;
import pages.LoginPage;
import pages.MyProfilePage;
import pages.TeamPage;
import pages.TemplatePage;
import pages.TrashSectionPage;
import pages.WorkSpacePage;
import testData.TestData;
import utils.FileOperations;
import utils.GenericMethods;
import utils.ReadingEmails;

public class WorkSpaceTests {
	SoftAssert softAssert;
	Logger log=null;
	public RemoteWebDriver driver;
	public DriverFactory driverFactory;


	//Bulk data file Path
	String fileAttachmentPath=System.getProperty("user.dir")+File.separator +"bulkData"+File.separator;

	Constants constants = new Constants();
	FileOperations fileOperations = new FileOperations();
	FolderActionPage folderActionPage= new FolderActionPage();
	FileActionsPage fileActionsPage= new FileActionsPage();
	GenericMethods genericMethods= new GenericMethods();
	FileActionsPage fileUploadPage= new FileActionsPage();
	ReadingEmails readingEmails=new ReadingEmails();
	TestData testDataObj= new TestData();
	CommonPage commonPage= new CommonPage();
	LoginPage loginPage=new LoginPage();
	TrashSectionPage trashSectionPage=new TrashSectionPage();
	WorkSpacePage workspacePage= new WorkSpacePage();
	MyProfilePage myProfilePage=new MyProfilePage();
	TeamPage teamPage=new TeamPage();
	EmailSettingsPage emailSettingsPage=new EmailSettingsPage();
	TemplatePage templatePage=new TemplatePage();

	int randInt=commonPage.generateRndmInt(driver);
	String loginEmail=testDataObj.getUserLoginEmail();
	String loginpassword=testDataObj.getLoginPassword();
	String workSpaceName="TestWorkSpace";
	String newWorkSpaceName="TestWorkSpace"+randInt;
	String folderName="TestFolder"+randInt;
	String groupName=testDataObj.getGroupName();
	String groupDescription=testDataObj.getGroupDescription();
	String user1=testDataObj.getInviteeEmail();
	String user2=testDataObj.getUser2Email();
	String smtpHost=testDataObj.getSmtpHostName();
	String smtpUser=testDataObj.getSmtpUserName();
	String smtpPwd=testDataObj.getSmtpPwd();
	String smtpPortNo=testDataObj.getSmtpPortNo();
	String smtpSSlProrocol=testDataObj.getSmtpSSlProtocol();
	String expectedAlertMsg=testDataObj.getExpecetdServerReadyMsg();
	String mailBodyAppUrl=testDataObj.getTempBodyAppUrlText();
	String mailBodyLogo=testDataObj.getTempBodyLogoText();
	String mailBodyNote=testDataObj.getTempBodyNoteText();
	String mailBodyShareBy=testDataObj.getTempBodyShareByText();
	String mailBodySiteName=testDataObj.getTempBodySiteNameText();
	String mailBodyUserName=testDataObj.getTempBodyUserNameText();

	String pdfFile=testDataObj.getPdfFile();
	String pngFile=testDataObj.getPngFile();
	String jpgFile=testDataObj.getJpgFile();
	String zipFile=testDataObj.getZipFile();

	String gmailLogin=testDataObj.getGmailId();
	String gmailPassword=testDataObj.getGmailPwd();
	String subject=testDataObj.getWorkSpaceSharedDefaultMailSubject();
	String fileExactName;

	@BeforeClass(alwaysRun = true)
	public void loginIntoApp() throws Exception 
	{
		log = Logger.getLogger(WorkSpaceTests.class);
		PropertyConfigurator.configure(constants.CONFIG_LOG4J_FILE_PATH);
		this.driverFactory = new DriverFactory();
		this.driver = DriverFactory.getDriver();
		DriverFactory.setDriverFactory(this.driverFactory);
		this.driver.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		log.info("URL is entered in browser");
		loginPage.loginIntoApp(driver, loginEmail, loginpassword);
	}

	@Test(description="Verify that User is able to Create,Rename,Delete WorkSpace or not",priority=1)
	public void CreateRenameDeleteWorkSpace() throws ParseException {
		log.info("CreateRenameDeleteWorkSpace() Test Started");
		softAssert = new SoftAssert();
		String expectedMsg=testDataObj.getExpectedCreateWorkSpaceMsg();
		commonPage.WaitForLogo(driver);
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Workspace");
		commonPage.enterName(driver, workSpaceName);
		folderActionPage.clickOnCreateBtn(driver);

		//Verify Successfull Msg
		String actualSuccessfullMsg=commonPage.getFlashMsg(driver);
		softAssert.assertEquals(actualSuccessfullMsg, expectedMsg, "WorkSpace created Succesfully Msg is not As Expected");

		commonPage.SelectSideBarMenu(driver, "My Documents");

		//Verify WorkSpace Data
		ArrayList<String> headerValues = new ArrayList<String>(Arrays.asList("Name","Last modified"));	
		List<String> actualValue=commonPage.getAllDocumentData(driver,headerValues);
		String createdDate=genericMethods.getCurrentDateWithDiffFormat(driver);
		ArrayList<String> expectedValues = new ArrayList<String>(Arrays.asList(workSpaceName,createdDate));	
		for(int i=0;i<actualValue.size();i++) {
			boolean status = genericMethods.getDateMatcher(actualValue.get(i));
			if(status == true) {
				softAssert.assertTrue(actualValue.get(i).contains(expectedValues.get(i)),headerValues.get(i)+" Date is Not Same As Expected");
			}
			else
			{
				softAssert.assertEquals(actualValue.get(i),expectedValues.get(i),headerValues.get(i)+" is Not Same As Expected");
			}
		}

		//Rename WorkSpace	
		commonPage.SelectSideBarMenu(driver, "My Documents");
		workspacePage.rightClickOnParticularWorkSpaceAndSelectOption(driver, workSpaceName, "Rename");
		softAssert.assertEquals(commonPage.getDialogueContainerHeading(driver),"Rename","Dialouge Container Heading is not Same As Expected");
		commonPage.enterName(driver,newWorkSpaceName);
		folderActionPage.clickOnOKBtn(driver);
		String actualMsg=commonPage.getFlashMsg(driver);
		String expectedSuccesfullMsg=testDataObj.getExpectedWorkSpaceRenameMsg();
		softAssert.assertEquals(actualMsg, expectedSuccesfullMsg, "WorkSpace Renamed Succesfully Msg is not As Expected");

		//Verify Renamed Workspace Name
		String actualWorkSpaceName=workspacePage.getWorkSpaceName(driver, newWorkSpaceName);
		softAssert.assertEquals(actualWorkSpaceName, newWorkSpaceName,"WorkSpace Name Is Not As Expected");

		// Remove WorkSpaceName
		commonPage.SelectSideBarMenu(driver, "My Documents");
		workspacePage.rightClickOnParticularWorkSpaceAndSelectOption(driver, newWorkSpaceName, "Remove");
		softAssert.assertEquals(commonPage.getDialogueContainerHeading(driver),"Delete Workspace","Dialouge Container Heading is not Same As Expected");
		folderActionPage.clickOnOKBtn(driver);
		String actualMsgs=commonPage.getFlashMsg(driver);
		softAssert.assertEquals(actualMsgs, testDataObj.getExpectedWorkSpaceDeleteMsg(), "WorkSpace Delete Succesfully Msg is not As Expected");

		List<String> allWorkSpaceNames = workspacePage.getAllWorkSpaceName(driver);
		softAssert.assertFalse(allWorkSpaceNames.contains(newWorkSpaceName),"WorkSpace is not Removed");
		softAssert.assertAll();
		ReportListener.logToReport("Verified CreateRenameDeleteWorkSpace Tests");	
		log.info("CreateRenameDeleteWorkSpace() Test Completed");
	}

	@Test(description="Verify that User is able to Create Folder In WorkSpace or not",priority=2)
	public void CreateFolderAndFilesInWorkSpace() {
		log.info("CreateFolderAndFilesInWorkSpace() Test Started");
		softAssert = new SoftAssert();
		String createdWorkSpaceName="WorkSpace"+randInt;
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Workspace");
		commonPage.enterName(driver, createdWorkSpaceName);
		folderActionPage.clickOnCreateBtn(driver);
		commonPage.hardWait(2000);
		workspacePage.openWorkSpace(driver, createdWorkSpaceName);
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Folder");
		commonPage.enterName(driver, folderName);
		folderActionPage.clickOnCreateBtn(driver);
		String actualFolderName=folderActionPage.getFolderName(driver, folderName);
		softAssert.assertEquals(actualFolderName, folderName,"Folder Name Is Not Same As Expected.");
		commonPage.hardWait(2000);
		commonPage.clickOnNewButton(driver);
		int totalfilesInDir=fileOperations.getFileCountOnDir(fileAttachmentPath);
		int actualfileInFolder=fileUploadPage.getCountOFFilesInFolder(driver);
		fileUploadPage.uploadMultipleFileAttachments(driver,fileAttachmentPath,pngFile, fileAttachmentPath,jpgFile, fileAttachmentPath,zipFile, fileAttachmentPath,pdfFile);
		fileUploadPage.closeMultipleFileUploadContainerCloseBtn(driver);
		int totalFilesInFolderAfterUploading=totalfilesInDir+actualfileInFolder;
		int expectedUploadedFileCount=totalFilesInFolderAfterUploading-actualfileInFolder;

		//Assertion for checking files count after uploading files in folder
		softAssert.assertEquals(totalfilesInDir, expectedUploadedFileCount,"Uploaded Files Count are not Same as Expected");
		//Delete WorkSpace
		commonPage.SelectSideBarMenu(driver, "My Documents");
		workspacePage.deleteUploadedWorkSpace(driver,createdWorkSpaceName,"Remove");
		commonPage.clickOnRefreshIcon(driver);
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		ReportListener.logToReport("Verified CreateFolderAndFilesInWorkSpace Tests");	
		log.info("CreateFolderAndFilesInWorkSpace() Test Completed");
	}

	@Test(description="Verify that User is able to Share WorkSpace With Mail Group or not",priority=3)
	public void ShareWorkSpaceWithMultipleUsers() throws Exception {
		log.info("ShareWorkSpaceWithMultipleUsers() Test Started");
		softAssert = new SoftAssert();
		fileExactName=zipFile.replace(".", ",").split(",")[0];
		String expectedMsg=testDataObj.getExpectedCreateWorkSpaceMsg();
		int randInt=commonPage.generateRndmInt(driver);
		//Create MailGroup
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.hardWait(2000);
		commonPage.SelectSideBarMenu(driver, "Mail Settings");
//		emailSettingsPage.clickOnHeaderTab(driver, "Mail Group");
//		teamPage.clickOnNewGroupBtn(driver);
//		teamPage.enterGroupName(driver, groupName+randInt);
		teamPage.enterGroupDescription(driver, groupDescription);
		teamPage.enterUsersEmail(driver, user1, user2);
		teamPage.clickOnSaveBtn(driver);
		commonPage.hardWait(2000);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Workspace");
		commonPage.enterName(driver, workSpaceName+randInt);
		folderActionPage.clickOnCreateBtn(driver);	
		String actualSuccessfullMsg=commonPage.getFlashMsg(driver);
		softAssert.assertEquals(actualSuccessfullMsg, expectedMsg, "WorkSpace created Succesfully Msg is not As Expected");
		commonPage.SelectSideBarMenu(driver, "My Documents");
		workspacePage.openWorkSpace(driver, workSpaceName+randInt);
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Folder");
		commonPage.enterName(driver, folderName);
		folderActionPage.clickOnCreateBtn(driver);
		String actualMsg=commonPage.getFlashMsg(driver);
		String expectedSuccesfullMsg=testDataObj.getExpectedFolderCreatedMsg();
		softAssert.assertEquals(actualMsg, expectedSuccesfullMsg, "Folder created Succesfully Msg is not As Expected");
		folderActionPage.openFolder(driver,folderName);
		commonPage.clickOnNewButton(driver);
		fileUploadPage.uploadFileAttachments(driver, fileAttachmentPath,zipFile);
		fileUploadPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,zipFile);
		String actualFileName=fileUploadPage.getFileName(driver, zipFile);
		softAssert.assertTrue(actualFileName.contains(fileExactName),"File Name Is Not Same As Expected.");	

		//Share WorkSpace with Mail Group
		commonPage.SelectSideBarMenu(driver, "My Documents");
		workspacePage.rightClickOnParticularWorkSpaceAndSelectOption(driver, workSpaceName+randInt, "Share");
		folderActionPage.enterInviteeName(driver, user1);
		folderActionPage.clickOninvitePeopleHeading(driver);
		folderActionPage.enterSharedNote(driver, "Test WorkSpace Shared");
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
		myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");

		//login with User 1 and verify WorkSpace is displayed or not.
		loginPage.loginIntoApp(driver, user1, testDataObj.getInviteePassword());
		commonPage.SelectSideBarMenu(driver, "My Documents");
		String actualWorkSpaceName=workspacePage.getWorkSpaceName(driver, workSpaceName+randInt);
		softAssert.assertEquals(actualWorkSpaceName, workSpaceName+randInt,"WorkSpace Name Is Not As Expected");
		myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");

		//	login with User 2 and verify WorkSpace is displayed or not.
		loginPage.loginIntoApp(driver, user2, testDataObj.getUser2Pwd());
		commonPage.SelectSideBarMenu(driver, "My Documents");
		myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");
		softAssert.assertEquals(actualWorkSpaceName, workSpaceName+randInt,"WorkSpace Name Is Not As Expected");	
		boolean status=readingEmails.isMailBodyContentDisplayed(gmailLogin, gmailPassword, subject,workSpaceName+randInt);
		softAssert.assertTrue(status,"Default WorkSpace Share Mail is not coming.");

		//Delete WorkSpace
		loginPage.loginIntoApp(driver, loginEmail, loginpassword);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		workspacePage.deleteUploadedWorkSpace(driver,workSpaceName+randInt,"Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		ReportListener.logToReport("Verified ShareWorkSpaceWithMultipleUsers Tests");	
		log.info("ShareWorkSpaceWithMultipleUsers() Test Completed");
	}

	@Test(description="Verify that User is able to Upload Files and Folder on Shared WorkSpace or not",priority=4)
	public void UploadFileAndFolderInSharedWorkSpace() {
		log.info("UploadFileAndFolderInSharedWorkSpace() Test Started");
		softAssert = new SoftAssert();
		String randString=commonPage.generateRndmString(driver);

		//Create WorkSpace
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		Double actualStorageData=commonPage.getStorageData(driver);
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Workspace");
		commonPage.enterName(driver, workSpaceName);
		folderActionPage.clickOnCreateBtn(driver);	
		commonPage.SelectSideBarMenu(driver, "My Documents");
		workspacePage.openWorkSpace(driver, workSpaceName+randString);
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Folder");
		commonPage.enterName(driver, folderName);
		folderActionPage.clickOnCreateBtn(driver);
		commonPage.hardWait(2000);
		folderActionPage.openFolder(driver,folderName);
		commonPage.clickOnNewButton(driver);
		fileUploadPage.uploadFileAttachments(driver, fileAttachmentPath,zipFile);
		fileUploadPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,zipFile);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.hardWait(2000);
		workspacePage.rightClickOnParticularWorkSpaceAndSelectOption(driver, workSpaceName, "Share");
		folderActionPage.enterInviteeName(driver, user1);
		folderActionPage.clickOninvitePeopleHeading(driver);
		folderActionPage.enterSharedNote(driver, "Test WorkSpace Shared");
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);		
		myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");

		//login with User1
		loginPage.loginIntoApp(driver, user1, testDataObj.getInviteePassword());
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.hardWait(2000);
		workspacePage.openWorkSpace(driver, workSpaceName);
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Folder");
		commonPage.enterName(driver,"Auto"+" "+folderName);
		folderActionPage.clickOnCreateBtn(driver);

		//Upload File in Folder in Shared WorkSpace.
		commonPage.SelectSideBarMenu(driver, "My Documents");
		workspacePage.openWorkSpace(driver, workSpaceName);
		folderActionPage.openFolder(driver,"Auto"+" "+folderName);
		commonPage.clickOnNewButton(driver);
		fileUploadPage.uploadMultipleFileAttachments(driver,fileAttachmentPath,pngFile, fileAttachmentPath,jpgFile, fileAttachmentPath,zipFile, fileAttachmentPath,pdfFile);
		fileUploadPage.closeMultipleFileUploadContainerCloseBtn(driver);
		int actualfileInFolder=fileActionsPage.getCountOFFilesInFolder(driver);
		softAssert.assertEquals(actualfileInFolder,4,"File Count In Folder is not Same as Expected");
		myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");

		//Delete WorkSpace
		loginPage.loginIntoApp(driver, loginEmail, loginpassword);
		Double expectedStorageData=commonPage.getStorageData(driver);
		softAssert.assertTrue(actualStorageData<expectedStorageData, "Inviter storage Data is not incresed");
		commonPage.SelectSideBarMenu(driver, "My Documents");
		workspacePage.deleteUploadedWorkSpace(driver,workSpaceName,"Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		ReportListener.logToReport("Verified UploadFileAndFolderInSharedWorkSpace Tests");	
		log.info("UploadFileAndFolderInSharedWorkSpace() Test Completed");
	}


	@Test(description="Verify that User is able to UnShare WorkSpac",priority=4)
	public void UnShareWorkSpace() throws Exception {
		log.info("UnShareWorkSpace() Test Started");
		softAssert = new SoftAssert();
		String expectedMsg=testDataObj.getExpectedCreateWorkSpaceMsg();
		String randString=commonPage.generateRndmString(driver);

		//Create WorkSpace
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Workspace");
		commonPage.enterName(driver, workSpaceName+randString);
		folderActionPage.clickOnCreateBtn(driver);	

		//Share WorkSpace
		commonPage.SelectSideBarMenu(driver, "My Documents");
		workspacePage.rightClickOnParticularWorkSpaceAndSelectOption(driver,  workSpaceName+randString, "Share");
		folderActionPage.enterInviteeName(driver, user1);
		folderActionPage.clickOninvitePeopleHeading(driver);
		folderActionPage.enterSharedNote(driver, "Test WorkSpace Shared");
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
		myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");
		driver.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driver, user1, testDataObj.getInviteePassword());
		commonPage.SelectSideBarMenu(driver, "My Documents");
		String actualWorkSpaceName=workspacePage.getWorkSpaceName(driver,  workSpaceName+randString);
		softAssert.assertEquals(actualWorkSpaceName,  workSpaceName+randString,"WorkSpace Name Is Not As Expected");
		myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");

		//UnShare WorkSpace
		loginPage.loginIntoApp(driver, loginEmail,loginpassword);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		workspacePage.rightClickOnParticularWorkSpaceAndSelectOption(driver,  workSpaceName+randString, "Share");
		folderActionPage.removeInviteeNameFromWorkSpaceSharePopup(driver, user1);
		folderActionPage.clickOnSaveChangesBtn(driver);
		String actualMsg=commonPage.getFlashMsg(driver);
		folderActionPage.clickOnCancelBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
		softAssert.assertEquals(actualMsg, "Folder unshared.", "WorkSpace UnShared Succesfully Msg is not As Expected");
		myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");

		//login with User 1 and verify WorkSpace is not Displayed
		loginPage.loginIntoApp(driver, user1, testDataObj.getInviteePassword());
		commonPage.SelectSideBarMenu(driver, "My Documents");
		List<String> actualName=workspacePage.getAllWorkSpaceName(driver);
		softAssert.assertFalse(actualName.contains( workSpaceName+randString),"Specified WorkSpace is not UnShared");
		myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");
		loginPage.loginIntoApp(driver,loginEmail,loginpassword);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		workspacePage.deleteUploadedWorkSpace(driver, workSpaceName+randString,"Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		ReportListener.logToReport("Verified UnShareWorkSpace Tests");	
		log.info("UnShareWorkSpace() Test Completed");
	}

	@Test(description="Verify that Owner's SMTP and Mail Template is Used if Shared USer Shared a Folder From Shared Workspace.",priority=5)
	public void VerifyOwnerSmtpAndMailTemplateIfFolderIsSharedWithinWorkSpace() throws Exception {
		log.info("VerifyOwnerSmtpAndMailTemplateIfFolderIsSharedWithinWorkSpace() Test Started");
		softAssert = new SoftAssert();
		String randString=commonPage.generateRndmString(driver);
		String folderTemplate=testDataObj.getFolderTemplate();
		String templateName=testDataObj.getFolderTemplateName();
		String templateSubject=testDataObj.getFolderTemplateSubject();
		String mailBodyFolderName=testDataObj.getTempBodyFolderNameText();
		String mailBodyFolderBtn=testDataObj.getTempBodyFolderOpnBtnText();
		String User3Email="automationproject26@gmail.com";
		String User3GmailPwd="nkisjptxxxjgtjjv";

		//Add Owner's SMTP
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "Whitelabel");
		commonPage.hardWait(1500);
		emailSettingsPage.enterSenderEmail(driver, smtpUser);	
		emailSettingsPage.clickOnCustomSMTPCheckBox(driver);
		emailSettingsPage.enterSmtpHost(driver, smtpHost);
		emailSettingsPage.enterSmtpUser(driver, smtpUser);
		emailSettingsPage.enterSmtpPwd(driver, smtpPwd);
		emailSettingsPage.enterSmtpPort(driver, smtpPortNo);
		emailSettingsPage.selectSmtpProtocolType(driver,smtpSSlProrocol);
		emailSettingsPage.clickOnSaveBtn(driver);
		commonPage.hardWait(3000);
		emailSettingsPage.clickOnTestConnectionBtn(driver);
		String actualAlertMsg=loginPage.getAlertErrorMsg(driver);
		softAssert.assertEquals(actualAlertMsg, expectedAlertMsg,"Alert Msg is Not As Expected.");	

		//Create Folder Share Template
		commonPage.SelectSideBarMenu(driver, "Mail Templates");
		templatePage.clickNewTemplateBtn(driver);
		templatePage.SelectTemplateType(driver,folderTemplate);
		templatePage.enterTemplateName(driver, templateName);
		templatePage.enterTemplateSubject(driver, templateSubject);
		ArrayList<String> expectedValues = new ArrayList<String>(Arrays.asList(mailBodyFolderName,mailBodyFolderBtn,mailBodyLogo,mailBodyShareBy,mailBodySiteName,mailBodyUserName));	
		templatePage.clickOnTemplateBodyOptionList(driver, expectedValues);
		templatePage.clickOnSaveBtn(driver);

		//Create WorkSpace
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Workspace");
		commonPage.enterName(driver, workSpaceName+randString);
		folderActionPage.clickOnCreateBtn(driver);	
		commonPage.SelectSideBarMenu(driver, "My Documents");
		workspacePage.openWorkSpace(driver, workSpaceName+randString);
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Folder");
		commonPage.enterName(driver, folderName);
		folderActionPage.clickOnCreateBtn(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		workspacePage.rightClickOnParticularWorkSpaceAndSelectOption(driver,  workSpaceName+randString, "Share");
		folderActionPage.enterInviteeName(driver, user1);
		folderActionPage.clickOninvitePeopleHeading(driver);
		folderActionPage.enterSharedNote(driver, "Test WorkSpace Shared");
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);		
		myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");

		//login with User1
		loginPage.loginIntoApp(driver, user1, testDataObj.getInviteePassword());
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.hardWait(2000);
		workspacePage.openWorkSpace(driver, workSpaceName+randString);
		folderActionPage.rightClickOnParticularFolderAndSelectOption(driver, folderName, "Share");
		folderActionPage.enterInviteeName(driver, User3Email);
		folderActionPage.clickOninvitePeopleHeading(driver);
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
		myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");

		//Verify Mail Received By User		
		String actualMailId=readingEmails.getSenderMailID(User3Email, User3GmailPwd,templateSubject,folderName);
		softAssert.assertTrue(actualMailId.contains(smtpUser),"On Folder Share Mail,Sender Email Id is not Same as Expected");

		//Delete WorkSpace		
		loginPage.loginIntoApp(driver, loginEmail, loginpassword);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "Whitelabel");
		emailSettingsPage.clickOnCustomSMTPCheckBox(driver);
		emailSettingsPage.clickOnResetBtn(driver);
		emailSettingsPage.clickOnSaveBtn(driver);
		commonPage.pageRefresh(driver);
		commonPage.SelectSideBarMenu(driver, "Whitelabel");
		emailSettingsPage.VerifyIsEmailSettingsFormReset(driver, softAssert, smtpHost, smtpUser, smtpPwd, smtpPortNo);

		commonPage.SelectSideBarMenu(driver, "My Documents");
		workspacePage.deleteUploadedWorkSpace(driver,workSpaceName+randString,"Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		ReportListener.logToReport("Verified VerifyOwnerSmtpAndMailTemplateIfFolderIsSharedWithinWorkSpace Tests");	
		log.info("VerifyOwnerSmtpAndMailTemplateIfFolderIsSharedWithinWorkSpace() Test Completed");
	}

	@Test(description="Verify that Owner's SMTP and Mail Template is Used if Shared USer Shared a File From Shared Workspace.",priority=6)
	public void VerifyOwnerSmtpAndMailTemplateIfFileIsSharedWithinWorkSpace() throws Exception {
		log.info("VerifyOwnerSmtpAndMailTemplateIfFolderIsSharedWithinWorkSpace() Test Started");
		softAssert = new SoftAssert();
		String randString=commonPage.generateRndmString(driver);
		fileExactName=jpgFile.trim().split("\\.")[0];	
		String fileTemplate=testDataObj.getFileTemplate();
		String fileTemplateName=testDataObj.getFileTemplateName();
		String fileTemplateSubject=testDataObj.getFileTemplateSubject();
		String mailBodyFileBtn=testDataObj.getTempBodyDocOpenBtnText();	
		String mailBodyFileName=testDataObj.getTempBodyDocTitleText();
		String User3Email=fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "User3Email");
		String User3GmailPwd=fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "user3gmailpassword");


		//Add Owner's SMTP
		commonPage.pageRefresh(driver);
		commonPage.pageRefresh(driver);
		commonPage.SelectSideBarMenu(driver, "Whitelabel");
		commonPage.hardWait(1500);
		emailSettingsPage.enterSenderEmail(driver, smtpUser);	
		emailSettingsPage.clickOnCustomSMTPCheckBox(driver);
		emailSettingsPage.enterSmtpHost(driver, smtpHost);
		emailSettingsPage.enterSmtpUser(driver, smtpUser);
		emailSettingsPage.enterSmtpPwd(driver, smtpPwd);
		emailSettingsPage.enterSmtpPort(driver, smtpPortNo);
		emailSettingsPage.selectSmtpProtocolType(driver,smtpSSlProrocol);
		emailSettingsPage.clickOnSaveBtn(driver);
		commonPage.hardWait(3000);
		emailSettingsPage.clickOnTestConnectionBtn(driver);
		String actualAlertMsg=loginPage.getAlertErrorMsg(driver);
		softAssert.assertEquals(actualAlertMsg, expectedAlertMsg,"Alert Msg is Not As Expected.");	

		//Create Folder Share Template
		commonPage.SelectSideBarMenu(driver, "Mail Templates");
		templatePage.clickNewTemplateBtn(driver);
		templatePage.SelectTemplateType(driver,fileTemplate);
		templatePage.enterTemplateName(driver, fileTemplateName);
		templatePage.enterTemplateSubject(driver, fileTemplateSubject);
		ArrayList<String> expectedValues = new ArrayList<String>(Arrays.asList(mailBodyFileName,mailBodyFileBtn,mailBodyLogo,mailBodyShareBy,mailBodySiteName,mailBodyUserName));	
		templatePage.clickOnTemplateBodyOptionList(driver, expectedValues);
		templatePage.clickOnSaveBtn(driver);

		//Create WorkSpace
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Workspace");
		commonPage.enterName(driver, workSpaceName+randString);
		folderActionPage.clickOnCreateBtn(driver);	
		commonPage.SelectSideBarMenu(driver, "My Documents");
		workspacePage.openWorkSpace(driver, workSpaceName+randString);
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath, jpgFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,jpgFile);
		String actualFileName=fileActionsPage.getFirstFileName(driver);
		String actualFilesName=fileActionsPage.getFileName(driver, jpgFile);
		softAssert.assertTrue(actualFilesName.contains(fileExactName),"File is not Uploaded");	
		commonPage.SelectSideBarMenu(driver, "My Documents");
		workspacePage.rightClickOnParticularWorkSpaceAndSelectOption(driver,  workSpaceName+randString, "Share");
		folderActionPage.enterInviteeName(driver, user1);
		folderActionPage.clickOninvitePeopleHeading(driver);
		folderActionPage.enterSharedNote(driver, "Test WorkSpace Shared");
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);		
		myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");

		//login with User1
		loginPage.loginIntoApp(driver, user1, testDataObj.getInviteePassword());
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.hardWait(2000);
		workspacePage.openWorkSpace(driver, workSpaceName+randString);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, fileExactName, "Share");
		folderActionPage.enterInviteeName(driver, User3Email);
		folderActionPage.clickOninvitePeopleHeading(driver);
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
		myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");

		//Verify Mail Received By User		
		String actualMailId=readingEmails.getSenderMailID(User3Email, User3GmailPwd,fileTemplateSubject,actualFileName);
		softAssert.assertTrue(actualMailId.contains(smtpUser),"On file Share Mail,Sender Email Id is not Same as Expected");

		//Delete WorkSpace		
		loginPage.loginIntoApp(driver, loginEmail, loginpassword);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "Whitelabel");
		emailSettingsPage.clickOnCustomSMTPCheckBox(driver);
		emailSettingsPage.clickOnResetBtn(driver);
		emailSettingsPage.clickOnSaveBtn(driver);
		commonPage.pageRefresh(driver);
		commonPage.SelectSideBarMenu(driver, "Whitelabel");
		emailSettingsPage.VerifyIsEmailSettingsFormReset(driver, softAssert, smtpHost, smtpUser, smtpPwd, smtpPortNo);

		commonPage.SelectSideBarMenu(driver, "My Documents");
		workspacePage.deleteUploadedWorkSpace(driver,workSpaceName+randString,"Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		ReportListener.logToReport("Verified VerifyOwnerSmtpAndMailTemplateIfFolderIsSharedWithinWorkSpace Tests");	
		log.info("VerifyOwnerSmtpAndMailTemplateIfFolderIsSharedWithinWorkSpace() Test Completed");
	}

	@Test(description="Verify that Owner's Mail Group and Team is displaying On Share Popup if Shared User is a Team Member",priority=7)
	public void VerifyOwnerMailGroupAndTeamOnSharedWorkSpaceIfUserIsTeamMember() throws Exception {
		log.info("VerifyOwnerMailGroupAndTeamOnSharedWorkSpaceIfUserIsTeamMember() Test Started");
		softAssert = new SoftAssert();
		String randString=commonPage.generateRndmString(driver);
		int randomInt=commonPage.generateRandomNumber(2);
		fileExactName=jpgFile.trim().split("\\.")[0];	
		String ownerTeamMember="automationOwner"+randString+"@gmail.com";
		String sharedUserTeamMember="automationUser"+randString+"@gmail.com";
		String sharedUserGroupName="Share User Group";


		//Add Team And Mail Group Of Owner
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "Team");
		teamPage.clickOnHeaderTab(driver, "Team");
		teamPage.clickDeleteAllExistingTeam(driver);
		teamPage.clickDeleteAllExistingTeam(driver);
		teamPage.clickOnInviteBtn(driver);
		teamPage.enterTeamEmailId(driver,ownerTeamMember);
		teamPage.clickOnHeading(driver);
		teamPage.enterTeamName(driver, testDataObj.getUserName());
		teamPage.selectRole(driver,testDataObj.getTeamRole2());
		teamPage.enterTeamPassword(driver, loginpassword);
		teamPage.enterTeamConfirmPwd(driver, loginpassword);
		teamPage.clickOnDontSendEmailCheckbox(driver);
		teamPage.clickOnSaveBtn(driver);
		String actualSuccessullMsg=commonPage.getFlashMsg(driver);
		softAssert.assertEquals(actualSuccessullMsg, testDataObj.getExpectedTeamAddedMsg(),"Team Added Msg is not same as Expected");

		//Add Shared User As Team Member
		commonPage.SelectSideBarMenu(driver, "Team");
		teamPage.clickOnHeaderTab(driver, "Team");
		teamPage.clickOnInviteBtn(driver);
		teamPage.enterTeamEmailId(driver,user1);
		teamPage.clickOnHeading(driver);
		teamPage.selectRole(driver,testDataObj.getTeamRole2());
		teamPage.clickOnSaveBtn(driver);

		commonPage.SelectSideBarMenu(driver, "Team");
		teamPage.clickOnHeaderTab(driver, "Mail Group");
//		teamPage.clickOnNewGroupBtn(driver);
//		teamPage.enterGroupName(driver, groupName+randomInt);
		teamPage.enterGroupDescription(driver, groupDescription);
		teamPage.enterUsersEmail(driver, user1, user2);
		teamPage.clickOnSaveBtn(driver);

		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Workspace");
		commonPage.enterName(driver, workSpaceName+randString);
		folderActionPage.clickOnCreateBtn(driver);	
		commonPage.SelectSideBarMenu(driver, "My Documents");
		workspacePage.openWorkSpace(driver, workSpaceName+randString);
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath, jpgFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,jpgFile);
		String actualFilesName=fileActionsPage.getFileName(driver, jpgFile);
		softAssert.assertTrue(actualFilesName.contains(fileExactName),"File is not Uploaded");	
		commonPage.SelectSideBarMenu(driver, "My Documents");
		workspacePage.rightClickOnParticularWorkSpaceAndSelectOption(driver,  workSpaceName+randString, "Share");
		folderActionPage.enterInviteeName(driver, user1);
		folderActionPage.clickOninvitePeopleHeading(driver);
		folderActionPage.enterSharedNote(driver, "Test WorkSpace Shared");
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);		
		myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");

		//login with User1
		loginPage.loginIntoApp(driver, user1, testDataObj.getInviteePassword());
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "Team");
		teamPage.clickOnHeaderTab(driver, "Team");
		teamPage.clickDeleteAllExistingTeam(driver);
		teamPage.clickDeleteAllExistingTeam(driver);
		teamPage.clickOnInviteBtn(driver);
		teamPage.enterTeamEmailId(driver,sharedUserTeamMember);
		teamPage.clickOnHeading(driver);
		teamPage.enterTeamName(driver, testDataObj.getUserName());
		teamPage.selectRole(driver,testDataObj.getTeamRole2());
		teamPage.enterTeamPassword(driver, loginpassword);
		teamPage.enterTeamConfirmPwd(driver, loginpassword);
		teamPage.clickOnDontSendEmailCheckbox(driver);
		teamPage.clickOnSaveBtn(driver);

		commonPage.SelectSideBarMenu(driver, "Team");
		teamPage.clickOnHeaderTab(driver, "Mail Group");
//		teamPage.clickOnNewGroupBtn(driver);
//		teamPage.enterGroupName(driver, sharedUserGroupName);
		teamPage.enterGroupDescription(driver, groupDescription);
		teamPage.enterUsersEmail(driver, user1, user2);
		teamPage.clickOnSaveBtn(driver);

		commonPage.SelectSideBarMenu(driver, "My Documents");	
		commonPage.hardWait(2000);
		workspacePage.openWorkSpace(driver, workSpaceName+randString);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, fileExactName, "Share");
		commonPage.hardWait(3000);
		ArrayList<String> expectedSharedList = new ArrayList<String>(Arrays.asList(sharedUserGroupName,groupName+randomInt,ownerTeamMember,sharedUserTeamMember));	
		List<String> actualSharedLists=workspacePage.getShareListOnSharePopup(driver, expectedSharedList);
		softAssert.assertEquals(actualSharedLists, expectedSharedList,"Shared List Names Are not as Expected");
		folderActionPage.clickOnDoneBtn(driver);
		myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");

		//Delete WorkSpace		
		loginPage.loginIntoApp(driver, loginEmail, loginpassword);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");	
		workspacePage.deleteUploadedWorkSpace(driver,workSpaceName+randString,"Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		ReportListener.logToReport("Verified VerifyOwnerSmtpAndMailTemplateIfFolderIsSharedWithinWorkSpace Tests");	
		log.info("VerifyOwnerSmtpAndMailTemplateIfFolderIsSharedWithinWorkSpace() Test Completed");
	}

	@Test(description="Verify that Owner's Mail Group and Team is displaying On Share Popup if Shared User is a Reviewer",priority=8)
	public void VerifyUserOwnMailGroupAndTeamOnSharedWorkSpaceIfUserIsReviewer() throws Exception {
		log.info("VerifyOwnerMailGroupAndTeamOnSharedWorkSpaceIfUserIsTeamMember() Test Started");
		softAssert = new SoftAssert();
		String randString=commonPage.generateRndmString(driver);
		int randomInt=commonPage.generateRandomNumber(2);
		fileExactName=jpgFile.trim().split("\\.")[0];	
		String ownerTeamMember="automationOwnerNew"+randString+"@gmail.com";
		String sharedUserTeamMember="automationUserNew"+randString+"@gmail.com";
		String sharedUserGroupName="Share User Group";


		//Add Team And Mail Group Of Owner
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "Team");
		teamPage.clickOnHeaderTab(driver, "Team");
		teamPage.clickDeleteAllExistingTeam(driver);
		teamPage.clickDeleteAllExistingTeam(driver);
		teamPage.clickOnInviteBtn(driver);
		teamPage.enterTeamEmailId(driver,ownerTeamMember);
		teamPage.clickOnHeading(driver);
		teamPage.enterTeamName(driver, testDataObj.getUserName());
		teamPage.selectRole(driver,testDataObj.getTeamRole2());
		teamPage.enterTeamPassword(driver, loginpassword);
		teamPage.enterTeamConfirmPwd(driver, loginpassword);
		teamPage.clickOnDontSendEmailCheckbox(driver);
		teamPage.clickOnSaveBtn(driver);
		String actualSuccessullMsg=commonPage.getFlashMsg(driver);
		softAssert.assertEquals(actualSuccessullMsg, testDataObj.getExpectedTeamAddedMsg(),"Team Added Msg is not same as Expected");

		//Add Shared User As Team Reviewer
		commonPage.SelectSideBarMenu(driver, "Team");
		teamPage.clickOnHeaderTab(driver, "Team");
		teamPage.clickOnInviteBtn(driver);
		teamPage.enterTeamEmailId(driver,user1);
		teamPage.clickOnHeading(driver);
		teamPage.selectRole(driver,testDataObj.getTeamRole1());
		teamPage.clickOnSaveBtn(driver);

		commonPage.SelectSideBarMenu(driver, "Team");
		teamPage.clickOnHeaderTab(driver, "Mail Group");
//		teamPage.clickOnNewGroupBtn(driver);
//		teamPage.enterGroupName(driver, groupName+randomInt);
		teamPage.enterGroupDescription(driver, groupDescription);
		teamPage.enterUsersEmail(driver, user1, user2);
		teamPage.clickOnSaveBtn(driver);

		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Workspace");
		commonPage.enterName(driver, workSpaceName+randString);
		folderActionPage.clickOnCreateBtn(driver);	
		commonPage.SelectSideBarMenu(driver, "My Documents");
		workspacePage.openWorkSpace(driver, workSpaceName+randString);
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath, jpgFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,jpgFile);
		String actualFilesName=fileActionsPage.getFileName(driver, jpgFile);
		softAssert.assertTrue(actualFilesName.contains(fileExactName),"File is not Uploaded");	
		commonPage.SelectSideBarMenu(driver, "My Documents");
		workspacePage.rightClickOnParticularWorkSpaceAndSelectOption(driver,  workSpaceName+randString, "Share");
		folderActionPage.enterInviteeName(driver, user1);
		folderActionPage.clickOninvitePeopleHeading(driver);
		folderActionPage.enterSharedNote(driver, "Test WorkSpace Shared");
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);		
		myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");

		//login with User1
		loginPage.loginIntoApp(driver, user1, testDataObj.getInviteePassword());
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "Team");
		teamPage.clickOnHeaderTab(driver, "Team");
		teamPage.clickDeleteAllExistingTeam(driver);
		teamPage.clickDeleteAllExistingTeam(driver);
		teamPage.clickOnInviteBtn(driver);
		teamPage.enterTeamEmailId(driver,sharedUserTeamMember);
		teamPage.clickOnHeading(driver);
		teamPage.enterTeamName(driver, testDataObj.getUserName());
		teamPage.selectRole(driver,testDataObj.getTeamRole2());
		teamPage.enterTeamPassword(driver, loginpassword);
		teamPage.enterTeamConfirmPwd(driver, loginpassword);
		teamPage.clickOnDontSendEmailCheckbox(driver);
		teamPage.clickOnSaveBtn(driver);

		commonPage.SelectSideBarMenu(driver, "Team");
		teamPage.clickOnHeaderTab(driver, "Mail Group");
//		teamPage.clickOnNewGroupBtn(driver);
//		teamPage.enterGroupName(driver, sharedUserGroupName);
		teamPage.enterGroupDescription(driver, groupDescription);
		teamPage.enterUsersEmail(driver, user1, user2);
		teamPage.clickOnSaveBtn(driver);

		commonPage.SelectSideBarMenu(driver, "My Documents");	
		commonPage.hardWait(2000);
		workspacePage.openWorkSpace(driver, workSpaceName+randString);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, fileExactName, "Share");
		commonPage.hardWait(3000);
		ArrayList<String> expectedSharedList = new ArrayList<String>(Arrays.asList(sharedUserGroupName,sharedUserTeamMember));	
		List<String> actualSharedLists=workspacePage.getShareListOnSharePopup(driver, expectedSharedList);
		softAssert.assertEquals(actualSharedLists, expectedSharedList,"Shared List Names Are not as Expected");
		folderActionPage.clickOnDoneBtn(driver);
		myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");

		//Delete WorkSpace		
		loginPage.loginIntoApp(driver, loginEmail, loginpassword);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");	
		workspacePage.deleteUploadedWorkSpace(driver,workSpaceName+randString,"Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		ReportListener.logToReport("Verified VerifyOwnerSmtpAndMailTemplateIfFolderIsSharedWithinWorkSpace Tests");	
		log.info("VerifyOwnerSmtpAndMailTemplateIfFolderIsSharedWithinWorkSpace() Test Completed");
	}



//	@AfterClass (alwaysRun = true)
	public void tearDown() 
	{
		this.driver.quit();
		this.driver = null;
	}

}
