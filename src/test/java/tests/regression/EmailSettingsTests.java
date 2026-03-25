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

import bsh.ParseException;
import constants.Constants;
import init.DriverFactory;
import listener.ReportListener;
import pages.CommonPage;
import pages.FolderActionPage;
import pages.EmailSettingsPage;
import pages.FileActionsPage;
import pages.LoginPage;
import pages.RecentPage;
import pages.TemplatePage;
import pages.TrashSectionPage;
import pages.WorkSpacePage;
import testData.TestData;
import utils.FileOperations;
import utils.GenericMethods;
import utils.ReadingEmails;

public class EmailSettingsTests {
	SoftAssert softAssert;
	Logger log=null;
	public RemoteWebDriver driver;
	public DriverFactory driverFactory;

	Constants constants = new Constants();
	FileOperations fileOperations = new FileOperations();
	TestData testDataObj= new TestData();
	CommonPage commonPage= new CommonPage();
	TrashSectionPage trashSectionPage=new TrashSectionPage();
	FolderActionPage folderActionPage=new FolderActionPage();
	RecentPage recentPage=new RecentPage();
	EmailSettingsPage emailSettingsPage= new EmailSettingsPage();
	TemplatePage templatePage= new TemplatePage();
	WorkSpacePage workSpacePage= new WorkSpacePage();
	FileActionsPage fileActionsPage= new FileActionsPage();
	ReadingEmails readingEmails=new ReadingEmails();
	LoginPage loginPage=new LoginPage();


	int randInt=commonPage.generateRndmInt(driver);
	String groupName=testDataObj.getGroupName();
	String groupDescription=testDataObj.getGroupDescription();
	String user1=testDataObj.getInviteeEmail();
	String user2=testDataObj.getUser2Email();

	String loginEmail=testDataObj.getUserLoginEmail();
	String loginpassword=testDataObj.getLoginPassword();
	String companyName=testDataObj.getCompanyName();
	String folderName="TestFolder"+randInt;
	String sharedNoteMsg=testDataObj.getFolderSharedNoteMsg();
	String inviteeEmail=testDataObj.getInviteeEmail();
	String gmailLogin=testDataObj.getGmailId();
	String gmailPassword=testDataObj.getGmailPwd();
	String url=testDataObj.getUrl();
	String applogo=testDataObj.getAppLogo();	
	String mailBodyAppUrl=testDataObj.getTempBodyAppUrlText();
	String mailBodyLogo=testDataObj.getTempBodyLogoText();
	String mailBodyNote=testDataObj.getTempBodyNoteText();
	String mailBodyShareBy=testDataObj.getTempBodyShareByText();
	String mailBodySiteName=testDataObj.getTempBodySiteNameText();
	String mailBodyUserName=testDataObj.getTempBodyUserNameText();
	String smtpHost=testDataObj.getSmtpHostName();
	String smtpUser=testDataObj.getSmtpUserName();
	String smtpPwd=testDataObj.getSmtpPwd();
	String smtpPortNo=testDataObj.getSmtpPortNo();
	String smtpSSlProrocol=testDataObj.getSmtpSSlProtocol();
	String expectedAlertMsg=testDataObj.getExpecetdServerReadyMsg();


	//Bulk data file Path
	String fileAttachmentPath=System.getProperty("user.dir")+File.separator +"bulkData"+File.separator;
	GenericMethods genericMethods= new GenericMethods();

	@BeforeClass(alwaysRun = true)
	public void loginIntoApp() throws Exception 
	{
		log = Logger.getLogger(EmailSettingsTests.class);
		PropertyConfigurator.configure(constants.CONFIG_LOG4J_FILE_PATH);
		this.driverFactory = new DriverFactory();
		this.driver = DriverFactory.getDriver();
		DriverFactory.setDriverFactory(this.driverFactory);
		this.driver.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		log.info("URL is entered in browser");
		softAssert = new SoftAssert();
		loginPage.loginIntoApp(driver, loginEmail, loginpassword);
		commonPage.SelectSideBarMenu(driver, "Mail Settings");
		emailSettingsPage.clickOnMailSettingsHeaderTab(driver,"SMTP Settings");
		emailSettingsPage.enterSmtpName(driver, companyName);
		emailSettingsPage.enterSenderEmail(driver, smtpUser);	
		emailSettingsPage.clickOnCustomSMTPCheckBox(driver);
		emailSettingsPage.enterSmtpHost(driver, smtpHost);
		emailSettingsPage.enterSmtpUser(driver, smtpUser);
		emailSettingsPage.enterSmtpPwd(driver, smtpPwd);
		emailSettingsPage.enterSmtpPort(driver, smtpPortNo);
		emailSettingsPage.selectSmtpProtocolType(driver,smtpSSlProrocol);
		emailSettingsPage.clickOnSavesBtn(driver);
		commonPage.hardWait(5000);
		emailSettingsPage.clickOnTestConnectionBtn(driver);
		String actualAlertMsg=loginPage.getAlertErrorMsg(driver);
		softAssert.assertEquals(actualAlertMsg, expectedAlertMsg,"Alert Msg is Not As Expected.");	
		commonPage.hardWait(1000);
		commonPage.pageRefresh(driver);
		commonPage.hardWait(3500);
		String pageTitle=driver.getTitle();
		softAssert.assertEquals(companyName,pageTitle,"site name is not As expected");
		softAssert.assertAll();
	}

