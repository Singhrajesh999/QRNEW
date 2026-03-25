package tests.regression;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.mail.Session;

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
import pages.ForgotPasswordPage;
import pages.FileActionsPage;
import pages.LoginPage;
import pages.MyProfilePage;
import pages.TeamPage;
import pages.PreviewPage;
import pages.RecentPage;
import pages.StatusPage;
import pages.TemplatePage;
import pages.TrashSectionPage;
import pages.VideoProofingPage;
import pages.WorkSpacePage;
import testData.TestData;
import utils.FileOperations;
import utils.ReadingEmails;

public class TemplateTests {
	SoftAssert softAssert;
	Logger log=null;
	public RemoteWebDriver driver;
	public DriverFactory driverFactory;

	Constants constants = new Constants();
	FileOperations fileOperations = new FileOperations();
	TestData testDataObj= new TestData();
	CommonPage commonPage= new CommonPage();
	FolderActionPage folderActionPage=new FolderActionPage();
	TeamPage mailGroupPage= new TeamPage();
	FileActionsPage fileActionsPage= new FileActionsPage();
	ForgotPasswordPage forgotPasswordPage= new ForgotPasswordPage();
	VideoProofingPage videoProofingPage= new VideoProofingPage();

	TrashSectionPage trashSectionPage=new TrashSectionPage();
	RecentPage recentPage=new RecentPage();
	WorkSpacePage workSpacePage= new WorkSpacePage();
	PreviewPage previewPage= new PreviewPage();
	StatusPage statusPage=new StatusPage();
	LoginPage loginPage=new LoginPage();
	TemplatePage templatePage= new TemplatePage();
	MyProfilePage myProfilePage=new MyProfilePage();

	String loginEmail=testDataObj.getUserLoginEmail();
	String loginpassword=testDataObj.getLoginPassword();
	String inviterGmailid=testDataObj.getUserLoginEmail();
	String gmailPwd=testDataObj.getGmailPwd();


	int randInt=commonPage.generateRandomNumber(3);
	String folderName="Test Folder"+randInt;
	String pngFile=testDataObj.getPngFile();
	String pdfFile=testDataObj.getPdfFile();

	String url=testDataObj.getUrl();
	String applogo=testDataObj.getAppLogo();	
	String mailBodyAppUrl=testDataObj.getTempBodyAppUrlText();
	String mailBodyLogo=testDataObj.getTempBodyLogoText();
	String mailBodyNote=testDataObj.getTempBodyNoteText();
	String mailBodyShareBy=testDataObj.getTempBodyShareByText();
	String mailBodySiteName=testDataObj.getTempBodySiteNameText();
	String mailBodyUserName=testDataObj.getTempBodyUserNameText();
	String inviteeEmail=testDataObj.getInviteeEmail();

	//Bulk data file Path
	String fileAttachmentPath=System.getProperty("user.dir")+File.separator +"bulkData"+File.separator;
	String testDataFile = System.getProperty("user.dir")+ File.separator + "testdata" + File.separator;
	String srcFolder = System.getProperty("user.dir") + File.separator + "src/main/java"; 
	String testDataFolderName = "testData";
	String testDataPropertyFile = "testData.properties";
	String fileConfigPath = srcFolder + File.separator + testDataFolderName + File.separator + testDataPropertyFile;


	@BeforeClass(alwaysRun = true)
	public void loginIntoApp() throws Exception 
	{
		log = Logger.getLogger(TemplateTests.class);
		PropertyConfigurator.configure(constants.CONFIG_LOG4J_FILE_PATH);
		this.driverFactory = new DriverFactory();
		this.driver = DriverFactory.getDriver();
		DriverFactory.setDriverFactory(this.driverFactory);
		this.driver.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		log.info("URL is entered in browser");
		loginPage.loginIntoApp(driver, loginEmail, loginpassword);

	}

