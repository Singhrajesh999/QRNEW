package tests.regression;

import java.io.File;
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
import pages.FileActionsPage;
import pages.FolderActionPage;
import pages.LoginPage;
import pages.MyProfilePage;
import pages.PreviewPage;
import pages.TrashSectionPage;
import pages.WebProofPage;
import pages.WeblinkPage;
import pages.WorkSpacePage;
import testData.TestData;
import utils.FileOperations;
import utils.GenericMethods;
import utils.ReadingEmails;

public class WebProofTests {
	private static final String pdfFile = null;
	SoftAssert softAssert;
	Logger log=null;
	public RemoteWebDriver driver;
	public DriverFactory driverFactory;
	String fileAttachmentPath=System.getProperty("user.dir")+File.separator +"bulkData"+File.separator;
	TestData testDataObj= new TestData();
	LoginPage loginPage=new LoginPage();
	Constants constants = new Constants();
	CommonPage commonPage= new CommonPage();
	FileActionsPage fileActionsPage=new FileActionsPage();
	FileOperations fileOperations = new FileOperations();
	FolderActionPage folderActionPage= new FolderActionPage();
	GenericMethods genericMethods=new GenericMethods();
	WebProofPage webProofPage=new WebProofPage();
	PreviewPage previewPage= new PreviewPage();
	ReadingEmails readingEmails=new ReadingEmails();
	WorkSpacePage workspacePage= new WorkSpacePage();
	MyProfilePage myProfilePage=new MyProfilePage();
	TrashSectionPage trashSectionPage= new TrashSectionPage();
	
	String httpType=testDataObj.getExpectedHttpType();
	String webProofName=testDataObj.getWebProofName();
	String httpsType=testDataObj.getExpectedHttpsType();
	String loginEmail=testDataObj.getUserLoginEmail();
	String loginpassword=testDataObj.getLoginPassword();
	String newFileName=testDataObj.getNewFileName();
	int randInt=commonPage.generateRndmInt(driver);
	String newWeblinkName="TestWeblink"+randInt;
	String folderName=testDataObj.getTestFolderName()+randInt;
	String sharedNoteMsg=testDataObj.getFileSharedNoteMsg();
	String inviteeEmail=testDataObj.getInviteeEmail();
	String gmailLogin=testDataObj.getforgotPwdGmailID();
	String gmailPassword=testDataObj.getGmailPwd();
	String approvedActivityLogMsg=testDataObj.getExpectedApprovedActivityLogMsg();
	String rejectedActivityLogMsg=testDataObj.getExpectedRejectedActivityLogMsg();
	String subject=testDataObj.getFileSharedDefaultMailSubject();
	public String fileExactName;

	RemoteWebDriver driverIncognito=null;
	RemoteWebDriver driverIncognito1=null;

	@BeforeClass(alwaysRun = true)
	public void loginIntoApp() throws Exception {
		log = Logger.getLogger(WebProofTests.class);
		PropertyConfigurator.configure(constants.CONFIG_LOG4J_FILE_PATH);
		this.driverFactory = new DriverFactory();
		this.driver = DriverFactory.getDriver();
		DriverFactory.setDriverFactory(this.driverFactory);
		this.driver.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		log.info("URL is entered in browser");
		loginPage.loginIntoApp(driver, loginEmail, loginpassword);
	}

