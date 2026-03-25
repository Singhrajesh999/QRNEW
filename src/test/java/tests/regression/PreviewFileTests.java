package tests.regression;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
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
import pages.FolderActionPage;
import pages.FileActionsPage;
import pages.LoginPage;
import pages.MyProfilePage;
import pages.PreviewPage;
import pages.RecentPage;
import pages.TrashSectionPage;
import pages.VideoProofingPage;
import testData.TestData;
import utils.FileOperations;
import utils.ReadingEmails;


public class PreviewFileTests {
	SoftAssert softAssert;
	Logger log=null;
	public RemoteWebDriver driver;
	public DriverFactory driverFactory;

	Constants constants = new Constants();
	FileOperations fileOperations= new FileOperations();
	TestData testDataObj= new TestData();
	LoginPage loginPage=new LoginPage();
	FileActionsPage fileActionsPage= new FileActionsPage();
	RecentPage recentPage = new RecentPage();
	FolderActionPage folderActionPage= new FolderActionPage();
	CommonPage commonPage= new CommonPage();
	TrashSectionPage trashSectionPage=new TrashSectionPage();
	PreviewPage previewPage= new PreviewPage();
	ReadingEmails readingEmails=new ReadingEmails();
	MyProfilePage myProfilePage=new MyProfilePage();
	VideoProofingPage videoProofingPage=new VideoProofingPage();

	String loginEmail=testDataObj.getUserLoginEmail();
	String loginpassword=testDataObj.getLoginPassword();

	//Bulk data file Path
	String fileAttachmentPath=System.getProperty("user.dir")+File.separator +"bulkData"+File.separator;

	//test Data Download Path
	Path currentRelativePath = Paths.get("");
	String s = currentRelativePath.toAbsolutePath().toString();
	String downloadDataPath = s + File.separator + "testDownloadedItems" + File.separator;

	String sharedNoteMsg=testDataObj.getFileSharedNoteMsg();
	String inviteeEmail=testDataObj.getInviteeEmail();

	String jpgFile=testDataObj.getJpgFile();
	String pdfFile=testDataObj.getPdfFile();
	String pngFile=testDataObj.getPngFile();
	String appUrl=fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl");
	String gmailLogin=testDataObj.getUserLoginEmail();
	String gmailPassword="qywjlxhmqxqtygmr";
	String approvedActivityLogMsg=testDataObj.getExpectedApprovedActivityLogMsg();
	String rejectedActivityLogMsg=testDataObj.getExpectedRejectedActivityLogMsg();
	RemoteWebDriver driverIncognito=null;


	@BeforeClass(alwaysRun = true)
	public void loginIntoApp() throws Exception 
	{
		fileOperations.makeDirectoryEmpty(downloadDataPath);
		log = Logger.getLogger(PreviewFileTests.class);
		PropertyConfigurator.configure(constants.CONFIG_LOG4J_FILE_PATH);
		this.driverFactory = new DriverFactory();
		this.driver = DriverFactory.getDriver();
		DriverFactory.setDriverFactory(this.driverFactory);
		this.driver.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		log.info("URL is entered in browser");
		loginPage.loginIntoApp(driver, loginEmail, loginpassword);
	}