	@Test(description="Verify that user is able to create folder Share template or not",priority=1)
	public void CreateFolderShareTemplateAndVerifyMailData() throws Exception {
		log.info("CreateFolderShareTemplateAndVerifyMailData() Test Started");
		softAssert = new SoftAssert();	
		String sharedNoteMsg=testDataObj.getFolderSharedNoteMsg();
		String folderTemplate=testDataObj.getFolderTemplate();
		String templateName=testDataObj.getFolderTemplateName();
		String templateSubject=testDataObj.getFolderTemplateSubject();
		String folderOpenBtn=testDataObj.getTempFolderOpnBtn();
		String folderOpenLink=testDataObj.getTempBodyDocOpenLinkText();
		String mailBodyFolderName=testDataObj.getTempBodyFolderNameText();
		String mailBodyFolderBtn=testDataObj.getTempBodyFolderOpnBtnText();
		String mailBodyFolderOpenLink=testDataObj.getTempBodyFolerOpnLinkText();

		fileOperations.updateValueToPropertyFile(fileConfigPath, "companyName"," ");
		commonPage.WaitForLogo(driver);
		myProfilePage.SelectProfileSubMenuValue(driver, "My Profile");
		String SenderUserName=commonPage.getProfileName(driver);
		commonPage.SelectSideBarMenu(driver, "Mail Settings");
		templatePage.clickOnTemplateHeader(driver);

		//Create Template
		templatePage.clickNewTemplateBtn(driver);
		templatePage.SelectTemplateType(driver,folderTemplate);
		templatePage.enterTemplateName(driver, templateName);
		templatePage.enterTemplateSubject(driver, templateSubject);
		ArrayList<String> expectedValues = new ArrayList<String>(Arrays.asList(mailBodyFolderName,mailBodyFolderBtn,mailBodyFolderOpenLink,mailBodyLogo,mailBodyShareBy,mailBodySiteName,mailBodyUserName));	
		templatePage.clickOnTemplateBodyOptionList(driver, expectedValues);
		templatePage.clickOnSaveBtn(driver);
		//verify template Data
		ArrayList<String> headerValues = new ArrayList<String>(Arrays.asList("Name","Subject"));	
		List<String> actualData=commonPage.getTableData(driver,headerValues);
		ArrayList<String> expectedData = new ArrayList<String>(Arrays.asList(templateName,templateSubject));
		softAssert.assertEquals(actualData, expectedData,"Folder Template Data is not Same as Expected");

		//create Folder and Share it.
		String pageTitle=driver.getTitle();
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileOperations.updateValueToPropertyFile(fileConfigPath, "companyName",pageTitle);
		commonPage.SelectNewBtnMenuValue(driver, "Folder");
		commonPage.enterName(driver, folderName);
		folderActionPage.clickOnCreateBtn(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.rightClickOnParticularFolderAndSelectOption(driver, folderName, "Share");
		folderActionPage.enterInviteeName(driver, inviteeEmail);
		folderActionPage.clickOninvitePeopleHeading(driver);
		folderActionPage.enterSharedNote(driver, sharedNoteMsg);
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);

		//login with invitee Account and get user name
		RemoteWebDriver driverIncognito = templatePage.openNewIncognitoTab();	
		driverIncognito.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driverIncognito, inviteeEmail, testDataObj.getInviteePassword());
		myProfilePage.SelectProfileSubMenuValue(driverIncognito, "My Profile");
		String ReceiverUserName=commonPage.getProfileName(driverIncognito);
		templatePage.closeCurrentWindow(driverIncognito);

		// delete the template from user1
		commonPage.SelectSideBarMenu(driver, "Mail Settings");
		templatePage.clickOnTemplateHeader(driver);
		templatePage.clickDeleteAllExistingTemplate(driver);

		//Delete Folder
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.hardWait(2000);
		folderActionPage.deleteUploadedFolder(driver,folderName,"Remove");
//		trashSectionPage.emptyTrashSection(driver);