	@Test(description="Verify that user is able to add logo or not",priority=1)
	public void AddLogo() {
		log.info("AddLogo() Test Started");
		softAssert = new SoftAssert();
		commonPage.WaitForLogo(driver);
		commonPage.hardWait(2000);
		commonPage.SelectSideBarMenu(driver, "Whitelabel");
		//verify page heading
		String actualPageHeading=commonPage.getPageHeading(driver);
		softAssert.assertEquals(actualPageHeading, "Whitelabel","Page heading is not same as expected");
		emailSettingsPage.UploadLogo(driver, fileAttachmentPath, "logo.jpg");
//		emailSettingsPage.clickOnSavesBtn(driver);
		
		commonPage.hardWait(2000);
		commonPage.pageRefresh(driver);
		commonPage.SelectSideBarMenu(driver, "Whitelabel");
		emailSettingsPage.clickOnRemoveButton(driver);
//		emailSettingsPage.clickOnSaveBtn(driver);
		commonPage.pageRefresh(driver);
		commonPage.hardWait(2000);
		softAssert.assertAll();
		ReportListener.logToReport("Verified AddLogo() Tests");	
		log.info("AddLogo() Test Completed");
	}

	@Test(description="Verify that after adding smtp settings mail is sent from specified Id or not",priority=3)
	public void VerifySenderEmailOnFolderShareMailAfterAddingSMTPSettings() throws Exception {
		log.info("VerifySenderEmailOnFolderShareMailAfterAddingSMTPSettings() Test Started");
		softAssert = new SoftAssert();
		String subject="Folder for your review";

		//Share Folder
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Folder");
		commonPage.enterName(driver, folderName);
		folderActionPage.clickOnCreateBtn(driver);

		//share folder With other User
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.hardWait(2000);
		folderActionPage.rightClickOnParticularFolderAndSelectOption(driver, folderName, "Share");
		folderActionPage.enterInviteeName(driver, inviteeEmail);
		folderActionPage.clickOninvitePeopleHeading(driver);
		folderActionPage.enterSharedNote(driver, sharedNoteMsg);
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
		commonPage.hardWait(3000);	
		String actualMailId=readingEmails.getSenderMailID("automationproject97@gmail.com","automation@123", subject,folderName);
		softAssert.assertTrue(actualMailId.contains(smtpUser),"On Folder Share Mail,Sender Email Id is not Same as Expected");

		//Delete Folder	
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.deleteUploadedFolder(driver,folderName, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
//		ReportListener.logToReport("Verified VerifySenderEmailOnFolderShareMailAfterAddingSMTPSettings Tests");	
		log.info("VerifySenderEmailOnFolderShareMailAfterAddingSMTPSettings() Test Completed");
	}

	@Test(description="Verify that after adding smtp settings mail is sent from specified Id or not",priority=4)
	public void VerifySenderEmailOnFileShareMailAfterAddingSMTPSettings() throws Exception {
		log.info("VerifySenderEmailOnFileShareMailAfterAddingSMTPSettings() Test Started");
		softAssert = new SoftAssert();
		String subject="File for your review";
		String pdfFile=testDataObj.getPdfFile();

		//Uploading a File
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,pdfFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,pdfFile);
		String actualFileName=fileActionsPage.getFirstFileName(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, pdfFile,"Share");
		folderActionPage.enterInviteeName(driver, inviteeEmail);
		folderActionPage.clickOninvitePeopleHeading(driver);
		folderActionPage.enterSharedNote(driver, sharedNoteMsg);
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
		commonPage.hardWait(3000);
		String actualMailId=readingEmails.getSenderMailID("automationproject97@gmail.com","automation@123",subject,actualFileName);
		softAssert.assertTrue(actualMailId.contains(smtpUser),"On File Share Mail,Sender Email Id is not Same as Expected");
		//Delete Uploaded File.
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver, pdfFile, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
//		ReportListener.logToReport("Verified VerifySenderEmailOnFileShareMailAfterAddingSMTPSettings Tests");	
		log.info("VerifySenderEmailOnFileShareMailAfterAddingSMTPSettings() Test Completed");
	}