	@Test(description="Verify that User is able to approved,rejected,download png file",priority=1)
	public void previewPngFile() throws Exception {
		log.info("previewPngFile() Test Started");
		softAssert = new SoftAssert();
		//Upload File and Share it With Other User
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,jpgFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,jpgFile);
		String actualFileName=fileActionsPage.getFirstFileName(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		videoProofingPage.hardWait(2000);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, jpgFile,"Share");
		folderActionPage.enterMultipleInviteeName(driver, inviteeEmail,testDataObj.getUser2Email());
		folderActionPage.enterSharedNote(driver, sharedNoteMsg);
//		folderActionPage.clickOnDisableDownloadCheckBox(driver);
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);

		//Login From Invitee's Account and Approve File
		driverIncognito=folderActionPage.openNewIncognitoTab();
		driverIncognito.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driverIncognito, inviteeEmail, testDataObj.getInviteePassword());	
		commonPage.SelectSideBarMenu(driverIncognito, "Shared With Me");
		videoProofingPage.hardWait(3000);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driverIncognito, jpgFile,"Preview");
		commonPage.switchWindows(driverIncognito, 1);	
		videoProofingPage.selectValueFromDownloadDropDown(driverIncognito, "File");
		videoProofingPage.clickOnApproveBtn(driverIncognito);
		videoProofingPage.clickOnYesBtn(driverIncognito);
		String actualMsg=videoProofingPage.getNotificationMsgOnPreviewWindow(driverIncognito);
		softAssert.assertEquals(actualMsg,testDataObj.getExpectedFileApprovedMsg(),"Toast Msg is not Same As Expected");
		String actualUrl=driverIncognito.getCurrentUrl();
		softAssert.assertTrue(videoProofingPage.IsCommentIconDisplayed(driverIncognito), "comment icon is not displayed");
		softAssert.assertTrue(videoProofingPage.IsStickyNoteIconDisplayed(driverIncognito),"Sticky Note icon is not displayed");
		softAssert.assertTrue(videoProofingPage.IsFreeHandToolDisplayed(driverIncognito),"Hand Tool icon is not displayed");
		softAssert.assertTrue(actualUrl.contains(testDataObj.getUrlForNonPaidUsers()),"App Url is not same as expected on Proofing Window");
		videoProofingPage.closeExtraTab(driverIncognito);
		videoProofingPage.switchWindows(driverIncognito, 0);
		myProfilePage.SelectProfileSubMenuValue(driverIncognito, "My Profile");
		String expUserName=commonPage.getProfileName(driverIncognito);
		myProfilePage.SelectProfileSubMenuValue(driverIncognito, "Logout");
		boolean isFileDownloaded=fileOperations.isFileExist(actualFileName, downloadDataPath);
		softAssert.assertTrue(isFileDownloaded, "Downloaded Files Does not Exist in Specified Path");

		//Login From Invitee's Account and Reject File
		loginPage.loginIntoApp(driverIncognito,testDataObj.getUser2Email(),testDataObj.getUser2Pwd());	
		commonPage.SelectSideBarMenu(driverIncognito, "Shared With Me");
		videoProofingPage.hardWait(3000);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driverIncognito, jpgFile, "Preview");
		videoProofingPage.switchWindows(driverIncognito, 1);
		videoProofingPage.clickOnReworkBtn(driverIncognito);
		videoProofingPage.clickOnYesBtn(driverIncognito);
		String actualFileRejectedMsg=videoProofingPage.getNotificationMsgOnPreviewWindow(driverIncognito);
		softAssert.assertEquals(actualFileRejectedMsg,testDataObj.getExpectedFileRejectedMsg(),"Toast Msg is not Same As Expected");
		softAssert.assertTrue(videoProofingPage.IsCommentIconDisplayed(driverIncognito), "comment icon is not displayed");
		softAssert.assertTrue(videoProofingPage.IsStickyNoteIconDisplayed(driverIncognito),"Sticky Note icon is not displayed");
		softAssert.assertTrue(videoProofingPage.IsFreeHandToolDisplayed(driverIncognito),"Hand Tool icon is not displayed");
		videoProofingPage.closeExtraTab(driverIncognito);
		videoProofingPage.switchWindows(driverIncognito, 0);
		myProfilePage.SelectProfileSubMenuValue(driverIncognito, "My Profile");
		String expinviteeUserName=commonPage.getProfileName(driverIncognito);
//		myProfilePage.SelectProfileSubMenuValue(driver, "Logout");
		videoProofingPage.closeCurrentWindow(driverIncognito);

		//login With Inviter's Account
		commonPage.SelectSideBarMenu(driver, "My Documents");
		videoProofingPage.hardWait(2000);
		String ApprovedFilesubject=expUserName+" "+testDataObj.getApproveFileDefaultMailSubject()+" "+actualFileName;
		String RejectedFileSubject=expinviteeUserName+" "+testDataObj.getRejectFileDefaultMailSubject()+" "+actualFileName;
		boolean status=readingEmails.isMailBodyContentDisplayed("qrprojecttest01@gmail.com","result1029", ApprovedFilesubject,actualFileName);
		softAssert.assertTrue(status,"Default Approve File Mail is not coming");
		fileActionsPage.goToActivityTab(driver, actualFileName);
		ArrayList<String> expectedValue = new ArrayList<String>(Arrays.asList("rejected.","approved."));
		ArrayList<String> expectedData = new ArrayList<String>(Arrays.asList(expinviteeUserName+" "+rejectedActivityLogMsg,expUserName+" "+approvedActivityLogMsg));
		List<String> actualActivityLog=previewPage.getApproveRejectListFromActivityContainer(driver, expectedValue);
		softAssert.assertEquals(actualActivityLog, expectedData, "Activity Log Msgs are not Same as Expected");
		boolean statusIs=readingEmails.isMailBodyContentDisplayed("qrprojecttest01@gmail.com","result1029",RejectedFileSubject,actualFileName);
		softAssert.assertTrue(statusIs,"Default Rejected File Mail is not coming");

		//Delete uploaded File
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver,jpgFile, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
//		ReportListener.logToReport("Verified previewApprovedRejectedDownloadPngFile() Tests");
		log.info("previewPngFile() Test Completed");
	}