		String[] actualMailData=templatePage.getMailBody(driver, inviteeEmail, gmailPwd, templateSubject,folderName);
		System.out.println(actualMailData);
		String [] expectedMailData= {folderName,folderOpenBtn,folderOpenLink,applogo,SenderUserName,pageTitle,ReceiverUserName};
		System.out.println(expectedMailData);	
		for(int i=0;i<expectedMailData.length;i++) {
			softAssert.assertTrue(actualMailData[i].contains(expectedMailData[i]),expectedMailData[i]+" Data is not Same As Expected");
		}
		softAssert.assertAll();
//		ReportListener.logToReport("Verified CreateFolderShareTemplateAndVerifyMailData Tests");	
		log.info("CreateFolderShareTemplateAndVerifyMailData()Test Completed");
	}



	@Test(description="Verify that user is able to create file Share template or not",priority=2)
	public void CreateFileShareTemplateAndVerifyMailData() throws Exception {
		log.info("CreateFileShareTemplateAndVerifyMailData() Test Started");
		softAssert = new SoftAssert();	
		String fileSharedNote=testDataObj.getFileSharedNoteMsg();
		String fileTemplate=testDataObj.getFileTemplate();
		String fileTemplateName=testDataObj.getFileTemplateName();
		String fileTemplateSubject=testDataObj.getFileTemplateSubject();
	//	String filedefaultTemplateSubject = testDataObj.getFileSharedDefaultMailSubject();
		
		String tempFileOpenBtn=testDataObj.getTempBodyDocOpenBtnText();
		String mailBodyFileBtn=testDataObj.getTempBodyDocOpenLinkText();	
//		String mailBodyFileName=testDataObj.getTempBodyDocTitleText();
		String tempBodyDocOpenLink=testDataObj.getTempBodyDocOpenLinkText();
		String tempBodyDocTitle=testDataObj.getTempBodyDocTitleText();
		String tempBodyDocThumbnail=testDataObj.getTempBodyDocThumbnailText();
		String mailBodyFileThumbnailLink=testDataObj.getTempBodyDocOpenLinkText();
		String mailBodyDocOpenLink=testDataObj.getTempBodyDocOpenLinkText();

		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);	
		fileOperations.updateValueToPropertyFile(fileConfigPath, "companyName"," ");
		myProfilePage.SelectProfileSubMenuValue(driver, "My Profile");
		String SenderUserName=commonPage.getProfileName(driver);

		//Create Template
		commonPage.SelectSideBarMenu(driver, "Mail Settings");
		String pageTitle=driver.getTitle();
		templatePage.clickOnTemplateHeader(driver);
		templatePage.clickNewTemplateBtn(driver);
		fileOperations.updateValueToPropertyFile(fileConfigPath, "companyName",pageTitle);
		templatePage.SelectTemplateType(driver,fileTemplate);
		templatePage.enterTemplateName(driver, fileTemplateName);
		templatePage.enterTemplateSubject(driver, fileTemplateSubject);
		
		ArrayList<String> expectedValues = new ArrayList<String>(Arrays.asList(tempFileOpenBtn,tempBodyDocOpenLink,tempBodyDocTitle,tempBodyDocThumbnail,mailBodyLogo,mailBodyNote,mailBodyShareBy,mailBodySiteName,mailBodyUserName));	
		templatePage.clickOnTemplateBodyOptionList(driver, expectedValues);
		templatePage.clickOnSaveBtn(driver);

		
		//verify template Data
		ArrayList<String> headerValues = new ArrayList<String>(Arrays.asList("Name","Subject"));	
		List<String> actualData=commonPage.getTableData(driver,headerValues);
		ArrayList<String> expectedData = new ArrayList<String>(Arrays.asList(fileTemplateName,fileTemplateSubject));
		softAssert.assertEquals(actualData, expectedData,"File Template Data is not Same as Expected");

		//Upload File and Share it.
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,pdfFile);	
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,pdfFile);
		commonPage.hardWait(2000);
		String actualFileName=fileActionsPage.getFirstFileName(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");       
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, pdfFile, "Share");
		folderActionPage.enterInviteeName(driver, inviteeEmail);
		folderActionPage.clickOninvitePeopleHeading(driver);
		folderActionPage.enterSharedNote(driver, fileSharedNote);
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);

		//login with invitee Account and get user name
		RemoteWebDriver driverIncognito = templatePage.openNewIncognitoTab();	
		driverIncognito.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driverIncognito, inviteeEmail, testDataObj.getInviteePassword());
		myProfilePage.SelectProfileSubMenuValue(driverIncognito, "My Profile");
		String ReceiverUserName=commonPage.getProfileName(driverIncognito);
		myProfilePage.SelectProfileSubMenuValue(driverIncognito, "Logout");
		templatePage.closeCurrentWindow(driverIncognito);
		

		//login with user and delete the template		
		commonPage.SelectSideBarMenu(driver, "Mail Settings");
		templatePage.clickOnTemplateHeader(driver);
		templatePage.clickDeleteAllExistingTemplate(driver);
		
		//Delete Uploaded File.		
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.hardWait(3000);
		fileActionsPage.deleteUploadedFile(driver,pdfFile,"Remove");
//		trashSectionPage.emptyTrashSection(driver);


		String[] actualMailData=templatePage.getMailBody(driver, inviteeEmail, gmailPwd, fileTemplateSubject,actualFileName);
		String [] expectedMailData= {mailBodyFileBtn,mailBodyDocOpenLink,actualFileName,mailBodyFileThumbnailLink,applogo,fileSharedNote,SenderUserName,pageTitle,ReceiverUserName};
		for(int i=0;i<expectedMailData.length;i++) {
		softAssert.assertTrue(actualMailData[i].contains(expectedMailData[i]),expectedMailData[i]+" Data is not Same As Expected" +actualMailData[i]);
		}

		softAssert.assertAll();