	@Test(description = "verify that User is able to create Http Type WebProof", priority = 1)
	public void createRenameDeleteWebProof()throws Exception {
		log.info("createRenameDeleteWebProof() Test Started");
		softAssert = new SoftAssert();
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.deleteAllUploadedWebProof(driver, "My Documents",httpsType+webProofName,"Remove");
        trashSectionPage.emptyTrashSection(driver);
		commonPage.clickOnNewButton(driver);	
		commonPage.SelectNewBtnMenuValue(driver,"Website");
		webProofPage.SelectWebProofMenuValue(driver,httpsType);  
		String actualHeading=commonPage.getDialogueContainerHeading(driver);
		softAssert.assertEquals(actualHeading,testDataObj.getExpectedNewWebProofText(),"Dialouge Container Heading is Not Same As Expected");
		webProofPage.getDialogueContainerBox(driver);
		webProofPage.enterNewUrl(driver, newWeblinkName);
		commonPage.clickOnCreateBtn(driver);
		softAssert.assertTrue(webProofPage.getInvalidWebProofText(driver).contains(testDataObj.getInvalidWebProofText()),"Invalid WebProof Msg is not Same as Expected");
		webProofPage.clickOnCancelBtn(driver);
		commonPage.pageRefresh(driver);
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver,"Website");
		webProofPage.SelectWebProofMenuValue(driver,httpsType);
		webProofPage.enterNewUrl(driver, webProofName);
		commonPage.clickOnCreateBtn(driver);
		commonPage.hardWait(2000);
		String actualMsg =commonPage.getFlashMsg(driver);
		String expectedSuccesfullMsg = testDataObj.getExpectedWebProofCreatedMsg();
		softAssert.assertEquals(actualMsg, expectedSuccesfullMsg, "Created Toast Message is not as Expected");
		commonPage.SelectSideBarMenu(driver, "My Documents");
		String actualWebProofName=fileActionsPage.getFileName(driver,httpsType+webProofName);
		softAssert.assertEquals(actualWebProofName,httpsType+webProofName,"WebProof Name Is Not Same As Expected.");
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver,httpsType+webProofName,"Rename");
		commonPage.enterName(driver,testDataObj.getNewWebProofName());
		webProofPage.clickOnOkButton(driver);
		String actualNewName=fileActionsPage.getFileName(driver,testDataObj.getNewWebProofName());
		softAssert.assertEquals(actualNewName,testDataObj.getNewWebProofName(),"New WebProof Name Is Not Same As Expected.");
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver,testDataObj.getNewWebProofName(), "Remove");
		commonPage.pageRefresh(driver);
		trashSectionPage.emptyTrashSection(driver);
		List<String> allFileNames = fileActionsPage.getAllFileNames(driver);
		softAssert.assertFalse(allFileNames.contains(testDataObj.getNewWebProofName()),"WebProof is not removed");	
		softAssert.assertAll();	
		ReportListener.logToReport("createRenameDeleteWebProof() Tests");
		log.info("createRenameDeleteWebProof() Test Completed");
	}	

	@Test(description = "verify that User is able to create Http Type WebProof.", priority =2)
	public void createHttpWebProof()throws Exception {
		log.info("createHttpWebProof() Test Started");
		softAssert = new SoftAssert();
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.deleteAllUploadedWebProof(driver, "My Documents",httpsType+webProofName,"Remove");
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Website");
		webProofPage.SelectWebProofMenuValue(driver,httpType);  
		webProofPage.enterNewUrl(driver, webProofName);
		commonPage.clickOnCreateBtn(driver);
		commonPage.hardWait(2000);
		String actualMsg = commonPage.getFlashMsg(driver);
		String expectedSuccesfullMsg = testDataObj.getExpectedWebProofCreatedMsg();		
		softAssert.assertEquals(actualMsg, expectedSuccesfullMsg, "Web ProofCreated Message is not as Expected");
		commonPage.SelectSideBarMenu(driver, "My Documents");
		String actualWeblinkName=fileActionsPage.getFileName(driver,webProofName);
		softAssert.assertEquals(actualWeblinkName,httpType+webProofName,"WebProof Name Is Not Same As Expected.");
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver,httpType+webProofName,"Remove");
		commonPage.pageRefresh(driver);
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();	
		ReportListener.logToReport("createHttpWebProof() Tests");
		log.info("createHttpWebProof() Test Completed");
	}	

	@Test(description="Verify that User is able to set Expiry Date on WebProof",priority=3)
	public void SetExpiryDateOfWebProof() throws InterruptedException {
		log.info("SetExpiryDateOfWebProof() Test Started");
		softAssert = new SoftAssert();
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver); 
		commonPage.SelectNewBtnMenuValue(driver, "Website");
		webProofPage.SelectWebProofMenuValue(driver,httpsType);
		webProofPage.enterNewUrl(driver, webProofName);
		commonPage.clickOnCreateBtn(driver);
		commonPage.hardWait(2000);
		String actualMsg = commonPage.getFlashMsg(driver);
		softAssert.assertEquals(actualMsg,testDataObj.getExpectedWebProofCreatedMsg(),"Web Link Created Toast Msg is not Same as Expected");
		commonPage.SelectSideBarMenu(driver, "My Documents");
		String actualWebProofName=fileActionsPage.getFileName(driver, webProofName);
		softAssert.assertEquals(actualWebProofName,httpsType+webProofName,"WebProof Name Is Not Same As Expected.");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, httpsType+webProofName, "Set Expiry");
		String actualHeading=commonPage.getDialogueContainerHeading(driver);
		softAssert.assertEquals(actualHeading,"Set Expiry","Dialouge Container Heading is not Same As Expected");
		fileActionsPage.clickOnSetExpiryCheckBox(driver);
		fileActionsPage.clickOnEnterDateField(driver);
		fileActionsPage.selectDateFromDatePicker(driver,0);
		fileActionsPage.clickOnSaveChangesBtn(driver);
		commonPage.hardWait(2000);
		String actualSuccessfullMsg=commonPage.getFlashMsg(driver); 
		softAssert.assertEquals(actualSuccessfullMsg,testDataObj.getExpectedFileSetExpiryMsg(), "File Expiry Date Set Succesfully Msg is not As Expected");
		commonPage.pageRefresh(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.goToActivityTab(driver,httpsType+webProofName);
		ArrayList<String> expectedValue = new ArrayList<String>(Arrays.asList(testDataObj.getExpectedExpirySetActivityLogMsg()));
		List<String> actualActivityLog=previewPage.getApproveRejectListFromActivityContainer(driver, expectedValue);
		softAssert.assertEquals(actualActivityLog,expectedValue,"Activity Log Msgs are not Same as Expected");
		commonPage.hardWait(6000);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver,httpsType+webProofName,"Preview");	
		commonPage.switchWindows(driver, 1);
		softAssert.assertFalse(previewPage.IsCommentIconDisplayed(driver), "Comment Option is not Disabled");
		softAssert.assertFalse(previewPage.IsStickyNoteIconDisplayed(driver),"Drop Pin Msg Icon is not Disabled");
		commonPage.closeCurrentWindow(driver);
		commonPage.switchWindows(driver, 0);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver,httpsType+webProofName,"Remove");
		commonPage.pageRefresh(driver);
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		ReportListener.logToReport("SetExpiryDateOfWebProof() Tests");
		log.info("SetExpiryDateOfWebProof() Test Completed");
	}

	@Test(description = "verify that User is able to See Preview Of WebProof After Renaming", priority =4)
	public void renameWebProofAndOpenPreviewWindow()throws Exception {
		log.info("renameWebProofAndOpenPreviewWindow() Test Started");
		softAssert = new SoftAssert();
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.deleteAllUploadedWebProof(driver, "My Documents",httpsType+webProofName,"Remove");
        trashSectionPage.emptyTrashSection(driver);
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver,"Website");
		webProofPage.SelectWebProofMenuValue(driver,httpsType);  
		String actualHeading=commonPage.getDialogueContainerHeading(driver);
		softAssert.assertEquals(actualHeading,testDataObj.getExpectedNewWebProofText(),"Dialouge Container Heading is Not Same As Expected");
		webProofPage.enterNewUrl(driver, webProofName);
		commonPage.clickOnCreateBtn(driver);
		commonPage.hardWait(2000);
		String actualMsg = commonPage.getFlashMsg(driver);
		String expectedSuccesfullMsg = testDataObj.getExpectedWebProofCreatedMsg();
		softAssert.assertEquals(actualMsg, expectedSuccesfullMsg, "Created Toast Message is not as Expected");
		commonPage.SelectSideBarMenu(driver, "My Documents");
		String actualWebProofName=fileActionsPage.getFileName(driver,webProofName);
		softAssert.assertEquals(actualWebProofName,httpsType+webProofName,"WebProof Name Is Not Same As Expected.");
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver,httpsType+webProofName,"Rename");
		commonPage.enterName(driver,testDataObj.getNewWebProofName());
		webProofPage.clickOnOkButton(driver);
		String actualNewName=fileActionsPage.getFileName(driver,testDataObj.getNewWebProofName());
		softAssert.assertEquals(actualNewName,testDataObj.getNewWebProofName(),"New WebProof Name Is Not Same As Expected.");
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver,testDataObj.getNewWebProofName(),"Preview");	
		commonPage.switchWindows(driver, 1);
		softAssert.assertTrue(previewPage.IsCommentIconDisplayed(driver), "Comment Option is not Displayed");
		softAssert.assertTrue(previewPage.IsStickyNoteIconDisplayed(driver),"Drop Pin Msg Icon is not Displayed");
		commonPage.closeCurrentWindow(driver);
		commonPage.switchWindows(driver, 0);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver,testDataObj.getNewWebProofName(),"Remove");
		commonPage.pageRefresh(driver);
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();	
//		ReportListener.logToReport("renameWebProofAndOpenPreviewWindow() Tests");
		log.info("renameWebProofAndOpenPreviewWindow() Test Completed");
	}	

	@Test(description =" Verify that user is able to add a webProof into Starred Section", priority =5)
	public void addWebProofToStarredSection () throws Exception {
		log.info("addWebProofToStarredSection()  Test Started");
		softAssert = new SoftAssert();
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.deleteAllUploadedWebProof(driver, "My Documents",httpsType+webProofName,"Remove");
		trashSectionPage.emptyTrashSection(driver);
		commonPage.clickOnNewButton(driver); 
		commonPage.SelectNewBtnMenuValue(driver, "Website");
		webProofPage.SelectWebProofMenuValue(driver,httpsType);
		webProofPage.enterNewUrl(driver, webProofName);
		commonPage.clickOnCreateBtn(driver);
		String actualMsg = commonPage.getFlashMsg(driver);
		String expectedSuccesfullMsg = testDataObj.getExpectedWebProofCreatedMsg();
		softAssert.assertEquals(actualMsg, expectedSuccesfullMsg, "WebProof Created Message is not as Expecetd");
		commonPage.SelectSideBarMenu(driver, "My Documents");
		String actualWebProofName=fileActionsPage.getFileName(driver,webProofName);
		softAssert.assertEquals(actualWebProofName, httpsType+ webProofName,"WebProof Name Is Not Same As Expected.");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver,httpsType+ webProofName,"Add to Starred");
		String actualSuccessfullMsg=commonPage.getFlashMsg(driver);
		softAssert.assertEquals(actualSuccessfullMsg,testDataObj.getExpectedFileStarredMsg(),"File Starred Succesfully Msg is not As Expected");
		commonPage.SelectSideBarMenu(driver, "Starred");
		String actualWebProofName1=fileActionsPage.getFileName(driver,httpsType+webProofName);
		softAssert.assertEquals(actualWebProofName1,httpsType+webProofName ,"WebProof Name Is Not Same As Expected");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver,httpsType+ webProofName, "Preview");
		commonPage.switchWindows(driver, 1);
		softAssert.assertTrue(previewPage.IsCommentIconDisplayed(driver), "Comment Option is not Displayed");
		softAssert.assertTrue(previewPage.IsStickyNoteIconDisplayed(driver),"Drop Pin Msg Icon is not Displayed");
		commonPage.closeCurrentWindow(driver);
		commonPage.switchWindows(driver, 0);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver,httpsType+webProofName,"Remove");
		commonPage.pageRefresh(driver);
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
//		ReportListener.logToReport("addWebProofToStarredSection() Tests");
		log.info("addWebProofToStarredSection() Test Completed");
	}

	@Test(description = "verify that User is able to increment Version of WebProof", priority =6)
	public void incrementVersionOfWebProof() throws Exception {
		log.info("incrementVersionOfWebProof() Test Started");
		softAssert = new SoftAssert();
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.deleteAllUploadedWebProof(driver, "My Documents",httpsType+webProofName,"Remove");
        trashSectionPage.emptyTrashSection(driver);
		commonPage.clickOnNewButton(driver); 
		commonPage.SelectNewBtnMenuValue(driver,"Website"); 
		webProofPage.SelectWebProofMenuValue(driver,httpsType);
		webProofPage.enterNewUrl(driver,webProofName);
		commonPage.clickOnCreateBtn(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		String actualWebProofName=fileActionsPage.getFileName(driver,webProofName);
		softAssert.assertEquals(actualWebProofName, httpsType+webProofName,"WebProof Name Is Not Same As Expected.");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, httpsType+webProofName, "Increment Version");

		softAssert.assertEquals(commonPage.getFlashMsg(driver),testDataObj.getExpectedVersionIncrementedMsg(),"Version incremented msg is not as expected");
		String actualVersion=webProofPage.getVersionOfWebProof(driver, httpsType+webProofName);
		softAssert.assertEquals(actualVersion,"v2","Version no is not As Expected");
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver,httpsType+webProofName,"Add to Starred");
		commonPage.SelectSideBarMenu(driver, "Starred");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, httpsType+webProofName, "Increment Version");
		commonPage.hardWait(3000);
		String actualWebProofVersions=webProofPage.getVersionOfWebProof(driver,httpsType+webProofName);
		softAssert.assertEquals(actualWebProofVersions,"v3","Version no is not As Expected");
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver,httpsType+webProofName,"Remove");
		commonPage.pageRefresh(driver);
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
//		ReportListener.logToReport("incrementVersionOfWebProof() Tests");
		log.info("incrementVersionOfWebProof() Test Completed");
	} 

	@Test(description = "verify that User is able to see preview of WebProof", priority =7)
	public void previewWebProof() throws Exception {
		log.info("previewWebProof() Test Started");
		softAssert = new SoftAssert();
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.deleteAllUploadedWebProof(driver, "My Documents",httpsType+webProofName,"Remove");
        trashSectionPage.emptyTrashSection(driver);
		commonPage.clickOnNewButton(driver); 
		commonPage.SelectNewBtnMenuValue(driver, "Website"); 
		webProofPage.SelectWebProofMenuValue(driver,httpsType);
		webProofPage.enterNewUrl(driver,  webProofName);
		commonPage.clickOnCreateBtn(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		String actualWebProofName=fileActionsPage.getFileName(driver,  webProofName);
		softAssert.assertEquals(actualWebProofName, httpsType+webProofName,"WebProof Name Is Not Same As Expected.");
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.hardWait(2000);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, httpsType+webProofName, "Share");
		folderActionPage.enterMultipleInviteeName(driver, inviteeEmail,testDataObj.getUser2Email());
		folderActionPage.enterSharedNote(driver, sharedNoteMsg);
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);

		//Login From Invitee's Account and Approve File
	    driverIncognito = webProofPage.openNewIncognitoTab();
		driverIncognito.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driverIncognito, inviteeEmail, testDataObj.getInviteePassword());
		commonPage.SelectSideBarMenu(driverIncognito, "Shared With Me");
		commonPage.hardWait(3000);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driverIncognito, httpsType+webProofName, "Preview");

		commonPage.switchWindows(driverIncognito, 1);		
		softAssert.assertTrue(previewPage.IsCommentIconDisplayed(driverIncognito), "comment icon is not displayed");
		softAssert.assertTrue(previewPage.IsStickyNoteIconDisplayed(driverIncognito),"Sticky Note icon is not displayed");	
		//		softAssert.assertTrue(previewPage.IsPortraitModeIconDisplayed(driver),"Portrait Mode icon is not displayed");
		//		softAssert.assertTrue(previewPage.IsLandScapeModeIconDisplayed(driver),"LandScape Mode icon is not displayed");	
		//		softAssert.assertTrue(previewPage.IsDesktopModeIconDisplayed(driver),"Desktop Mode icon is not displayed");
		//		softAssert.assertTrue(previewPage.IsFullScreenIconDisplayed(driver),"Full Screen icon is not displayed");
		webProofPage.clickOnWebProofComment(driverIncognito);
		webProofPage.clickOnApproveBtn(driverIncognito);
		commonPage.closeExtraTab(driverIncognito);
		commonPage.switchWindows(driverIncognito, 0);
		myProfilePage.SelectProfileSubMenuValue(driverIncognito, "My Profile");
		String expUserName=commonPage.getProfileName(driverIncognito);
		webProofPage.closeCurrentWindow(driverIncognito);

		//Login From Invitee's Account and Reject File
	    driverIncognito1 = webProofPage.openNewIncognitoTab();
		driverIncognito1.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		commonPage.hardWait(2000);
		loginPage.loginIntoApp(driverIncognito1,testDataObj.getUser2Email(),testDataObj.getUser2Pwd());
		commonPage.SelectSideBarMenu(driverIncognito1, "Shared With Me");
		commonPage.hardWait(4000);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driverIncognito1, httpsType+webProofName, "Preview");

		commonPage.switchWindows(driverIncognito1, 1);
		softAssert.assertTrue(previewPage.IsCommentIconDisplayed(driverIncognito1), "comment icon is not displayed");
		softAssert.assertTrue(previewPage.IsStickyNoteIconDisplayed(driverIncognito1),"Sticky Note icon is not displayed");
		webProofPage.clickOnWebProofComment(driverIncognito1);
		webProofPage.clickOnRejectBtn(driverIncognito1);
		commonPage.closeExtraTab(driverIncognito1);
		commonPage.switchWindows(driverIncognito1, 0);
		myProfilePage.SelectProfileSubMenuValue(driverIncognito1, "My Profile");
		String expinviteeUserName=commonPage.getProfileName(driverIncognito1);
	//	myProfilePage.SelectProfileSubMenuValue(driverIncognito1, "Logout");
		webProofPage.closeCurrentWindow(driverIncognito1);

		//login With Inviter's Account