/*	@Test(description="Verify that User is able to approved,rejected,download Audio file",priority=2)	public void previewAudioFile() throws Exception {
		log.info("previewAudioFile() Test Started");
		softAssert = new SoftAssert();
		String audioFile=testDataObj.getAudioFile();
		
		videoProofingPage.closeIncognitoWindow(driverIncognito);
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,audioFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,audioFile);
		String actualFileName=fileActionsPage.getFirstFileName(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.hardWait(2000);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, audioFile,"Share");
		folderActionPage.enterMultipleInviteeName(driver, inviteeEmail,testDataObj.getUser2Email());
		folderActionPage.enterSharedNote(driver, sharedNoteMsg);
//		folderActionPage.clickOnDisableDownloadCheckBox(driver);
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
	//	myProfilePage.SelectProfileSubMenuValue(driver, "Logout");

		//Login From Invitee's Account and Approve File
		driverIncognito=folderActionPage.openNewIncognitoTab();
		driverIncognito.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driverIncognito, inviteeEmail, testDataObj.getInviteePassword());		
		commonPage.SelectSideBarMenu(driverIncognito, "Shared With Me");
		videoProofingPage.hardWait(1000);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driverIncognito, audioFile, "Preview");
		commonPage.switchWindows(driverIncognito, 1);	
		previewPage.clickOnDownloadBtn(driverIncognito);
		previewPage.clickOnApproveBtn(driverIncognito);
//		String actualMsg=videoProofingPage.getNotificationMsgOnPreviewWindow(driver);
//		softAssert.assertEquals(actualMsg,testDataObj.getExpectedFileApprovedMsg(),"Toast Msg is not Same As Expected");
		String actualUrl=driverIncognito.getCurrentUrl();
		softAssert.assertTrue(previewPage.IsCommentIconDisplayed(driverIncognito), "comment icon is not displayed");
		softAssert.assertTrue(previewPage.IsStickyNoteIconDisplayed(driverIncognito),"Sticky Note icon is not displayed");	
		softAssert.assertTrue(actualUrl.contains(testDataObj.getUrlForNonPaidUsers()),"App Url is not same as expected on Proofing Window");
		videoProofingPage.closeExtraTab(driverIncognito);
		videoProofingPage.switchWindows(driverIncognito, 0);
		myProfilePage.SelectProfileSubMenuValue(driverIncognito, "My Profile");
		String expUserName=commonPage.getProfileName(driverIncognito);
		myProfilePage.SelectProfileSubMenuValue(driverIncognito, "Logout");
		boolean isFileDownloaded=fileOperations.isFileExist("V1_"+actualFileName, downloadDataPath);
		System.out.println("Downloaded"+isFileDownloaded);
		softAssert.assertTrue(isFileDownloaded, "Downloaded Files Does not Exist in Specified Path");

		//Login From Invitee's Account and Reject File
		loginPage.loginIntoApp(driverIncognito,testDataObj.getUser2Email(),testDataObj.getUser2Pwd());
		commonPage.SelectSideBarMenu(driverIncognito, "Shared With Me");
		videoProofingPage.hardWait(3000);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driverIncognito, audioFile, "Preview");
		videoProofingPage.switchWindows(driverIncognito, 1);
		previewPage.clickOnRejectBtn(driverIncognito);
//		String actualFileRejectedMsg=previewPage.getNotificationMsgOnPreviewWindow(driver);
//		softAssert.assertEquals(actualFileRejectedMsg,testDataObj.getExpectedFileRejectedMsg(),"Toast Msg is not Same As Expected");
		softAssert.assertTrue(previewPage.IsCommentIconDisplayed(driverIncognito), "comment icon is not displayed");
		softAssert.assertTrue(previewPage.IsStickyNoteIconDisplayed(driverIncognito),"Sticky Note icon is not displayed");
		commonPage.closeExtraTab(driverIncognito);
		commonPage.switchWindows(driverIncognito, 0);
		myProfilePage.SelectProfileSubMenuValue(driverIncognito, "My Profile");
		String expinviteeUserName=commonPage.getProfileName(driverIncognito);
//		myProfilePage.SelectProfileSubMenuValue(driver, "Logout");
		videoProofingPage.closeCurrentWindow(driverIncognito);

		//login With Inviter's Account
	//	loginPage.loginIntoApp(driver, loginEmail, loginpassword);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		videoProofingPage.hardWait(2000);
		fileActionsPage.goToActivityTab(driver, actualFileName);
		ArrayList<String> expectedValue = new ArrayList<String>(Arrays.asList("rejected.","approved."));
		ArrayList<String> expectedData = new ArrayList<String>(Arrays.asList(expinviteeUserName+" "+rejectedActivityLogMsg,expUserName+" "+approvedActivityLogMsg));
		List<String> actualActivityLog=previewPage.getApproveRejectListFromActivityContainer(driver, expectedValue);
		softAssert.assertEquals(actualActivityLog, expectedData, "Activity Log Msgs are not Same as Expected");
		//Delete uploaded File
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver,audioFile, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		ReportListener.logToReport("Verified previewApprovedRejectedDownloadAudioFile() Tests");
		log.info("previewAudioFile() Test Completed");
	} */

	@Test(description="Verify that User is able to approved,rejected,download pdf file",priority=3)
	public void previewPdfFile() throws Exception {
		log.info("previewPdfFile() Test Started");
		softAssert = new SoftAssert();
		//Upload File and Share it With Other User
		videoProofingPage.closeIncognitoWindow(driverIncognito);
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,pdfFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,pdfFile);
		String actualFileName=fileActionsPage.getFirstFileName(driver);
		System.out.println("Downloaded File is"+actualFileName);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.hardWait(2000);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, pdfFile, "Share");
		folderActionPage.enterMultipleInviteeName(driver, inviteeEmail,testDataObj.getUser2Email());
		folderActionPage.enterSharedNote(driver, sharedNoteMsg);