//		ReportListener.logToReport("Verified CreateFileShareTemplateAndVerifyMailData Tests");	
		log.info("CreateFileShareTemplateAndVerifyMailData()Test Completed");
	}

	@Test(description="Verify that user is able to create workspace Share template or not",priority=3)
	public void CreateWorkSpaceTemplateAndVerifyMailData() throws Exception {
		log.info("CreateWorkSpaceTemplateAndVerifyMailData() Test Started");
		softAssert = new SoftAssert();	
		String workSpaceName="Test WorkSpace"+randInt;
		String workSpaceSharedNote=testDataObj.getWorkSpaceSharedNoteMsg();
		String workSpaceTemplate=testDataObj.getWorkSpaceShareTemplate();
		String workSpaceTemplateName=testDataObj.getWorkSpaceTemplateName();
		String workSpaceTemplateSubject=testDataObj.getWorkSpaceTemplateSubject();
		String mailBodyWorkSpaceName=testDataObj.getTempBodyWorkSpaceNameText();
		testDataObj.getTempBodyWorkSpaceOpnBtnText();
		testDataObj.getTempWorkSpaceOpnBtn();
		fileOperations.updateValueToPropertyFile(fileConfigPath, "companyName"," ");
		//		commonPage.pageRefresh(driver);
		//		commonPage.WaitForLogo(driver);
		//		myProfilePage.SelectProfileSubMenuValue(driver, "Mail Settings");
		myProfilePage.SelectProfileSubMenuValue(driver, "My Profile");
		String SenderUserName=commonPage.getProfileName(driver);
		String pageTitle=driver.getTitle();


		//Create Template
		commonPage.SelectSideBarMenu(driver, "Mail Settings");
		templatePage.clickOnTemplateHeader(driver);
		templatePage.clickNewTemplateBtn(driver);
		fileOperations.updateValueToPropertyFile(fileConfigPath, "companyName",pageTitle);
		templatePage.SelectTemplateType(driver,workSpaceTemplate);
		templatePage.enterTemplateName(driver, workSpaceTemplateName);
		templatePage.enterTemplateSubject(driver, workSpaceTemplateSubject);
		ArrayList<String> expectedValues = new ArrayList<String>(Arrays.asList(mailBodyLogo,mailBodyShareBy,mailBodySiteName,mailBodyUserName,mailBodyWorkSpaceName));	
		templatePage.clickOnTemplateBodyOptionList(driver, expectedValues);
		templatePage.clickOnSaveBtn(driver);
		commonPage.pageRefresh(driver);
		commonPage.hardWait(2000);
		commonPage.SelectSideBarMenu(driver, "Mail Templates");

		//verify template Data
		ArrayList<String> headerValues = new ArrayList<String>(Arrays.asList("Name","Subject"));	
		List<String> actualData=commonPage.getTableData(driver,headerValues);
		ArrayList<String> expectedData = new ArrayList<String>(Arrays.asList(workSpaceTemplateName,workSpaceTemplateSubject));
		softAssert.assertEquals(actualData, expectedData,"WorkSpace Template Data is not Same as Expected");

		//Upload File and Share it.
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Workspace");
		commonPage.enterName(driver, workSpaceName);
		folderActionPage.clickOnCreateBtn(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");       
		workSpacePage.rightClickOnParticularWorkSpaceAndSelectOption(driver, workSpaceName, "Share");
		folderActionPage.enterInviteeName(driver, inviteeEmail);
		folderActionPage.clickOninvitePeopleHeading(driver);
		folderActionPage.enterSharedNote(driver, workSpaceSharedNote);
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
		myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");

		//login with invitee Account and get user name
		RemoteWebDriver driverIncognito = templatePage.openNewIncognitoTab();
		driverIncognito.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driverIncognito, inviteeEmail, testDataObj.getInviteePassword());
		myProfilePage.SelectProfileSubMenuValue(driverIncognito, "My Profile");
		String ReceiverUserName=commonPage.getProfileName(driverIncognito);
		myProfilePage.SelectProfileSubMenuValue(driverIncognito, "Logout");
		templatePage.closeCurrentWindow(driverIncognito);

		commonPage.SelectSideBarMenu(driver, "My Documents");
		workSpacePage.deleteUploadedWorkSpace(driver,workSpaceName,"Remove");
//		trashSectionPage.emptyTrashSection(driver);

		String[] actualMailData=templatePage.getMailBody(driver, inviteeEmail, gmailPwd, workSpaceTemplateSubject,workSpaceName);
		String [] expectedMailData= {applogo,SenderUserName,pageTitle,ReceiverUserName,workSpaceName};
		for(int i=0;i<expectedMailData.length;i++) {
			softAssert.assertTrue(actualMailData[i].contains(expectedMailData[i]),expectedMailData[i]+" Data is not Same As Expected");
		}

		softAssert.assertAll();
//		ReportListener.logToReport("Verified CreateWorkSpaceTemplateAndVerifyMailData Tests");	
		log.info("CreateWorkSpaceTemplateAndVerifyMailData()Test Completed");
	}



	@Test(description="Verify That User is able to edit & delete template or not",priority=4)
	public void EditAndDeleteTemplate() {
		log.info("EditAndDeleteTemplate() Test Started");
		softAssert = new SoftAssert();	
		String fileTemplate=testDataObj.getFileTemplate();
		String fileTemplateName=testDataObj.getFileTemplateName();
		String fileTemplateSubject=testDataObj.getFileTemplateSubject();
		String newfileTemplateName="Automation"+" "+testDataObj.getFileTemplateName();
		String newfileTemplateSubject="Automation"+" "+testDataObj.getFileTemplateSubject();

		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "Mail Settings");
		templatePage.clickOnTemplateHeader(driver);
		templatePage.clickNewTemplateBtn(driver);
		//Verify Dialogue Container
		String actualHeading=commonPage.getDialogueContainerHeading(driver);
		softAssert.assertEquals(actualHeading,"Add Template","Dialouge Container Heading is Not Same As Expected");
		templatePage.SelectTemplateType(driver,fileTemplate);
		templatePage.enterTemplateName(driver, fileTemplateName);
		templatePage.enterTemplateSubject(driver, fileTemplateSubject);
		ArrayList<String> expectedValues = new ArrayList<String>(Arrays.asList(mailBodySiteName,mailBodyUserName));	
		templatePage.clickOnTemplateBodyOptionList(driver, expectedValues);
		templatePage.clickOnSaveBtn(driver);
		String actualTemplateAddedMsg=commonPage.getFlashMsg(driver);
		String expectedTemplateAddedMsg=testDataObj.getExpectedTempCreateMsg();
		softAssert.assertEquals(actualTemplateAddedMsg, expectedTemplateAddedMsg, "Template Created Succesfully Msg is not Same As Expected");
		commonPage.pageRefresh(driver);
		commonPage.hardWait(2000);
		commonPage.SelectSideBarMenu(driver, "Mail Settings");
		templatePage.clickOnTemplateHeader(driver);
		templatePage.clickEditIcon(driver, fileTemplateName);
		templatePage.enterTemplateName(driver, newfileTemplateName);
		templatePage.enterTemplateSubject(driver, newfileTemplateSubject);
		templatePage.clickOnSaveBtn(driver);

		//verify successfull Msg
		String actualSuccessfullMsg=commonPage.getFlashMsg(driver);
		softAssert.assertEquals(actualSuccessfullMsg,testDataObj.getExpectedTempEditMsg(), "Template Edit Succesfully Msg is not Same As Expected");

		//verify template Data
		ArrayList<String> headerValues = new ArrayList<String>(Arrays.asList("Name","Subject"));	
		List<String> actualData=commonPage.getTableData(driver,headerValues);
		ArrayList<String> expectedData = new ArrayList<String>(Arrays.asList(newfileTemplateName,newfileTemplateSubject));
		softAssert.assertEquals(actualData, expectedData,"Edit Template Data is not Same as Expected");
		
		//Delete Template
		templatePage.clickOnTemplateHeader(driver);
		templatePage.clickDeleteAllExistingTemplate(driver);
		folderActionPage.clickOnOKBtn(driver);
		//verify successfull Msg
		String actualMsg=commonPage.getToastMsg(driver);
		softAssert.assertEquals(actualMsg,testDataObj.getExpectedTempDeleteMsg(), "Template Delete Succesfully Msg is not Same As Expected");
		commonPage.pageRefresh(driver);
		commonPage.hardWait(2000);	
	
		//Verify Template Is deleted Or not
		List<String> allTemplateNames = templatePage.getAllTemplateNames(driver);
		softAssert.assertFalse(allTemplateNames.contains(newfileTemplateName),"Template is not Deleted");	
		softAssert.assertAll();