//		loginPage.loginIntoApp(driver, loginEmail, loginpassword);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.hardWait(2000);
		String ApprovedFilesubject=expUserName+" "+testDataObj.getApproveFileDefaultMailSubject()+" "+httpsType+webProofName;
		String RejectedFileSubject=expinviteeUserName+" "+testDataObj.getRejectFileDefaultMailSubject()+" "+httpsType+webProofName;

		//Verify Mail Approved WebProof Mail
		boolean status=readingEmails.isMailBodyContentDisplayed("qrprojecttest01@gmail.com", "result1029", ApprovedFilesubject,httpsType+webProofName);
		softAssert.assertTrue(status,"Default Approve File Mail is not coming");

		fileActionsPage.goToActivityTab(driver, httpsType+webProofName);
		ArrayList<String> expectedValue = new ArrayList<String>(Arrays.asList("rejected.","approved."));
		ArrayList<String> expectedData = new ArrayList<String>(Arrays.asList(expinviteeUserName+" "+rejectedActivityLogMsg,expUserName+" "+approvedActivityLogMsg));
		List<String> actualActivityLog=previewPage.getApproveRejectListFromActivityContainer(driver, expectedValue);
		softAssert.assertEquals(actualActivityLog, expectedData, "Activity Log Msgs are not Same as Expected");
		commonPage.hardWait(1000);
		fileActionsPage.clickOnActivityContainerCloseBtn(driver);
		
		//Verify Mail Reject File Mail
		boolean statusIs=readingEmails.isMailBodyContentDisplayed("qrprojecttest01@gmail.com", "result1029",RejectedFileSubject,httpsType+webProofName);
		softAssert.assertTrue(statusIs,"Default Rejected File Mail is not coming");

		//Delete uploaded File
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver,httpsType+webProofName,"Remove");
		commonPage.pageRefresh(driver);
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
//		ReportListener.logToReport("previewWebProof() Tests");
		log.info("previewWebProof() Test Completed");
	} 

	@Test(description = "Share WebProof With Can View Permission", priority =8)
	public void shareWebProofWithViewOnlyPermission() throws Exception {
		log.info("shareWebProofWithViewOnlyPermission() Test Started");
		softAssert = new SoftAssert();
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.closeIncognitoWindow(driverIncognito);
		commonPage.closeIncognitoWindow(driverIncognito1);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver); 
		commonPage.SelectNewBtnMenuValue(driver, "Website"); 
		webProofPage.SelectWebProofMenuValue(driver,httpsType);
		webProofPage.enterNewUrl(driver,webProofName);
		commonPage.clickOnCreateBtn(driver);
		commonPage.SelectSideBarMenu(driver,"My Documents");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, httpsType+webProofName, "Share");

		folderActionPage.enterInviteeName(driver, inviteeEmail);
		folderActionPage.clickOninvitePeopleHeading(driver);
    	folderActionPage.SelectShareAction(driver,"Viewer");
		folderActionPage.enterSharedNote(driver, sharedNoteMsg);
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
//		myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");

		//Login From Invitee's Account
		driverIncognito = webProofPage.openNewIncognitoTab();
		driverIncognito.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driverIncognito, inviteeEmail, testDataObj.getInviteePassword());
		commonPage.SelectSideBarMenu(driverIncognito, "Shared With Me");
		commonPage.hardWait(3000);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driverIncognito, httpsType+webProofName, "Preview");

		commonPage.switchWindows(driverIncognito, 1);
		softAssert.assertFalse(previewPage.IsCommentIconDisplayed(driverIncognito), "comment icon is not disabled");
		softAssert.assertFalse(previewPage.IsStickyNoteIconDisplayed(driverIncognito),"Sticky Note icon is not disabled");
		commonPage.closeExtraTab(driverIncognito);
		commonPage.switchWindows(driverIncognito, 0); 
		webProofPage.closeCurrentWindow(driverIncognito);