//		folderActionPage.clickOnDisableDownloadCheckBox(driver);
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
	//	myProfilePage.SelectProfileSubMenuValue(driver, "Logout");

		//Login From Invitee's Account and Approve File
		driverIncognito=folderActionPage.openNewIncognitoTab();
		driverIncognito.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driverIncognito, inviteeEmail, testDataObj.getInviteePassword());		
		commonPage.SelectSideBarMenu(driverIncognito, "Shared With Me");
		videoProofingPage.hardWait(3000);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driverIncognito, pdfFile, "Preview");
		commonPage.switchWindows(driverIncognito, 1);	
		videoProofingPage.selectValueFromDownloadDropDown(driverIncognito, "File");
		videoProofingPage.clickOnApproveBtn(driverIncognito);
		videoProofingPage.clickOnYesBtn(driverIncognito);
		String actualMsg=videoProofingPage.getNotificationMsgOnPreviewWindow(driverIncognito);
		softAssert.assertEquals(actualMsg,testDataObj.getExpectedFileApprovedMsg(),"Toast Msg is not Same As Expected");
		String actualUrl=driverIncognito.getCurrentUrl();
		softAssert.assertTrue(videoProofingPage.IsLogoDisplayed(driverIncognito),"Logo is not displaying");
		softAssert.assertTrue(videoProofingPage.IsCommentIconDisplayed(driverIncognito), "comment icon is not displayed");
		softAssert.assertTrue(videoProofingPage.IsStickyNoteIconDisplayed(driverIncognito),"Sticky Note icon is not displayed");	
		softAssert.assertTrue(videoProofingPage.IsFreeHandToolDisplayed(driverIncognito),"Hand Tool icon is not displayed");
		softAssert.assertTrue(videoProofingPage.IsHighLightTextIconDisplayed(driverIncognito),"Highlight Tool icon is not displayed");
		softAssert.assertTrue(videoProofingPage.IsStrikeThruIconDisplayed(driverIncognito),"StrikeThrough Tool icon is not displayed");
		softAssert.assertTrue(videoProofingPage.IsScreenModeSliderDisplayed(driverIncognito),"Light Mode/Dark Mode Slider is not Displaying");
		softAssert.assertTrue(videoProofingPage.IsLanguageDropdownDisplayed(driverIncognito),"Language DropDown is not Displaying");
		softAssert.assertTrue(actualUrl.contains(testDataObj.getUrlForNonPaidUsers()),"App Url is not same as expected on Proofing Window");
		softAssert.assertEquals(videoProofingPage.getFileNameOnProofingWindow(driverIncognito), actualFileName,"File Name On Proofing Window is Not As Expected.");
		videoProofingPage.closeExtraTab(driverIncognito);
		videoProofingPage.switchWindows(driverIncognito, 0);
		myProfilePage.SelectProfileSubMenuValue(driverIncognito, "My Profile");
		String expUserName=commonPage.getProfileName(driverIncognito);
		myProfilePage.SelectProfileSubMenuValue(driverIncognito, "Logout");
		boolean isFileDownloaded=fileOperations.isFileExist(actualFileName, downloadDataPath);
		softAssert.assertTrue(isFileDownloaded, "Downloaded Files Does not Exist in Specified Path");

		//Login From Invitee's Account and Reject File
		loginPage.loginIntoApp(driverIncognito,testDataObj.getUser2Email(),testDataObj.getUser2Pwd());
		commonPage.SelectSideBarMenu(driverIncognito, "Shared With Me");
		videoProofingPage.hardWait(3000);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driverIncognito, pdfFile, "Preview");
		commonPage.switchWindows(driverIncognito, 1);
		videoProofingPage.clickOnReworkBtn(driverIncognito);
		videoProofingPage.clickOnYesBtn(driverIncognito);
		String actualFileRejectedMsg=videoProofingPage.getNotificationMsgOnPreviewWindow(driverIncognito);
		softAssert.assertEquals(actualFileRejectedMsg,testDataObj.getExpectedFileRejectedMsg(),"Toast Msg is not Same As Expected");
		softAssert.assertTrue(previewPage.IsCommentIconDisplayed(driverIncognito), "comment icon is not displayed");
		softAssert.assertTrue(previewPage.IsStickyNoteIconDisplayed(driverIncognito),"Sticky Note icon is not displayed");
		commonPage.closeExtraTab(driverIncognito);
		commonPage.switchWindows(driverIncognito, 0);
		myProfilePage.SelectProfileSubMenuValue(driverIncognito, "My Profile");
		String expinviteeUserName=commonPage.getProfileName(driverIncognito);