//		ReportListener.logToReport("Verified EditAndDeleteTemplate Tests");	
		log.info("EditAndDeleteTemplate()Test Completed");
	}


	@Test(description="Verify That User is not able to create already created template",priority=5)
	public void CreateAlreadyCreatedTemplate() {
		log.info("CreateAlreadyCreatedTemplate() Test Started");
		softAssert = new SoftAssert();	
		String fileTemplate=testDataObj.getFileTemplate();
		String newfileTemplateName="Automation"+" "+testDataObj.getFileTemplateName();
		String newfileTemplateSubject="Automation"+" "+testDataObj.getFileTemplateSubject();

		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "Mail Settings");
		templatePage.clickOnTemplateHeader(driver);
		templatePage.clickTemplateNewBtn(driver);
		templatePage.SelectTemplateType(driver,fileTemplate);
		templatePage.enterTemplateName(driver, newfileTemplateName);
		templatePage.enterTemplateSubject(driver, newfileTemplateSubject);
		ArrayList<String> expectedValues = new ArrayList<String>(Arrays.asList(mailBodySiteName,mailBodyUserName));	
		templatePage.clickOnTemplateBodyOptionList(driver, expectedValues);
		templatePage.clickOnSaveBtn(driver);
		templatePage.clickOnCancelBtn(driver);
		templatePage.clickTemplateNewBtn(driver);
		templatePage.SelectTemplateType(driver,fileTemplate);
		templatePage.enterTemplateName(driver, newfileTemplateName);
		templatePage.enterTemplateSubject(driver, newfileTemplateSubject);
		templatePage.clickOnTemplateBodyOptionList(driver, expectedValues);
		templatePage.clickOnSaveBtn(driver);
		//Verify Alert Msg
		String actualErrorMsg=loginPage.getAlertErrorMsg(driver);
		String expectedErrorMsg=testDataObj.getExpectedTempAlreadyCreatedMsg();
		softAssert.assertEquals(actualErrorMsg, expectedErrorMsg, "Template Already Created is not same as Expected");
		statusPage.clickOnCancelBtn(driver);
		softAssert.assertAll();