//		loginPage.loginIntoApp(driver, loginEmail, loginpassword);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver,httpsType+webProofName, "Remove");
		commonPage.pageRefresh(driver);
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
//		ReportListener.logToReport("shareWebProofWithViewOnlyPermission() Tests");
		log.info("shareWebProofWithViewOnlyPermission() Test Completed");
	}

	@Test(description = "Share WebProof With Can Comment Permission", priority =9)
	public void shareWebProofWithCommentPermission() throws Exception {
		log.info("shareWebProofWithCommentPermission() Test Started");
		softAssert = new SoftAssert();
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.closeIncognitoWindow(driverIncognito);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver); 
		commonPage.SelectNewBtnMenuValue(driver, "Website"); 
		webProofPage.SelectWebProofMenuValue(driver,httpsType);
		webProofPage.enterNewUrl(driver,webProofName);
		commonPage.clickOnCreateBtn(driver);
		commonPage.SelectSideBarMenu(driver,"My Documents");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, httpsType+webProofName, "Share");

		folderActionPage.enterInviteeName(driver, inviteeEmail);
		folderActionPage.clickOninvitePeopleHeading(driver);
		folderActionPage.SelectShareAction(driver, "Commenter");
		folderActionPage.enterSharedNote(driver, sharedNoteMsg);
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);


		//Login From Invitee's Account
		driverIncognito = webProofPage.openNewIncognitoTab();
		driverIncognito.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driverIncognito, inviteeEmail, testDataObj.getInviteePassword());
		commonPage.SelectSideBarMenu(driverIncognito, "Shared With Me");
		commonPage.hardWait(3000);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driverIncognito, httpsType+webProofName, "Preview");

		commonPage.switchWindows(driverIncognito, 1);
		softAssert.assertTrue(previewPage.IsCommentIconDisplayed(driverIncognito), "comment icon is not disabled");
		softAssert.assertTrue(previewPage.IsStickyNoteIconDisplayed(driverIncognito),"Sticky Note icon is not disabled");
		commonPage.closeExtraTab(driverIncognito);
		commonPage.switchWindows(driverIncognito, 0);
		webProofPage.closeCurrentWindow(driverIncognito);
		
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver,httpsType+webProofName,"Remove");
		commonPage.pageRefresh(driver);
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
//		ReportListener.logToReport("shareWebProofWithCommentPermission() Tests");
		log.info("shareWebProofWithCommentPermission() Test Completed");
	}

	
	@Test(description = "increment WebProof Version In Shared WorkSpace", priority =10)
	public void incrementWebProofVersionInSharedWorkSpace() throws Exception {
		log.info("incrementWebProofVersionInSharedWorkSpace() Test Started");
		softAssert = new SoftAssert();
		String workSpaceName="TestWorkSpace"+randInt;
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.closeIncognitoWindow(driverIncognito);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.deleteAllUploadedWebProof(driver, "My Documents",httpsType+webProofName,"Remove");
		commonPage.pageRefresh(driver);
		trashSectionPage.emptyTrashSection(driver);
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Workspace");
		commonPage.enterName(driver, workSpaceName);
		folderActionPage.clickOnCreateBtn(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");

		//Verify Shared Workspace
		String actualWorkSpaceName=workspacePage.getWorkSpaceName(driver, workSpaceName);
		softAssert.assertEquals(actualWorkSpaceName, workSpaceName,"WorkSpace Name Is Not As Expected");
		workspacePage.openWorkSpace(driver, workSpaceName);
		commonPage.clickOnNewButton(driver); 
		commonPage.SelectNewBtnMenuValue(driver, "Website");
		webProofPage.SelectWebProofMenuValue(driver,httpsType);
		webProofPage.enterNewUrl(driver,webProofName);
		commonPage.clickOnCreateBtn(driver);
		String actualWebProofName=fileActionsPage.getFileName(driver,webProofName);
		softAssert.assertEquals(actualWebProofName, httpsType+webProofName,"WebProof Name Is Not Same As Expected.");	
		commonPage.SelectSideBarMenu(driver, "My Documents");
		workspacePage.rightClickOnParticularWorkSpaceAndSelectOption(driver, workSpaceName,"Share");
		folderActionPage.enterInviteeName(driver,inviteeEmail);
		folderActionPage.clickOninvitePeopleHeading(driver);
		folderActionPage.enterSharedNote(driver, "Test WorkSpace Shared");
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
//		myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");
		driverIncognito = webProofPage.openNewIncognitoTab();
		driverIncognito.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driverIncognito, inviteeEmail,testDataObj.getInviteePassword());
		workspacePage.openWorkSpace(driverIncognito, workSpaceName);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driverIncognito,httpsType+webProofName,"Increment Version");;
		commonPage.hardWait(3000);
		String actualVersion=webProofPage.getVersionOfWebProof(driverIncognito, httpsType+webProofName);
		webProofPage.closeCurrentWindow(driverIncognito);