//		myProfilePage.SelectProfileSubMenuValue(driver, "Logout");
		videoProofingPage.closeCurrentWindow(driverIncognito);

		//login With Inviter's Account
	//	loginPage.loginIntoApp(driver, loginEmail, loginpassword);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.hardWait(2000);
		fileActionsPage.goToActivityTab(driver, actualFileName);
		ArrayList<String> expectedValue = new ArrayList<String>(Arrays.asList("rejected.","approved."));
		ArrayList<String> expectedData = new ArrayList<String>(Arrays.asList(expinviteeUserName+" "+rejectedActivityLogMsg,expUserName+" "+approvedActivityLogMsg));
		List<String> actualActivityLog=previewPage.getApproveRejectListFromActivityContainer(driver, expectedValue);
		softAssert.assertEquals(actualActivityLog, expectedData, "Activity Log Msgs are not Same as Expected");

		//Delete uploaded File
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver,pdfFile,"Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
//		ReportListener.logToReport("Verified previewApprovedRejectedDownloadPdfFile() Tests");
		log.info("previewPdfFile() Test Completed");
	}

	@Test(description="Verify that User is able to approved,rejected,download Animated Gif file",priority=4)
	public void previewAnimatedGifFile() throws Exception {
		log.info("previewAnimatedGifFile() Test Started");
		softAssert = new SoftAssert();
		String animatedGifFile=testDataObj.getAnimatedGifFile();
		
		videoProofingPage.closeIncognitoWindow(driverIncognito);
		videoProofingPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,animatedGifFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,animatedGifFile);
		String actualFileName=fileActionsPage.getFirstFileName(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.hardWait(2000);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, animatedGifFile, "Share");
		folderActionPage.enterMultipleInviteeName(driver, inviteeEmail,testDataObj.getUser2Email());
		folderActionPage.enterSharedNote(driver, sharedNoteMsg);
//		folderActionPage.clickOnDisableDownloadCheckBox(driver);
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
	//	myProfilePage.SelectProfileSubMenuValue(driver, "Logout");

		//Login From Invitee's Account and Approve File
		driverIncognito=folderActionPage.openNewIncognitoTab();
		driverIncognito.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driverIncognito, inviteeEmail, testDataObj.getInviteePassword());		
		commonPage.SelectSideBarMenu(driverIncognito, "Shared With Me");
		videoProofingPage.hardWait(3000);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driverIncognito, animatedGifFile, "Preview");
		videoProofingPage.switchWindows(driverIncognito, 1);	
		previewPage.selectValueFromDownloadDropDown1(driverIncognito, "File");
		previewPage.clickOnApproveBtn(driverIncognito);
		String actualMsg=previewPage.getNotificationMsgOnPreviewWindow(driverIncognito);
		softAssert.assertEquals(actualMsg,testDataObj.getExpectedFileApprovedMsg(),"Toast Msg is not Same As Expected");
		String actualUrl=driverIncognito.getCurrentUrl();
		softAssert.assertTrue(previewPage.IsCommentIconDisplayed(driverIncognito), "comment icon is not displayed");
		softAssert.assertTrue(previewPage.IsStickyNoteIconDisplayed(driverIncognito),"Sticky Note icon is not displayed");	
		softAssert.assertTrue(previewPage.IsReloadIconDisplayed(driverIncognito),"Reload icon is not displayed");	
		softAssert.assertTrue(previewPage.IsFullScreenIconDisplayed(driverIncognito),"Full Screen icon is not displayed");	
		softAssert.assertTrue(actualUrl.contains(testDataObj.getUrlForNonPaidUsers()),"App Url is not same as expected on Proofing Window");
		videoProofingPage.closeExtraTab(driverIncognito);
		videoProofingPage.switchWindows(driverIncognito, 0);
		myProfilePage.SelectProfileSubMenuValue(driverIncognito, "My Profile");
		String expUserName=commonPage.getProfileName(driverIncognito);
		myProfilePage.SelectProfileSubMenuValue(driverIncognito, "Logout");
		boolean isFileDownloaded=fileOperations.isFileExist("V1_"+actualFileName, downloadDataPath);
		System.out.println("Downloaded"+isFileDownloaded);
		softAssert.assertTrue(isFileDownloaded, "Downloaded Files Does not Exist in Specified Path");

		//Login From Invitee's Account and Reject File
		loginPage.loginIntoApp(driverIncognito,testDataObj.getUser2Email(),testDataObj.getUser2Pwd());
		commonPage.SelectSideBarMenu(driverIncognito, "Shared With Me");
		videoProofingPage.hardWait(3000);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driverIncognito, animatedGifFile, "Preview");
		videoProofingPage.switchWindows(driverIncognito, 1);
		previewPage.clickOnRejectBtn(driverIncognito);
		String actualFileRejectedMsg=previewPage.getNotificationMsgOnPreviewWindow(driverIncognito);
		softAssert.assertEquals(actualFileRejectedMsg,testDataObj.getExpectedFileRejectedMsg(),"Toast Msg is not Same As Expected");
		softAssert.assertTrue(previewPage.IsCommentIconDisplayed(driverIncognito), "comment icon is not displayed");
		softAssert.assertTrue(previewPage.IsStickyNoteIconDisplayed(driverIncognito),"Sticky Note icon is not displayed");
		videoProofingPage.closeExtraTab(driverIncognito);
		videoProofingPage.switchWindows(driverIncognito, 0);
		myProfilePage.SelectProfileSubMenuValue(driverIncognito, "My Profile");
		String expinviteeUserName=commonPage.getProfileName(driverIncognito);