//		ReportListener.logToReport("Verified CreateAlreadyCreatedTemplate Tests");	
		log.info("CreateAlreadyCreatedTemplate()Test Completed");
	}


	@Test(description="verify that user is able to create comment notification Template or not",priority=7)
	public void CreateCommentNoticationTemplate() {
		log.info("CreateCommentNoticationTemplate() Test Started");
		softAssert = new SoftAssert();	
		String commentNotificationTemplate=testDataObj.getCommentNotificationsTemplate();
		String commentNotificationTemplateName=testDataObj.getCommentNotificationTemplateName();
		String commentNotificationTemplateSubject=testDataObj.getCommentNotificationTemplateSubject();
		String mailBodyComment=testDataObj.getTempBodyCommentText();
		String mailBodyFileBtn=testDataObj.getTempBodyDocOpenBtnText();	
		String mailBodyFileName=testDataObj.getTempBodyDocTitleText();

		//Create Template
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "Mail Settings");
		templatePage.clickOnTemplateHeader(driver);
		templatePage.clickNewTemplateBtn(driver);

		//Verify Dialogue Container
		String actualHeading=commonPage.getDialogueContainerHeading(driver);
		softAssert.assertEquals(actualHeading,"Add Template","Dialouge Container Heading is Not Same As Expected");

		templatePage.SelectTemplateType(driver,commentNotificationTemplate);
		templatePage.enterTemplateName(driver, commentNotificationTemplateName);
		templatePage.enterTemplateSubject(driver, commentNotificationTemplateSubject);
		ArrayList<String> expectedValues = new ArrayList<String>(Arrays.asList(mailBodyComment,mailBodyFileBtn,mailBodyFileName,mailBodyLogo,mailBodySiteName,mailBodyUserName));	
		templatePage.clickOnTemplateBodyOptionList(driver, expectedValues);
		templatePage.clickOnSaveBtn(driver);
		commonPage.pageRefresh(driver);
		commonPage.hardWait(2000);


		//verify template Data
		ArrayList<String> headerValues = new ArrayList<String>(Arrays.asList("Name","Subject"));	
		List<String> actualData=commonPage.getTableData(driver,headerValues);
		ArrayList<String> expectedData = new ArrayList<String>(Arrays.asList(commentNotificationTemplateName,commentNotificationTemplateSubject));
		softAssert.assertEquals(actualData, expectedData,"Comment Notification Template Data is not Same as Expected");

		//Delete Template
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "Mail Settings");
		templatePage.clickOnTemplateHeader(driver);
		templatePage.clickDeleteIcon(driver, commentNotificationTemplateName);
		folderActionPage.clickOnOKBtn(driver);

		softAssert.assertAll();
//		ReportListener.logToReport("Verified CreateCommentNoticationTemplate Tests");	
		log.info("CreateCommentNoticationTemplate()Test Completed");
	}

	@Test(description="verify that user is able to create revision notification Template or not",priority=6)
	public void CreateRevisionNoticationTemplate() {
		log.info("CreateRevisionNoticationTemplate() Test Started");
		softAssert = new SoftAssert();	
		String revisionNotificationTemplate=testDataObj.getRevisionNotificationTemplate();
		String revisionNotificationTemplateName=testDataObj.getRevisionNotificationTemplateName();
		String revisionNotificationTemplateSubject=testDataObj.getRevisionNotificationTemplateSubject();
//		String mailBodyFileBtn=testDataObj.getTempBodyDocOpenBtnText();	
//		String mailBodyFileName=testDataObj.getTempBodyDocTitleText();
		String tempFileOpenBtn=testDataObj.getTempBodyDocOpenBtnText();;
		String tempBodyDocOpenLink=testDataObj.getTempBodyDocOpenLinkText();
		String tempBodyDocTitle=testDataObj.getTempBodyDocTitleText();
		String tempBodyDocThumbnail=testDataObj.getTempBodyDocOpenLinkText();

		//Create Template
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "Mail Settings");
		templatePage.clickOnTemplateHeader(driver);
		templatePage.clickNewTemplateBtn(driver);
		templatePage.SelectTemplateType(driver,revisionNotificationTemplate);
		templatePage.enterTemplateName(driver, revisionNotificationTemplateName);
		templatePage.enterTemplateSubject(driver, revisionNotificationTemplateSubject);
		
		ArrayList<String> expectedValues = new ArrayList<String>(Arrays.asList(tempFileOpenBtn,tempBodyDocOpenLink,tempBodyDocTitle,tempBodyDocThumbnail,mailBodyLogo,mailBodyNote,mailBodyShareBy,mailBodySiteName,mailBodyUserName));	
		templatePage.clickOnTemplateBodyOptionList(driver, expectedValues);
		templatePage.clickOnSaveBtn(driver);

		commonPage.hardWait(2000);
		commonPage.SelectSideBarMenu(driver, "Mail Templates");
		//verify template Data
		ArrayList<String> headerValues = new ArrayList<String>(Arrays.asList("Name","Subject"));	
		List<String> actualData=commonPage.getTableData(driver,headerValues);
		ArrayList<String> expectedData = new ArrayList<String>(Arrays.asList(revisionNotificationTemplateName,revisionNotificationTemplateSubject));
		softAssert.assertEquals(actualData, expectedData,"Revision Notification Template Data is not Same as Expected");

		//Delete Template
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "Mail Templates");
		templatePage.clickDeleteIcon(driver, revisionNotificationTemplateName);
		folderActionPage.clickOnOKBtn(driver);
		softAssert.assertAll();