	@Test(description="Verify Folder Share Mail After Adding Template and email settings",priority=5)
	public void verifyFolderShareMailWithTemplateAndEmailSettings() throws Exception {
		log.info("verifyFolderShareMailWithTemplateAndEmailSettings() Test Started");
		softAssert = new SoftAssert();	
		String sharedNoteMsg=testDataObj.getFolderSharedNoteMsg();
		String folderTemplate=testDataObj.getFolderTemplate();
		String templateName=testDataObj.getFolderTemplateName();
		String templateSubject=testDataObj.getFolderTemplateSubject();
		String mailBodyFolderName=testDataObj.getTempBodyFolderNameText();
		String mailBodyFolderBtn=testDataObj.getTempBodyFolderOpnBtnText();
		

		//Create Template
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);		
		commonPage.SelectSideBarMenu(driver, "Mail Settings");
		templatePage.clickOnTemplateHeader(driver);
		templatePage.clickNewTemplateBtn(driver);
		templatePage.SelectTemplateType(driver,folderTemplate);
		templatePage.enterTemplateName(driver, templateName);
		templatePage.enterTemplateSubject(driver, templateSubject);
		ArrayList<String> expectedValues = new ArrayList<String>(Arrays.asList(mailBodyFolderName,mailBodyFolderBtn,mailBodyLogo,mailBodyShareBy,mailBodySiteName,mailBodyUserName));	
		templatePage.clickOnTemplateBodyOptionList(driver, expectedValues);
		templatePage.clickOnSaveBtn(driver);

		//create Folder and Share it.
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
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
		commonPage.SelectSideBarMenu(driver, "Mail Settings");
		templatePage.clickOnTemplateHeader(driver);
		templatePage.clickDeleteIcon(driver, templateName);
		//Delete Folder
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionPage.deleteUploadedFolder(driver,folderName, "Remove");
		trashSectionPage.emptyTrashSection(driver);
		String actualMailId=readingEmails.getSenderMailID("automationproject97@gmail.com","automation@123",templateSubject,folderName);
		softAssert.assertTrue(actualMailId.contains(smtpUser),"On Folder Share Mail,Sender Email Id is not Same as Expected");
		softAssert.assertAll();
//		ReportListener.logToReport("Verified verifyFolderShareMailWithTemplateAndEmailSettings Tests");	
		log.info("verifyFolderShareMailWithTemplateAndEmailSettings()Test Completed");
	}

	@Test(description="Verify Workspace share template after adding template and mail settings",priority=6)
	public void verifyWorkSpaceShareMailWithTemplateAndEmailSettings() throws Exception {
		log.info("verifyWorkSpaceShareMailWithTemplateAndEmailSettings() Test Started");
		softAssert = new SoftAssert();	
		String workSpaceName="Test WorkSpace"+randInt;
		String workSpaceSharedNote=testDataObj.getWorkSpaceSharedNoteMsg();
		String workSpaceTemplate=testDataObj.getWorkSpaceShareTemplate();
		String workSpaceTemplateName=testDataObj.getWorkSpaceTemplateName();
		String workSpaceTemplateSubject=testDataObj.getWorkSpaceTemplateSubject();
		String mailBodyWorkSpaceName=testDataObj.getTempBodyWorkSpaceNameText();

		//Create Template
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "Mail Settings");
		templatePage.clickOnTemplateHeader(driver);
		templatePage.clickNewTemplateBtn(driver);
		templatePage.SelectTemplateType(driver,workSpaceTemplate);
		templatePage.enterTemplateName(driver, workSpaceTemplateName);
		templatePage.enterTemplateSubject(driver, workSpaceTemplateSubject);
		ArrayList<String> expectedValues = new ArrayList<String>(Arrays.asList(mailBodyLogo,mailBodyShareBy,mailBodySiteName,mailBodyUserName,mailBodyWorkSpaceName));	
		templatePage.clickOnTemplateBodyOptionList(driver, expectedValues);
		templatePage.clickOnSaveBtn(driver);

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
		commonPage.SelectSideBarMenu(driver, "Mail Settings");
		templatePage.clickOnTemplateHeader(driver);
		templatePage.clickDeleteIcon(driver, workSpaceTemplateName);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		workSpacePage.deleteUploadedWorkSpace(driver,workSpaceName,"Remove");
		trashSectionPage.emptyTrashSection(driver);

		String actualMailId=readingEmails.getSenderMailID("automationproject97@gmail.com","automation@123",workSpaceTemplateSubject,workSpaceName);
		softAssert.assertTrue(actualMailId.contains(smtpUser),"On WorkSpace Share Mail,Sender Email Id is not Same as Expected");
		softAssert.assertAll();