//		myProfilePage.SelectProfileSubMenuValue(driverIncognito, "Logout");
		videoProofingPage.closeCurrentWindow(driverIncognito);

		//login With Inviter's Account
	//	loginPage.loginIntoApp(driver, loginEmail, loginpassword);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.hardWait(2000);
		String ApprovedFilesubject=expUserName+" "+testDataObj.getApproveFileDefaultMailSubject()+" "+actualFileName;
		String RejectedFileSubject=expinviteeUserName+" "+testDataObj.getRejectFileDefaultMailSubject()+" "+actualFileName;
				//Verify Mail Approved File Mail
				boolean status=readingEmails.isMailBodyContentDisplayed("qrprojecttest01@gmail.com","result1029", ApprovedFilesubject,actualFileName);
				softAssert.assertTrue(status,"Default Approve File Mail is not coming");
		fileActionsPage.goToActivityTab(driver, actualFileName);
		ArrayList<String> expectedValue = new ArrayList<String>(Arrays.asList("rejected.","approved."));
		ArrayList<String> expectedData = new ArrayList<String>(Arrays.asList(expinviteeUserName+" "+rejectedActivityLogMsg,expUserName+" "+approvedActivityLogMsg));
		List<String> actualActivityLog=previewPage.getApproveRejectListFromActivityContainer(driver, expectedValue);
		softAssert.assertEquals(actualActivityLog, expectedData, "Activity Log Msgs are not Same as Expected");
		//		//Verify Mail Reject File Mail
				boolean statusIs=readingEmails.isMailBodyContentDisplayed("qrprojecttest01@gmail.com","result1029",RejectedFileSubject,actualFileName);
				softAssert.assertTrue(statusIs,"Default Rejected File Mail is not coming");

		//Delete uploaded File
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver,animatedGifFile, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
//		ReportListener.logToReport("Verified previewApprovedRejectedDownloadAnimatedGifFile() Tests");
		log.info("previewAnimatedGifFile() Test Completed");
	}

	@Test(description="Verify that User is able to approved,rejected,download Video file",priority=5)
	public void previewVideoFile() throws Exception {
		log.info("previewVideoFile() Test Started");
		softAssert = new SoftAssert();
		String videoFile=testDataObj.getVideoFile();
	
		videoProofingPage.closeIncognitoWindow(driverIncognito);
		videoProofingPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,videoFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,videoFile);
		String actualFileName=fileActionsPage.getFirstFileName(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.hardWait(2000);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, videoFile, "Share");
		folderActionPage.enterMultipleInviteeName(driver, inviteeEmail,testDataObj.getUser2Email());
		folderActionPage.enterSharedNote(driver, sharedNoteMsg);
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);

		//Login From Invitee's Account and Approve File
		driverIncognito=folderActionPage.openNewIncognitoTab();
		driverIncognito.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driverIncognito, inviteeEmail, testDataObj.getInviteePassword());		
		commonPage.SelectSideBarMenu(driverIncognito, "Shared With Me");
		videoProofingPage.hardWait(3000);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driverIncognito, videoFile, "Preview");
		videoProofingPage.switchWindows(driverIncognito, 1);	
		videoProofingPage.selectValueFromDownloadDropDown(driverIncognito,"File");
		videoProofingPage.clickOnApproveBtn(driverIncognito);
		videoProofingPage.clickOnYesBtn(driverIncognito);
		String actualMsg=videoProofingPage.getNotificationMsgOnPreviewWindow(driverIncognito);
		softAssert.assertEquals(actualMsg,testDataObj.getExpectedFileApprovedMsg(),"Toast Msg is not Same As Expected");
		softAssert.assertTrue(videoProofingPage.IsLogoDisplayed(driverIncognito),"Logo is not displaying");
		softAssert.assertTrue(videoProofingPage.IsCommentIconDisplayed(driverIncognito), "comment icon is not displayed");
		softAssert.assertTrue(videoProofingPage.IsStickyNoteIconDisplayed(driverIncognito),"Sticky Note icon is not displayed");
		softAssert.assertTrue(videoProofingPage.IsFreeHandToolDisplayed(driverIncognito), "Free Hand Tool is not Displayed");
		softAssert.assertTrue(videoProofingPage.IsArrowIconDisplayed(driverIncognito),"Arrow Icon is not Displayed");
		softAssert.assertTrue(videoProofingPage.IsScreenModeSliderDisplayed(driverIncognito),"Light Mode/Dark Mode Slider is not Displaying");
		softAssert.assertTrue(videoProofingPage.IsLanguageDropdownDisplayed(driverIncognito),"Language DropDown is not Displaying");
		softAssert.assertEquals(videoProofingPage.getFileNameOnProofingWindow(driverIncognito), actualFileName,"File Name On Proofing Window is Not As Expected.");
		videoProofingPage.closeExtraTab(driverIncognito);
		videoProofingPage.switchWindows(driverIncognito, 0);
		myProfilePage.SelectProfileSubMenuValue(driverIncognito, "My Profile");
		String expUserName=commonPage.getProfileName(driverIncognito);
		myProfilePage.SelectProfileSubMenuValue(driverIncognito, "Logout");
		boolean isFileDownloaded=fileOperations.isFileExist(actualFileName, downloadDataPath);
		softAssert.assertTrue(isFileDownloaded, "Downloaded Files Does not Exist in Specified Path");		

		//Login From Invitee's Account and Reject File
		loginPage.loginIntoApp(driverIncognito,testDataObj.getUser2Email(),testDataObj.getUser2Pwd());
		commonPage.SelectSideBarMenu(driverIncognito, "Shared With Me");
		videoProofingPage.hardWait(3000);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driverIncognito, videoFile, "Preview");
		videoProofingPage.switchWindows(driverIncognito, 1);
		videoProofingPage.clickOnReworkBtn(driverIncognito);
		videoProofingPage.clickOnYesBtn(driverIncognito);
		String actualRejectedMsg=videoProofingPage.getNotificationMsgOnPreviewWindow(driverIncognito);
		softAssert.assertEquals(actualRejectedMsg,testDataObj.getExpectedFileRejectedMsg(),"Toast Msg is not Same As Expected");
		softAssert.assertTrue(videoProofingPage.IsCommentIconDisplayed(driverIncognito), "comment icon is not displayed");
		softAssert.assertTrue(videoProofingPage.IsStickyNoteIconDisplayed(driverIncognito),"Sticky Note icon is not displayed");
		softAssert.assertTrue(videoProofingPage.IsFreeHandToolDisplayed(driverIncognito), "Free Hand Tool is not Displayed");
		softAssert.assertTrue(videoProofingPage.IsArrowIconDisplayed(driverIncognito),"Arrow Icon is not Displayed");
		videoProofingPage.closeExtraTab(driverIncognito);
		videoProofingPage.switchWindows(driverIncognito, 0);
		myProfilePage.SelectProfileSubMenuValue(driverIncognito, "My Profile");
		String expinviteeUserName=commonPage.getProfileName(driverIncognito);
	//	myProfilePage.SelectProfileSubMenuValue(driverIncognito, "Logout");
		videoProofingPage.closeCurrentWindow(driverIncognito);

		//login With Inviter's Account
	//	loginPage.loginIntoApp(driver, loginEmail, loginpassword);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		videoProofingPage.hardWait(2000);
		String ApprovedFilesubject=expUserName+" "+testDataObj.getApproveFileDefaultMailSubject()+" "+actualFileName;
		String RejectedFileSubject=expinviteeUserName+" "+testDataObj.getRejectFileDefaultMailSubject()+" "+actualFileName;

		//Verify Mail Approved File Mail
				boolean status=readingEmails.isMailBodyContentDisplayed("qrprojecttest01@gmail.com","result1029", ApprovedFilesubject,actualFileName);
				softAssert.assertTrue(status,"Default Approve File Mail is not coming");

		fileActionsPage.goToActivityTab(driver, actualFileName);
		ArrayList<String> expectedValue = new ArrayList<String>(Arrays.asList("rejected.","approved."));
		ArrayList<String> expectedData = new ArrayList<String>(Arrays.asList(expinviteeUserName+" "+rejectedActivityLogMsg,expUserName+" "+approvedActivityLogMsg));
		List<String> actualActivityLog=previewPage.getApproveRejectListFromActivityContainer(driver, expectedValue);
		softAssert.assertEquals(actualActivityLog, expectedData, "Activity Log Msgs are not Same as Expected");

		//		//Verify Mail Reject File Mail
				boolean statusIs=readingEmails.isMailBodyContentDisplayed("qrprojecttest01@gmail.com","result1029",RejectedFileSubject,actualFileName);
				softAssert.assertTrue(statusIs,"Default Rejected File Mail is not coming");

		//Delete uploaded File
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver,videoFile, "Remove");
		commonPage.pageRefresh(driver);
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
//		ReportListener.logToReport("Verified previewApprovedRejectedDownloadVideoFile() Tests");
		log.info("previewVideoFile() Test Completed");
	}

	@Test(description="Verify that User is able to approved,rejected,download Html file",priority=6)
	public void previewHtmlFile() throws Exception {
		log.info("previewHtmlFile() Test Started");
		softAssert = new SoftAssert();
		String htmlFile=testDataObj.getZipFile();
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,htmlFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,htmlFile);
		String actualFileName=fileActionsPage.getFirstFileName(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		videoProofingPage.hardWait(2000);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, htmlFile, "Share");
		folderActionPage.enterMultipleInviteeName(driver, inviteeEmail,testDataObj.getUser2Email());
		folderActionPage.enterSharedNote(driver, sharedNoteMsg);