//		ReportListener.logToReport("Verified CreateRevisionNoticationTemplate Tests");	
		log.info("CreateRevisionNoticationTemplate()Test Completed");
	}

	@Test(description="Verify that user is able to create file Share template or not",priority=7)
	public void CreateApproveRejectTemplateAndVerifyMailData() throws Exception {
		log.info("CreateApproveRejectTemplateAndVerifyMailData() Test Started");
		softAssert = new SoftAssert();	
		String fileSharedNote=testDataObj.getFileSharedNoteMsg();
		String fileOpenBtn=testDataObj.getAcceptRejectTemplateLoginBtn();
		String statusName=testDataObj.getTempFileStatus();
		String acceptRejectTemplate=testDataObj.getAcceptAndRejectTemplate();
		String acceptRejectTemplateName=testDataObj.getAcceptRejectTemplateName();
		String acceptRejectTemplateSubject=testDataObj.getAcceptRejectTemplateSubject();
		String mailBodyFileBtn=testDataObj.getTempBodyDocOpenBtnText();	
		String mailBodyFileName=testDataObj.getTempBodyDocTitleText();
		String mailBodyStatus=testDataObj.getTempBodyStatusText();

		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		fileOperations.updateValueToPropertyFile(fileConfigPath, "companyName"," ");
		myProfilePage.SelectProfileSubMenuValue(driver, "My Profile");
		commonPage.SelectSideBarMenu(driver, "Mail Settings");
		templatePage.clickOnTemplateHeader(driver);
		templatePage.clickNewTemplateBtn(driver);
		String pageTitle=driver.getTitle();
		templatePage.SelectTemplateType(driver,acceptRejectTemplate);
		templatePage.enterTemplateName(driver, acceptRejectTemplateName);
		fileOperations.updateValueToPropertyFile(fileConfigPath, "companyName",pageTitle);
		templatePage.enterTemplateSubject(driver, acceptRejectTemplateSubject);
		ArrayList<String> expectedValues = new ArrayList<String>(Arrays.asList(mailBodyFileBtn,mailBodyFileName,mailBodyLogo,mailBodyStatus,mailBodySiteName,mailBodyUserName));	
		templatePage.clickOnTemplateBodyOptionList(driver, expectedValues);
		templatePage.clickOnSaveBtn(driver);
		commonPage.pageRefresh(driver);
		commonPage.hardWait(2000);
		commonPage.SelectSideBarMenu(driver, "Mail Templates");

		//verify template Data
		ArrayList<String> headerValues = new ArrayList<String>(Arrays.asList("Name","Subject"));	
		List<String> actualData=commonPage.getTableData(driver,headerValues);
		ArrayList<String> expectedData = new ArrayList<String>(Arrays.asList(acceptRejectTemplateName,acceptRejectTemplateSubject));
		softAssert.assertEquals(actualData, expectedData,"Accept/Reject Template Data is not Same as Expected");

		//Upload File and Share it.
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,pngFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,pngFile);
		commonPage.SelectSideBarMenu(driver, "My Documents"); 
		commonPage.hardWait(2000);
		String actualFileName=fileActionsPage.getFirstFileName(driver);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, pngFile, "Share");
		folderActionPage.enterInviteeName(driver, inviteeEmail);
		folderActionPage.clickOninvitePeopleHeading(driver);
		folderActionPage.enterSharedNote(driver, fileSharedNote);
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
		myProfilePage.SelectProfileSubMenuValue(driver, "Logout");

		//login with invitee Account and get user name
		RemoteWebDriver driverIncognito = templatePage.openNewIncognitoTab();
		driverIncognito.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driverIncognito, inviteeEmail, testDataObj.getInviteePassword());
		myProfilePage.SelectProfileSubMenuValue(driverIncognito, "My Profile");
		String ReceiverUserName=commonPage.getProfileName(driverIncognito);
		commonPage.SelectSideBarMenu(driverIncognito, "Shared With Me");
		commonPage.hardWait(2000);
		commonPage.pageRefresh(driverIncognito);
		commonPage.hardWait(2000);
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driverIncognito, pngFile, "Preview");
		commonPage.switchWindows(driverIncognito, 1);
		videoProofingPage.clickOnApproveBtn(driverIncognito);
		videoProofingPage.clickOnYesBtn(driverIncognito);
		commonPage.closeExtraTab(driverIncognito);
		commonPage.switchWindows(driverIncognito, 0);
		myProfilePage.SelectProfileSubMenuValue(driverIncognito, "Logout");
		templatePage.closeCurrentWindow(driverIncognito);
		

		//verify Mail Data
		String[] actualMailData=templatePage.getMailBody(driver,inviterGmailid,"qr@123456789", acceptRejectTemplateSubject,actualFileName);
		String [] expectedMailData= {fileOpenBtn,actualFileName,applogo,statusName,pageTitle,ReceiverUserName};
		for(int i=0;i<expectedMailData.length;i++) {
			softAssert.assertTrue(actualMailData[i].contains(expectedMailData[i]),expectedMailData[i]+" Data is not Same As Expected");
		}

		loginPage.loginIntoApp(driver, loginEmail,loginpassword);
		commonPage.SelectSideBarMenu(driver, "Mail Settings");
		templatePage.clickOnTemplateHeader(driver);
		templatePage.clickDeleteIcon(driver, acceptRejectTemplateName);
		folderActionPage.clickOnOKBtn(driver);

		//Delete Uploaded File.
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver,pngFile, "Remove");
		commonPage.pageRefresh(driver);