//		ReportListener.logToReport("Verified verifyWorkSpaceShareMailWithTemplateAndEmailSettings Tests");	
		log.info("verifyWorkSpaceShareMailWithTemplateAndEmailSettings()Test Completed");
	}
		

		
			@Test(description="Verify that user is able to create,edit,delete Mail Group",priority=7)
			public void CreateEditDeleteMailGroup() throws ParseException, Throwable {
				log.info("CreateEditDeleteMailGroup() Test Started");
				softAssert = new SoftAssert();
				commonPage.pageRefresh(driver);
				commonPage.WaitForLogo(driver);
				commonPage.SelectSideBarMenu(driver, "Mail settings");
		     	emailSettingsPage.clickOnMailSettingsHeaderTab(driver,"Email Groups");
		     	emailSettingsPage.clickDeleteAllExistingMailGroup(driver);
		     	emailSettingsPage.clickOnNewGroupButton(driver);
//		     	emailSettingsPage.clickOnEditBtn(driver);
		     	emailSettingsPage.enterGroupName(driver, groupName+randInt);
		     	emailSettingsPage.enterGroupDescription(driver, groupDescription);
		     	emailSettingsPage.enterUsersEmail(driver, user1,user2);
		     	emailSettingsPage.clickOnSaveBtn(driver);
		
				//Verify SuccessFull Message
				String actualSuccessfullMsg=commonPage.getFlashMsg(driver);
				String expectedSuccesfullMsg=testDataObj.getExpectedCreateMailGroupMsg();
				softAssert.assertEquals(actualSuccessfullMsg, expectedSuccesfullMsg, "Mail Group is Created Succesfully Msg is not Same As Expected");
		
				commonPage.pageRefresh(driver);
				commonPage.hardWait(2000);
				commonPage.SelectSideBarMenu(driver, "Mail Settings");
				emailSettingsPage.clickOnMailSettingsHeaderTab(driver, "Email Groups");
				commonPage.hardWait(4000);
		
				//Verify Created Mail Group Data
				ArrayList<String> headerValues = new ArrayList<String>(Arrays.asList("Created","Name","Description"));	
				List<String> actualValue=commonPage.getTableData(driver,headerValues);
				String createdDate=genericMethods.getCurrentDateWithDiffFormat(driver);
		
				ArrayList<String> expectedValues = new ArrayList<String>(Arrays.asList(createdDate,groupName+randInt,groupDescription));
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
		
				//Edit Mail group	
				emailSettingsPage.clickOnEditGroupIcon(driver, groupName);
		
				//Verify Dialogue Box heading
				String actualHeading=commonPage.getDialogueContainerHeading(driver);
				softAssert.assertEquals(actualHeading,"Edit Group","Dialouge Container Heading is not Same As Expected");
				emailSettingsPage.enterGroupName(driver, groupName+randInt);
				emailSettingsPage.enterGroupDescription(driver,groupDescription);
				emailSettingsPage.clickOnSaveBtn(driver);
		
				//Verify Successfull Msg
				String actualEditSuccessfullMsg=commonPage.getFlashMsg(driver);
				String expectedEditSuccesfullMsg=testDataObj.getExpectedEditMailGroupMsg();
				softAssert.assertEquals(actualEditSuccessfullMsg, expectedEditSuccesfullMsg, "Mail Group is Edit Succesfully Msg is not Same As Expected");
		
				commonPage.pageRefresh(driver);
				commonPage.SelectSideBarMenu(driver, "Email Settings");
				emailSettingsPage.clickOnMailSettingsHeaderTab(driver,"Email Groups");
				commonPage.hardWait(2000);
				//Verify Created Mail Group Data
				List<String> actualEditValue=commonPage.getTableData(driver,headerValues);
				String createdNewDate=genericMethods.getCurrentDateWithDiffFormat(driver);
				ArrayList<String> expectedEditValues = new ArrayList<String>(Arrays.asList(createdNewDate,groupName+randInt,groupDescription));	
				for(int i=0;i<actualValue.size();i++) {
					boolean status = genericMethods.getDateMatcher(actualEditValue.get(i));
					if(status == true) {
						softAssert.assertTrue(actualEditValue.get(i).contains(expectedEditValues.get(i)),headerValues.get(i)+" Date is Not Same As Expected");
					}
					else
					{
						softAssert.assertEquals(actualEditValue.get(i),expectedEditValues.get(i),headerValues.get(i)+" is Not Same As Expected");
					}
				}
		
				//Delete Mail Group
				emailSettingsPage.clickOnDeleteGroupIcon(driver, groupName+randInt);	
		
				//Verify Dialogue Box heading
				String actualDeleteHeading=commonPage.getDialogueContainerHeading(driver);
				softAssert.assertEquals(actualDeleteHeading,"Delete Group","Dialouge Container Heading is not Same As Expected");
		        emailSettingsPage.clickOnOkBtn(driver);
		
				//Verify SuccessFull Msg
				String actualDeleteSuccessfullMsg=commonPage.getToastMsg(driver);
				String expectedDeleteSuccesfullMsg=testDataObj.getExpectedDeleteMailGroupMsg();
				softAssert.assertEquals(actualDeleteSuccessfullMsg, expectedDeleteSuccesfullMsg, "Mail Group is Delete Succesfully Msg is not Same As Expected");	
				softAssert.assertAll();
		
//				ReportListener.logToReport("Verified CreateEditDeleteMailGroup Tests");	
				log.info("CreateEditDeleteMailGroup() Test Completed");
			}
			
			@Test(description="Verify that user is able to create already created Mail Group",priority=8)
			public void addAlreadyAddedMailGroup() throws ParseException, InterruptedException {
				log.info("addAlreadyAddedMailGroup() Test Started");
				softAssert = new SoftAssert();
				commonPage.WaitForLogo(driver);
				commonPage.SelectSideBarMenu(driver, "Mail Settings");
				emailSettingsPage.clickOnMailSettingsHeaderTab(driver, "Email Groups");
				emailSettingsPage.clickDeleteAllExistingMailGroup(driver);
//				emailSettingsPage.clickOnEditBtn(driver);
				emailSettingsPage.clickOnNewGroupButton(driver);
				emailSettingsPage.enterGroupName(driver, groupName+randInt);
				emailSettingsPage.enterGroupDescription(driver, groupDescription);
				emailSettingsPage.enterUsersEmail(driver, user1, user2);
				emailSettingsPage.clickOnSaveBtn(driver);
				//Verify SuccessFull Msg
				String actualSuccessfullMsg=commonPage.getFlashMsg(driver);
				String expectedSuccesfullMsg=testDataObj.getExpectedCreateMailGroupMsg();
				softAssert.assertEquals(actualSuccessfullMsg, expectedSuccesfullMsg, "Mail Group is Created Succesfully Msg is not Same As Expected");
				commonPage.SelectSideBarMenu(driver, "Mail Settings");
				emailSettingsPage.clickOnMailSettingsHeaderTab(driver, "Email Groups");
				emailSettingsPage.clickOnNewGroupButton(driver);
				emailSettingsPage.enterGroupName(driver, groupName+randInt);
				emailSettingsPage.enterGroupDescription(driver, groupDescription);
				emailSettingsPage.enterUsersEmail(driver, user1, user2);
				emailSettingsPage.clickOnSaveBtn(driver);
				softAssert.assertEquals(loginPage.getAlertErrorMsg(driver),testDataObj.getExpectedAlreadyAddedGroupMsg(),"Alert Msg Is not As Expected");
				softAssert.assertAll();
				ReportListener.logToReport("Verified addAlreadyAddedMailGroup Tests");	
				log.info("addAlreadyAddedMailGroup() Test Completed"); 
	} 

//	@AfterClass (alwaysRun = true)
	public void browserQuit() {
		this.driver.quit(); 
		this.driver = null;
	}
}