//		folderActionPage.clickOnDisableDownloadCheckBox(driver);
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
	//	myProfilePage.SelectProfileSubMenuValue(driver, "Logout");

		//Login From Invitee's Account and Approve File
		driverIncognito=folderActionPage.openNewIncognitoTab();
		driverIncognito.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driverIncognito, inviteeEmail, testDataObj.getInviteePassword());		
		commonPage.SelectSideBarMenu(driverIncognito, "Shared With Me");
		videoProofingPage.hardWait(3000);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driverIncognito, htmlFile, "Preview");
		videoProofingPage.switchWindows(driverIncognito, 1);	
		previewPage.selectValueFromDownloadDropDown1(driverIncognito,"File");
		previewPage.clickOnApproveBtn(driverIncognito);
		String actualMsg=previewPage.getNotificationMsgOnPreviewWindow(driverIncognito);
		softAssert.assertEquals(actualMsg,testDataObj.getExpectedFileApprovedMsg(),"Toast Msg is not Same As Expected");
		softAssert.assertTrue(previewPage.IsCommentIconDisplayed(driverIncognito), "comment icon is not displayed");
		softAssert.assertTrue(previewPage.IsStickyNoteIconDisplayed(driverIncognito),"Sticky Note icon is not displayed");	
		softAssert.assertTrue(previewPage.IsPortraitModeIconDisplayed(driverIncognito),"Portrait Mode icon is not displayed");
		softAssert.assertTrue(previewPage.IsLandScapeModeIconDisplayed(driverIncognito),"LandScape Mode icon is not displayed");	
		softAssert.assertTrue(previewPage.IsDesktopModeIconDisplayed(driverIncognito),"Desktop Mode icon is not displayed");
		softAssert.assertTrue(previewPage.IsReloadIconDisplayed(driverIncognito),"Reload icon is not displayed");			
		videoProofingPage.closeExtraTab(driverIncognito);
		videoProofingPage.switchWindows(driverIncognito, 0);
		myProfilePage.SelectProfileSubMenuValue(driverIncognito, "My Profile");
		String expUserName=commonPage.getProfileName(driverIncognito);
		myProfilePage.SelectProfileSubMenuValue(driverIncognito, "Logout");

		//Login From Invitee's Account and Reject File
		loginPage.loginIntoApp(driverIncognito,testDataObj.getUser2Email(),testDataObj.getUser2Pwd());
		commonPage.SelectSideBarMenu(driverIncognito, "Shared With Me");
		videoProofingPage.hardWait(3000);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driverIncognito, htmlFile, "Preview");
		videoProofingPage.switchWindows(driverIncognito, 1);
		previewPage.clickOnRejectBtn(driverIncognito);
		String actualFileRejectedMsg=previewPage.getNotificationMsgOnPreviewWindow(driverIncognito);
		softAssert.assertEquals(actualFileRejectedMsg,testDataObj.getExpectedFileRejectedMsg(),"Toast Msg is not Same As Expected");
		softAssert.assertTrue(previewPage.IsCommentIconDisplayed(driverIncognito), "comment icon is not displayed");
		softAssert.assertTrue(previewPage.IsStickyNoteIconDisplayed(driverIncognito),"Sticky Note icon is not displayed");
		videoProofingPage.closeExtraTab(driverIncognito);
		videoProofingPage.switchWindows(driverIncognito, 0);
		myProfilePage.SelectProfileSubMenuValue(driverIncognito, "My Profile");
		String expinviteeUserName=commonPage.getProfileName(driverIncognito);
		videoProofingPage.closeCurrentWindow(driverIncognito);

		//login With Inviter's Account