//		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
//		ReportListener.logToReport("Verified CreateApproveRejectTemplateAndVerifyMailData Tests");	
		log.info("CreateApproveRejectTemplateAndVerifyMailData()Test Completed");
	}

//	@Test(description="Verify Reset Pwd Mail Data",priority=8)
	public void createResetPwdMailAndVerifyMailData() throws Exception {
		log.info("createResetPwdMailAndVerifyMailData() Test Started");
		softAssert = new SoftAssert();	
		String resetPwdTemplate=testDataObj.getResetPwdNotificationTemplate();
		String resetPwdTemplateName=testDataObj.getResetPwdNotificationTemplateName();
		String resetPwdTemplateSubject=testDataObj.getResetPwdNotificationTemplateSubject();
		String mailBodyResetPwdBtn=testDataObj.getTempBodyResetPwdBtnText();
		String mailBodyResetPwdLink=testDataObj.getTempBodyResetPwdLinkText();
		String expMailBodyResetPwdBtnTxt=testDataObj.getExpectedResetPwdBtnText();
		String expMailBodyResetPwdLinkTxt=testDataObj.getExpectedResetPwdLink();

		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		fileOperations.updateValueToPropertyFile(fileConfigPath, "companyName"," ");
		myProfilePage.SelectProfileSubMenuValue(driver, "My Profile");
		String SenderUserName=commonPage.getProfileName(driver);

		commonPage.SelectSideBarMenu(driver, "Mail Settings");
		templatePage.clickOnTemplateHeader(driver);
		templatePage.clickNewTemplateBtn(driver);
		String pageTitle=driver.getTitle();
		templatePage.SelectTemplateType(driver,resetPwdTemplate);
		templatePage.enterTemplateName(driver, resetPwdTemplateName);
		fileOperations.updateValueToPropertyFile(fileConfigPath, "companyName",pageTitle);
		templatePage.enterTemplateSubject(driver, resetPwdTemplateSubject);
		ArrayList<String> expectedValues = new ArrayList<String>(Arrays.asList(mailBodyLogo,mailBodyResetPwdBtn,mailBodyResetPwdLink,mailBodySiteName,mailBodyUserName));	
		templatePage.clickOnTemplateBodyOptionList(driver, expectedValues);
		templatePage.clickOnSaveBtn(driver);
		commonPage.pageRefresh(driver);
		commonPage.hardWait(2000);
		commonPage.SelectSideBarMenu(driver, "Mail Templates");

		//verify template Data
		ArrayList<String> headerValues = new ArrayList<String>(Arrays.asList("Name","Subject"));	
		List<String> actualData=commonPage.getTableData(driver,headerValues);
		ArrayList<String> expectedData = new ArrayList<String>(Arrays.asList(resetPwdTemplateName,resetPwdTemplateSubject));
		softAssert.assertEquals(actualData, expectedData,"Reset Pwd Template Data is not Same as Expected");
		myProfilePage.SelectProfileSubMenuValue(driver, "Logout");
		forgotPasswordPage.clickOnForgotPwdLink(driver);
		forgotPasswordPage.enterEmail(driver,loginEmail);
		forgotPasswordPage.clickOnSendBtn(driver);
		forgotPasswordPage.clickOnBackToLoginBtn(driver);

		//verify Mail Data
	String[] actualMailData=templatePage.getMailBody(driver,"projectqr99@gmail.com","qr@123456789",resetPwdTemplateSubject,SenderUserName);
		String [] expectedMailData={"logo.png",expMailBodyResetPwdBtnTxt,expMailBodyResetPwdLinkTxt,pageTitle,SenderUserName};
		for(int i=0;i<expectedMailData.length;i++) {
			softAssert.assertTrue(actualMailData[i].contains(expectedMailData[i]),expectedMailData[i]+" Data is not Same As Expected");
		}
		softAssert.assertAll();
		ReportListener.logToReport("Verified createResetPwdMailAndVerifyMailData Tests");	
		log.info("createResetPwdMailAndVerifyMailData()Test Completed");
	}


	@AfterClass (alwaysRun = true)
	public void tearDown() 
	{
		this.driver.quit();
		this.driver = null;
	}
}