//		loginPage.loginIntoApp(driver, loginEmail,loginpassword);
		softAssert.assertEquals(actualVersion, "v2","Version no is not Same As Expected");	
		commonPage.SelectSideBarMenu(driver, "My Documents");
		workspacePage.deleteUploadedWorkSpace(driver,workSpaceName,"Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		ReportListener.logToReport("incrementWeblinkVersionInSharedWorkSpace() Tests");
		log.info("incrementWeblinkVersionInSharedWorkSpace() Test Completed");
	} 

	@Test(description ="verify that User is able to move a webProof into folder", priority=11)
	public void moveWebProofIntoFolder() throws Exception {
		log.info("moveWebProofIntoFolder()  Test Started");
		softAssert = new SoftAssert();
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver); 
		commonPage.SelectNewBtnMenuValue(driver, "Website");
		webProofPage.SelectWebProofMenuValue(driver,httpType);
		webProofPage.enterNewUrl(driver,webProofName);
		commonPage.clickOnCreateBtn(driver);
		String actualMsg = commonPage.getFlashMsg(driver);
		String expectedSuccesfullMsg = testDataObj.getExpectedWebProofCreatedMsg();
		softAssert.assertEquals(actualMsg, expectedSuccesfullMsg, "WebProof Created Message is not as Expected");
		commonPage.SelectSideBarMenu(driver, "My Documents");
		String actualWeblinkName=fileActionsPage.getFileName(driver, webProofName);
		softAssert.assertEquals(actualWeblinkName, httpType+webProofName,"WebProof Name Is Not Same As Expected.");
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Folder");
		commonPage.enterName(driver, folderName);
		folderActionPage.clickOnCreateBtn(driver);
		String actualSuccessfullMsg=commonPage.getFlashMsg(driver);
		String expectedSuccesfullMsg2=testDataObj.getExpectedFolderCreatedMsg();
		softAssert.assertEquals(actualSuccessfullMsg, expectedSuccesfullMsg2, "Folder created Succesfully Msg is not As Expected");
		String actualFolderName=folderActionPage.getFolderName(driver, folderName);
		softAssert.assertEquals(actualFolderName, folderName,"Folder Name Is Not Same As Expected.");
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver,webProofName,"Move File");

		fileActionsPage.selectFolderNameFromDocumentContainer(driver, folderName);
		fileActionsPage.clickOnMoveToBtn(driver);
		String actualSuccessfullMsg3=commonPage.getFlashMsg(driver);
		String expectedSuccesfullMsg3=testDataObj.getExpectedFileMovedMsg();
		softAssert.assertEquals(actualSuccessfullMsg3, expectedSuccesfullMsg3, "File Moved Succesfully Msg is not As Expected");
		folderActionPage.openFolder(driver, folderName);
		commonPage.hardWait(2000);
		String actualFileName=fileActionsPage.getFileName(driver, webProofName);
		softAssert.assertEquals(actualFileName, httpType+webProofName,"WebProof Name Is Not Same As Expected.");
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.deleteUploadedFolder(driver,folderName,"Remove");
		commonPage.pageRefresh(driver);
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
//		ReportListener.logToReport("moveWebProofIntoFolder() Tests");
		log.info("moveWebProofIntoFolder() Test Completed");
	}

	@Test(description = "verify that User is able to Create Only Limited WebProof", priority =12)
	public void verifyLimitedWebProofCreation() throws Exception {
		log.info("verifyLimitedWebProofCreation() Test Started");
		softAssert = new SoftAssert();
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.closeIncognitoWindow(driverIncognito1);
		commonPage.deleteAllUploadedWebProof(driver, "My Documents",httpsType+webProofName,"Remove");
		trashSectionPage.emptyTrashSection(driver);
		for(int i=0;i<5;i++) {
			commonPage.hardWait(1500);
			commonPage.SelectSideBarMenu(driver, "My Documents");
			commonPage.clickOnNewButton(driver); 
			commonPage.SelectNewBtnMenuValue(driver, "Website");
			webProofPage.SelectWebProofMenuValue(driver,httpsType);
			webProofPage.enterNewUrl(driver,webProofName);
			commonPage.clickOnCreateBtn(driver);
			String actualWebProofName=fileActionsPage.getFileName(driver,webProofName);
			softAssert.assertEquals(actualWebProofName, httpsType+webProofName,"WebProof Name Is Not Same As Expected.");
			if(i+1==5) {
				commonPage.SelectSideBarMenu(driver, "My Documents");
				commonPage.clickOnNewButton(driver); 
				commonPage.SelectNewBtnMenuValue(driver,"Website");
				String actualHeading=webProofPage.getInvalidWebProofText(driver);
				softAssert.assertTrue(actualHeading.contains("You have reached the maximum limit of 5 websites allowed"),"Limit Reached Alert Box is not coming");
				fileActionsPage.clickOnOkButton(driver);
			}
		}
		commonPage.deleteAllUploadedWebProof(driver, "My Documents",httpsType+webProofName,"Remove");
		commonPage.pageRefresh(driver);
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
//		ReportListener.logToReport("verifyLimitedWebProofCreation() Tests");
		log.info("verifyLimitedWebProofCreation() Test Completed");
	}

	@Test(description = "verify that User is able to Create Only Limited WebProof in Shared WorkSpace", priority =13)
	public void verifyWebProofLimitInSharedWorkSpace() throws Exception {
		log.info("verifyWebProofLimitInSharedWorkSpace() Test Started");
		softAssert = new SoftAssert();
		String workSpaceName="TestWorkSpace"+randInt;
		commonPage.WaitForLogo(driver);
		commonPage.closeIncognitoWindow(driverIncognito);
		commonPage.deleteAllUploadedWebProof(driver, "My Documents",httpsType+webProofName,"Remove");
		trashSectionPage.emptyTrashSection(driver);
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Workspace");
		commonPage.enterName(driver, workSpaceName);
		folderActionPage.clickOnCreateBtn(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		workspacePage.rightClickOnParticularWorkSpaceAndSelectOption(driver,workSpaceName,"Share");
		folderActionPage.enterInviteeName(driver,inviteeEmail);
		folderActionPage.clickOninvitePeopleHeading(driver);
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
//		myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");
		
		driverIncognito = webProofPage.openNewIncognitoTab();
		driverIncognito.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driverIncognito,inviteeEmail,testDataObj.getInviteePassword());
		commonPage.WaitForLogo(driverIncognito);
		workspacePage.openWorkSpace(driverIncognito, workSpaceName);
		for(int i=0;i<5;i++) {
			commonPage.hardWait(1500);
			commonPage.clickOnNewButton(driverIncognito); 
			commonPage.SelectNewBtnMenuValue(driverIncognito, "Website");
			webProofPage.SelectWebProofMenuValue(driverIncognito,httpsType);
			webProofPage.enterNewUrl(driverIncognito,webProofName);
			commonPage.clickOnCreateBtn(driverIncognito);
			if(i+1==5) {
				commonPage.clickOnNewButton(driverIncognito); 
				commonPage.SelectNewBtnMenuValue(driverIncognito, "Website");
				String actualHeading=webProofPage.getInvalidWebProofText(driverIncognito);
				softAssert.assertTrue(actualHeading.contains("You have reached the maximum limit of 5 websites allowed"),"Limit Reached Alert Box is not coming");
				fileActionsPage.clickOnOkButton(driverIncognito);
			}
		}
//		myProfilePage.SelectProfileSubMenuValue(driverIncognito, "Sign Out");
		webProofPage.closeCurrentWindow(driverIncognito);
		
//		loginPage.loginIntoApp(driver, loginEmail, loginpassword);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		workspacePage.deleteUploadedWorkSpace(driver,workSpaceName,"Remove");
		commonPage.pageRefresh(driver);
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
//		ReportListener.logToReport("verifyWebProofLimitInSharedWorkSpace() Tests");
		log.info("verifyWebProofLimitInSharedWorkSpace() Test Completed");
	}
	
	@Test(description = "Share WebProof With Can Comment Permission", priority =14)
	public void CopyShareWebProofLinkWithCanCommentPermission() throws Exception {
		log.info("CopyShareWebProofLinkWithCanCommentPermission() Test Started");
		softAssert = new SoftAssert();
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver); 
		commonPage.SelectNewBtnMenuValue(driver, "Website"); 
		webProofPage.SelectWebProofMenuValue(driver,httpsType);
		webProofPage.enterNewUrl(driver,webProofName);
		commonPage.clickOnCreateBtn(driver);
		commonPage.SelectSideBarMenu(driver,"My Documents");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, httpsType+webProofName, "Share");
		fileActionsPage.SelectCopyLinkOption(driver,"Comment");
		String actualCopyLink=folderActionPage.getShareLinkText(driver);
		folderActionPage.clickOnCancelBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
		myProfilePage.SelectProfileSubMenuValue(driver, "logout");
		commonPage.hardWait(3000);
		driver.get(actualCopyLink);
		commonPage.switchWindows(driver, 0);
		previewPage.enterAnonymousName(driver, testDataObj.getUserName());
		previewPage.clickOnStartReviewingBtn(driver);
		softAssert.assertTrue(previewPage.IsCommentIconDisplayed(driver), "comment icon is not displayed");
		softAssert.assertTrue(previewPage.IsStickyNoteIconDisplayed(driver),"Sticky Note icon is not displayed");
		commonPage.closeExtraTab(driver);

		driver.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
	//	loginPage.loginIntoApp(driver, loginEmail, loginpassword);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver,httpsType+webProofName,"Remove");
		commonPage.pageRefresh(driver);
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
//		ReportListener.logToReport("CopyShareWebProofLinkWithCanCommentPermission() Tests");
		log.info("CopyShareWebProofLinkWithCanCommentPermission() Test Completed");
	}

	@Test(description = "Share WebProof With Can View  Permission", priority =15)
	public void CopyShareWebProofLinkWithCanViewPermission() throws Exception {
		log.info("CopyShareWebProofLinkWithCanViewPermission() Test Started");
		softAssert = new SoftAssert();
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver); 
		commonPage.SelectNewBtnMenuValue(driver, "Website"); 
		webProofPage.SelectWebProofMenuValue(driver,httpsType);
		webProofPage.enterNewUrl(driver,webProofName);
		commonPage.clickOnCreateBtn(driver);
		commonPage.SelectSideBarMenu(driver,"My Documents");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, httpsType+webProofName, "Share");

		fileActionsPage.SelectCopyLinkOption(driver,"View");
		String actualCopyLink=folderActionPage.getShareLinkText(driver);
		folderActionPage.clickOnCancelBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
		myProfilePage.SelectProfileSubMenuValue(driver, "Logout");
		commonPage.hardWait(3000);
		driver.get(actualCopyLink);
		softAssert.assertFalse(previewPage.IsCommentIconDisplayed(driver), "comment icon is not disabled");
		softAssert.assertFalse(previewPage.IsStickyNoteIconDisplayed(driver),"Sticky Note icon is not disabled");
		commonPage.closeExtraTab(driver);

		//Delete Shared File4
		driver.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driver, loginEmail, loginpassword);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver,httpsType+webProofName,"Remove");
		commonPage.pageRefresh(driver);
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
//		ReportListener.logToReport("CopyShareWebProofLinkWithCanViewPermission() Tests");
		log.info("CopyShareWebProofLinkWithCanViewPermission() Test Completed");
	}

	@Test(description = "Share WebProof With Allow Comment Without Login Functionality", priority =16)
	public void shareWebProofWithAllowCommentWithoutLoginPermission() throws Exception {
		log.info("shareWebProofWithAllowCommentWithoutLoginPermission() Test Started");
		softAssert = new SoftAssert();
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver); 
		commonPage.SelectNewBtnMenuValue(driver, "Website"); 
		webProofPage.SelectWebProofMenuValue(driver,   httpsType);
		webProofPage.enterNewUrl(driver,  webProofName);
		commonPage.clickOnCreateBtn(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		String actualWebProofName=fileActionsPage.getFileName(driver,webProofName);
		softAssert.assertEquals(actualWebProofName, httpsType+webProofName,"WebProof Name Is Not Same As Expected.");
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver,httpsType+webProofName,"Share");

		folderActionPage.enterInviteeName(driver, inviteeEmail);
		folderActionPage.clickOninvitePeopleHeading(driver);	
		folderActionPage.enterSharedNote(driver, sharedNoteMsg);
		folderActionPage.clickOnAllowCommentCheckBox(driver);
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
		//myProfilePage.SelectProfileSubMenuValue(driver, "Logout");
		
	    driverIncognito = webProofPage.openNewIncognitoTab();
		String link=readingEmails.getViewFileLink(subject,httpsType+webProofName);
		System.out.println("link is"+link);
		driverIncognito.get(link);
		commonPage.switchWindows(driverIncognito, 0);
		previewPage.enterAnonymousName(driverIncognito, testDataObj.getUserName());
		previewPage.clickOnStartReviewingBtn(driverIncognito);
		softAssert.assertTrue(previewPage.IsCommentIconDisplayed(driverIncognito), "comment icon is not displayed");
		softAssert.assertTrue(previewPage.IsStickyNoteIconDisplayed(driverIncognito),"Sticky Note icon is not displayed");
		webProofPage.clickOnWebProofComment(driverIncognito);
		webProofPage.clickOnApproveBtn(driverIncognito);	
		commonPage.closeCurrentWindow(driverIncognito);;

		//Delete Shared File
		driver.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
	//loginPage.loginIntoApp(driver, loginEmail, loginpassword);
		String actualName=previewPage.getApproveRejectList(driver);
		softAssert.assertTrue(actualName.contains(testDataObj.getUserName()),"Shared User Name is not Same As Expected");
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver,httpsType+webProofName, "Remove");
		commonPage.pageRefresh(driver);
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
//		ReportListener.logToReport("shareWebProofWithAllowCommentWithoutLoginPermission() Tests");
		log.info("shareWebProofWithAllowCommentWithoutLoginPermission() Test Completed");
	} 

//	@AfterClass(alwaysRun = true)
	public void browserQuit() {
		this.driver.quit(); 
		this.driver = null;
	}
}