//		loginPage.loginIntoApp(driver, loginEmail, loginpassword);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.hardWait(2000);
		String ApprovedFilesubject=expUserName+" "+testDataObj.getApproveFileDefaultMailSubject()+" "+actualFileName;
		String RejectedFileSubject=expinviteeUserName+" "+testDataObj.getRejectFileDefaultMailSubject()+" "+actualFileName;

				//Verify Mail Approved File Mail
//		boolean status=readingEmails.isMailBodyContentDisplayed("qrprojecttest01@gmail.com", "result1029", ApprovedFilesubject,actualFileName);
//		softAssert.assertTrue(status,"Default Approve File Mail is not coming");
		
		fileActionsPage.goToActivityTab(driver, actualFileName);
		ArrayList<String> expectedValue = new ArrayList<String>(Arrays.asList("rejected.","approved."));
		ArrayList<String> expectedData = new ArrayList<String>(Arrays.asList(expinviteeUserName+" "+rejectedActivityLogMsg,expUserName+" "+approvedActivityLogMsg));
		List<String> actualActivityLog=previewPage.getApproveRejectListFromActivityContainer(driver, expectedValue);
		softAssert.assertEquals(actualActivityLog, expectedData, "Activity Log Msgs are not Same as Expected");

				//Verify Mail Reject File Mail
//		boolean statusIs=readingEmails.isMailBodyContentDisplayed("qrprojecttest01@gmail.com", "result1029",RejectedFileSubject,actualFileName);
//		softAssert.assertTrue(statusIs,"Default Rejected File Mail is not coming");

		//Delete uploaded File
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver,htmlFile, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
//		ReportListener.logToReport("Verified previewApprovedRejectedDownloadhtmlFile() Tests");
		log.info("previewHtmlFile() Test Completed");
	}



//	@AfterClass (alwaysRun = true)
	public void tearDown() 
	{
		this.driver.quit();
		this.driver = null;
	}
}
