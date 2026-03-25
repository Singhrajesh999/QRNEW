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
import pages.FileActionsPage;
import pages.FolderActionPage;
import pages.LoginPage;
import pages.MyProfilePage;
import pages.TeamPage;
import testData.TestData;
import utils.FileOperations;
import utils.GenericMethods;
import utils.ReadingEmails;

public class TeamTests {
	SoftAssert softAssert;
	Logger log=null;
	public RemoteWebDriver driver;
	public DriverFactory driverFactory;

	Constants constants = new Constants();
	FileOperations fileOperations = new FileOperations();
	GenericMethods genericMethods= new GenericMethods();
	TestData testDataObj= new TestData();
	TeamPage teamPage=new TeamPage();
	CommonPage commonPage= new CommonPage();
	LoginPage loginPage=new LoginPage();
	String loginEmail=testDataObj.getUserLoginEmail();
	String loginpassword=testDataObj.getLoginPassword();
	FileActionsPage fileUploadPage=new FileActionsPage();
	ReadingEmails readingEmails= new ReadingEmails();
	FolderActionPage folderActionPage=new FolderActionPage();
	MyProfilePage myProfilePage=new MyProfilePage();


	int randInt=commonPage.generateRndmInt(driver);
	String groupName=testDataObj.getGroupName();
	String groupDescription=testDataObj.getGroupDescription();
	String user1=testDataObj.getInviteeEmail();
	String user2=testDataObj.getUser2Email();
	String jpgFile=testDataObj.getNewJpgFile();
	String sharedNoteMsg=testDataObj.getFileSharedNoteMsg();
	String gmailLogin=testDataObj.getGmailId();
	String gmailPassword=testDataObj.getGmailPwd();
	String pngFile=testDataObj.getPngFile();

	RemoteWebDriver driverIncognito=null;

	//Bulk data file Path
	String fileAttachmentPath=System.getProperty("user.dir")+File.separator +"bulkData"+File.separator;


	@BeforeClass(alwaysRun = true)
	public void loginIntoApp() throws Exception 
	{
		log = Logger.getLogger(TeamTests.class);
		PropertyConfigurator.configure(constants.CONFIG_LOG4J_FILE_PATH);
		this.driverFactory = new DriverFactory();
		this.driver = DriverFactory.getDriver();
		DriverFactory.setDriverFactory(this.driverFactory);
		this.driver.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		log.info("URL is entered in browser");
		loginPage.loginIntoApp(driver, loginEmail, loginpassword);
	}

	@Test(description="Verify that user is able to create,edit,delete Mail Team",priority=1)
	public void CreateEditDeleteTeam() throws Exception {
		log.info("CreateEditDeleteTeam() Test Started");
		softAssert = new SoftAssert();
		String userMailId=testDataObj.getTeamMailID()+"+"+randInt+"@gmail.com";
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "Team");
		teamPage.clickDeleteAllExistingTeam(driver);
		teamPage.clickOnInviteBtn(driver);
		teamPage.enterTeamEmailId(driver,userMailId );
		teamPage.clickOnHeading(driver);
		teamPage.enterTeamName(driver, testDataObj.getUserName());
		teamPage.selectRole(driver,testDataObj.getTeamRole2());
		teamPage.enterTeamPassword(driver, loginpassword);
		teamPage.enterTeamConfirmPwd(driver, loginpassword);
		teamPage.clickOnDontSendEmailCheckbox(driver);
		teamPage.clickOnSaveBtn(driver);
		String actualSuccessullMsg=commonPage.getFlashMsg(driver);
		softAssert.assertEquals(actualSuccessullMsg, testDataObj.getExpectedTeamAddedMsg(),"Team Added Msg is not same as Expected");

		//Verify Created Team Data
		ArrayList<String> headerValues = new ArrayList<String>(Arrays.asList("Created","Name","Email","Role"));	
		List<String> actualValue=commonPage.getTableData(driver,headerValues);
		String createdDate=genericMethods.getCurrentDateWithDiffFormat(driver);

		ArrayList<String> expectedValues = new ArrayList<String>(Arrays.asList(createdDate,testDataObj.getUserName(),userMailId,"team member"));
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

		teamPage.clickOnEditTeamIcon(driver,userMailId);
		teamPage.selectRole(driver,testDataObj.getTeamRole1());
		teamPage.clickOnSaveBtn(driver);

		String actualEditMsg=commonPage.getFlashMsg(driver);
		softAssert.assertEquals(actualEditMsg, testDataObj.getExpectedTeamUpdatedMsg(),"Team Updated Msg is not same as Expected");

		commonPage.pageRefresh(driver);
		commonPage.SelectSideBarMenu(driver, "Team");
		commonPage.hardWait(2000);
		//verify Edit Team Data
		List<String> actualEditValue=commonPage.getTableData(driver,headerValues);
		ArrayList<String> expectedEditValues = new ArrayList<String>(Arrays.asList(createdDate,testDataObj.getUserName(),userMailId,"reviewer"));
		for(int i=0;i<actualValue.size();i++) {
			boolean statusNew = genericMethods.getDateMatcher(actualValue.get(i));
			if(statusNew == true) {
				softAssert.assertTrue(actualEditValue.get(i).contains(expectedEditValues.get(i)),headerValues.get(i)+" Date is Not Same As Expected");
			}
			else
			{
				softAssert.assertEquals(actualEditValue.get(i),expectedEditValues.get(i),headerValues.get(i)+" is Not Same As Expected");
			}
		}

		//Delete Team
		teamPage.clickOnDeleteTeamIcon(driver, userMailId);
		teamPage.clickOnOkBtn(driver);
		String actualDeletedMsg=commonPage.getFlashMsg(driver);
		softAssert.assertEquals(actualDeletedMsg, testDataObj.getExpectedTeamDeletedMsg(),"Team Deleted Msg is not same as Expected");
		commonPage.hardWait(2000);
		List<String> allTeamNames = teamPage.getAllTeamNames(driver);
		softAssert.assertFalse(allTeamNames.contains(userMailId),"Team Is Not Removed From Team Section");	

		//Verify Mail Received By User		
		boolean status=readingEmails.isMailBodyContentDisplayed(testDataObj.getInviteeEmail(),gmailPassword,testDataObj.getInvitationDefaultMailSubject(),userMailId);
		softAssert.assertFalse(status,"Default Invitation Mail is coming in Specified Email Id");
		softAssert.assertAll();
		ReportListener.logToReport("Verified CreateEditDeleteTeam Tests");	
		log.info("CreateEditDeleteTeam() Test Completed");		
	}

	@Test(description="Verify that added Team Member is able to Login or not",priority=2)
	public void AddTeamAndLoginWithTeamMember() throws Exception {
		log.info("AddTeamAndLoginWithTeamMember() Test Started");
		softAssert = new SoftAssert();
		String randString=commonPage.generateRndmString(driver);
		String userMailId=testDataObj.getTeamMailID()+"+"+randString+"@gmail.com";
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "Team");
		teamPage.clickOnHeaderTab(driver, "Team");
		teamPage.clickDeleteAllExistingTeam(driver);
		teamPage.clickOnInviteBtn(driver); 
		teamPage.enterTeamEmailId(driver,userMailId);
		teamPage.clickOnHeading(driver);
		teamPage.enterTeamName(driver, testDataObj.getUserName());
		teamPage.selectRole(driver,testDataObj.getTeamRole2());
		teamPage.enterTeamPassword(driver, loginpassword);
		teamPage.enterTeamConfirmPwd(driver, loginpassword);
		teamPage.clickOnSaveBtn(driver);
		commonPage.pageRefresh(driver);
		commonPage.hardWait(1000);
		//	myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");

		driverIncognito=folderActionPage.openNewIncognitoTab();		
		String link=readingEmails.getLoginBtnLink(testDataObj.getInvitationDefaultMailSubject(),userMailId);
		driverIncognito.get(link);
		loginPage.loginIntoApp(driverIncognito, userMailId, loginpassword);
		softAssert.assertEquals(loginPage.IsLogoDisplayed(driverIncognito), true,"QuickReviewer Logo is not displayed");
		softAssert.assertEquals(commonPage.getPageHeading(driverIncognito), "My Documents","Page is not Redirected to my Documents Page.");
		teamPage.closeCurrentWindow(driverIncognito);
		//		teamPage.closeCurrentWindow(driver);
		softAssert.assertAll();
		ReportListener.logToReport("Verified AddTeamAndLoginWithTeamMember Tests");	
		log.info("AddTeamAndLoginWithTeamMember() Test Completed");
	}

	@Test(description="Verify that User is able to add Registerd user in Team.",priority=3)
	public void AddRegisteredUserInTeam() throws Exception {
		log.info("AddRegisteredUserInTeam() Test Started");
		softAssert = new SoftAssert();
		String userMailId=testDataObj.getInviteeEmail();
		//	driver.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));


		teamPage.closeIncognitoWindow(driverIncognito);
		//        loginPage.loginIntoApp(driver, loginEmail, loginpassword);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "Team");
		teamPage.clickDeleteAllExistingTeam(driver);
		teamPage.clickOnInviteBtn(driver);
		teamPage.enterTeamEmailId(driver,userMailId );
		teamPage.clickOnHeading(driver);
		commonPage.hardWait(2000);
		teamPage.selectRole(driver,testDataObj.getTeamRole2());
		teamPage.clickOnSaveBtn(driver);
		//		myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");

		driverIncognito=folderActionPage.openNewIncognitoTab();
		driverIncognito.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driverIncognito, userMailId, testDataObj.getInviteePassword());
		commonPage.WaitForLogo(driverIncognito);
		myProfilePage.SelectProfileSubMenuValue(driverIncognito, "My Profile");
		String userName=commonPage.getProfileName(driverIncognito);
		myProfilePage.SelectProfileSubMenuValue(driverIncognito, "Logout");
		teamPage.closeCurrentWindow(driverIncognito);
		teamPage.clickonSearch(driver);
		//		myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");

		//	loginPage.loginIntoApp(driver, loginEmail, loginpassword);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "Team");

		//Verify Created Team Data
		ArrayList<String> headerValues = new ArrayList<String>(Arrays.asList("Created","Name","Email","Role"));	
		List<String> actualValue=commonPage.getTableData(driver,headerValues);
		String createdDate=genericMethods.getCurrentDateWithDiffFormat(driver);
		ArrayList<String> expectedValues = new ArrayList<String>(Arrays.asList(createdDate,userName,userMailId,"team member"));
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
		softAssert.assertAll();
		ReportListener.logToReport("Verified AddAlreadyRegisteredUserInTeam Tests");	
		log.info("AddAlreadyRegisteredUserInTeam() Test Completed");
	}

	@Test(description="Verify that Invitee Name is Added on Team Section",priority=4)
	public void AddNewInviteeNameInTeamSection() throws Exception {
		log.info("AddNewInviteeNameInTeamSection() Test Started");
		softAssert = new SoftAssert();
		String userMailId=testDataObj.getTeamMailID()+randInt+"@gmail.com";

		teamPage.closeIncognitoWindow(driverIncognito);
		//commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "Team");
		teamPage.clickDeleteAllExistingTeam(driver);

		commonPage.SelectSideBarMenu(driver,"My Documents");
		commonPage.clickOnNewButton(driver);
		fileUploadPage.uploadFileAttachments(driver, fileAttachmentPath,pngFile);
		fileUploadPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,pngFile);

		//share file With other User
		commonPage.SelectSideBarMenu(driver,"My Documents");
		fileUploadPage.rightClickOnParticularFileAndSelectOption(driver, pngFile, "Share");
		folderActionPage.enterInviteeName(driver, userMailId);
		folderActionPage.clickOninvitePeopleHeading(driver);	
		folderActionPage.enterSharedNote(driver, sharedNoteMsg);
		folderActionPage.clickOnDisableDownloadCheckBox(driver);
		folderActionPage.clickOnShareBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);

		commonPage.SelectSideBarMenu(driver, "Team");

		commonPage.hardWait(1000);
		//Verify Created Team Data
		ArrayList<String> headerValues = new ArrayList<String>(Arrays.asList("Created","Email","Role"));	
		List<String> actualValue=commonPage.getTableData(driver,headerValues);
		String createdDate=genericMethods.getCurrentDateWithDiffFormat(driver);
		ArrayList<String> expectedValues = new ArrayList<String>(Arrays.asList(createdDate,userMailId,"reviewer"));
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
		softAssert.assertAll();
		ReportListener.logToReport("Verified AddNewInviteeNameInTeamSection Tests");	
		log.info("AddNewInviteeNameInTeamSection() Test Completed");
	}

	@Test(description="Verify that User is not able to add already added Team Member",priority=5)
	public void AddAlreadyAddedTeamMember() throws Exception {
		log.info("AddTeamAndLoginWithTeamMember() Test Started");
		softAssert = new SoftAssert();
		int no=commonPage.generateRandomNumber(5);
		String userMailId=testDataObj.getTeamMailID()+no+"@gmail.com";
		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "Team");
		teamPage.clickOnHeaderTab(driver, "Team");
		teamPage.clickDeleteAllExistingTeam(driver);
		teamPage.clickOnInviteBtn(driver);
		teamPage.enterTeamEmailId(driver,userMailId );
		teamPage.clickOnHeading(driver);
		teamPage.enterTeamName(driver, testDataObj.getUserName());
		teamPage.selectRole(driver,testDataObj.getTeamRole2());
		teamPage.enterTeamPassword(driver, loginpassword);
		teamPage.enterTeamConfirmPwd(driver, loginpassword);
		teamPage.clickOnSaveBtn(driver);
		String actualSuccessfullMsg=commonPage.getFlashMsg(driver);
		softAssert.assertEquals(actualSuccessfullMsg, testDataObj.getExpectedTeamAddedMsg(),"Team Added Msg is not same as Expected");

		commonPage.pageRefresh(driver);
		commonPage.SelectSideBarMenu(driver, "Team");
		commonPage.hardWait(2000);

		//Verify Created Team Data
		ArrayList<String> headerValues = new ArrayList<String>(Arrays.asList("Created","Name","Email","Role"));	
		List<String> actualValue=commonPage.getTableData(driver,headerValues);
		String createdDate=genericMethods.getCurrentDateWithDiffFormat(driver);

		ArrayList<String> expectedValues = new ArrayList<String>(Arrays.asList(createdDate,testDataObj.getUserName(),userMailId,"team member"));
		for(int i=0;i<actualValue.size();i++) {
			boolean status = genericMethods.getDateMatcher(actualValue.get(i));
			if(status == true) {
				softAssert.assertTrue(actualValue.get(i).contains(expectedValues.get(i)),headerValues.get(i)+" Date is Not Same As Expected");
			}
			else
			{				softAssert.assertEquals(actualValue.get(i),expectedValues.get(i),headerValues.get(i)+" is Not Same As Expected");
			}
		}

		teamPage.clickOnInviteBtn(driver);
		teamPage.enterTeamEmailId(driver,userMailId );
		teamPage.clickOnHeading(driver);
		commonPage.hardWait(1500);
		teamPage.selectRole(driver,testDataObj.getTeamRole2());
		teamPage.clickOnSaveBtn(driver);
		teamPage.clickOnInviteBtn(driver);
		teamPage.enterTeamEmailId(driver,userMailId );
		teamPage.clickOnTeamName(driver);
		softAssert.assertEquals(teamPage.getAlertErrorMsg(driver),testDataObj.getExpectedMailExistMsg(),"Alert Msg Is not As Expected");
		teamPage.clickOnCancelBtn(driver);
		softAssert.assertAll();
		ReportListener.logToReport("Verified AddTeamAndLoginWithTeamMember Tests");	
		log.info("AddTeamAndLoginWithTeamMember() Test Completed");
	}
	
	@Test(description="Verify that User is able to create subDomain for Team's",priority=6)
	public void UpdateSubDomaAndAccessWithReviewer() throws Exception {
		log.info("UpdateSubDomainTeamMember() Test Started");
		softAssert = new SoftAssert();
		String randString=commonPage.generateRndmString(driver);
		String domainUrl= "https://" +randString+"."+"quickreviewer.com";
		String user1=testDataObj.getInviteeEmail();
		String user1Pwd=testDataObj.getInviteePassword();
		
		
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "Team");
		teamPage.clickDeleteAllExistingTeam(driver);
		teamPage.hardWait(2000);
		teamPage.clickOnAddNewBtn(driver);
		teamPage.enterTeamEmailId(driver,user1 );
		teamPage.clickOnHeading(driver);
//		teamPage.enterTeamName(driver, testDataObj.getUserName());
		teamPage.selectRole(driver,testDataObj.getTeamRole1());
//		teamPage.enterTeamPassword(driver, user2Pwd);
//		teamPage.enterTeamConfirmPwd(driver, user2Pwd);
		teamPage.clickOnSaveBtn(driver);
		String actualSuccessullMsg=commonPage.getFlashMsg(driver);
		softAssert.assertEquals(actualSuccessullMsg, testDataObj.getExpectedTeamAddedMsg(),"Team Added Msg is not same as Expected");
		
        //Verify user is able to create subdomain
		teamPage.clickOnUpdateSubdomain(driver);
		teamPage.enterSubdomainText(driver,randString);
		teamPage.clickOnUpdateButton(driver);
		String actualSuccessfullMsg=commonPage.getFlashMsg(driver);
		softAssert.assertEquals(actualSuccessfullMsg,"Subdomain updated.","subdomain created Msg is not same as Expected");
		
		//verify team member is able to access the url
		driverIncognito=folderActionPage.openNewIncognitoTab();
//		driverIncognito.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "domainUrl"));
		driverIncognito.get(domainUrl);
		loginPage.loginIntoApp(driver, user1, user1Pwd);
		String actualHeading=commonPage.getMyDocumentsText(driver);
		softAssert.assertEquals(actualHeading,"My Documents","Page heading text is not same as Expected");
		
		softAssert.assertAll();
		ReportListener.logToReport("Verified UpdateSubDomaAndAccessWithReviewer Tests");	
		log.info("UpdateSubDomaAndAccessWithReviewer() Test Completed");
	}
	
	
	@Test(description="Verify that User is able to create subDomain for Team's",priority=7)
	public void UpdateSubDomaAndAccessWithTeammember() throws Exception {
		log.info("UpdateSubDomainTeamMember() Test Started");
		softAssert = new SoftAssert();
		String randString=commonPage.generateRndmString(driver);
		String domainUrl= "https://" +randString+"."+"quickreviewer.com";
		String user2=testDataObj.getUser2Email();
		String user2Pwd=testDataObj.getUser2Pwd();
		
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "Team");
		teamPage.clickDeleteAllExistingTeam(driver);
		teamPage.hardWait(2000);
		teamPage.clickOnAddNewBtn(driver);
		teamPage.enterTeamEmailId(driver,user2 );
		teamPage.clickOnHeading(driver);
//		teamPage.enterTeamName(driver, testDataObj.getUserName());
		teamPage.selectRole(driver,testDataObj.getTeamRole2());
//		teamPage.enterTeamPassword(driver, user2Pwd);
//		teamPage.enterTeamConfirmPwd(driver, user2Pwd);
		teamPage.clickOnSaveBtn(driver);
		String actualSuccessullMsg=commonPage.getFlashMsg(driver);
		softAssert.assertEquals(actualSuccessullMsg, testDataObj.getExpectedTeamAddedMsg(),"Team Added Msg is not same as Expected");
		
        //Verify user is able to create subdomain
		teamPage.clickOnUpdateSubdomain(driver);
		teamPage.enterSubdomainText(driver,randString);
		teamPage.clickOnUpdateButton(driver);
		String actualSuccessfullMsg=commonPage.getFlashMsg(driver);
		softAssert.assertEquals(actualSuccessfullMsg,"Subdomain updated.","subdomain created Msg is not same as Expected");
		myProfilePage.SelectProfileSubMenuValue(driver, "Logout");
		
		//verify team member is able to access the url
		driverIncognito=folderActionPage.openNewIncognitoTab();
//		driverIncognito.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "domainUrl"));
		driverIncognito.get(domainUrl);
		loginPage.loginIntoApp(driver, user2, user2Pwd);
		String actualHeading=commonPage.getMyDocumentsText(driver);
		softAssert.assertEquals(actualHeading,"My Documents","Page heading text is not same as Expected");
		softAssert.assertAll();
		ReportListener.logToReport("Verified UpdateSubDomaAndAccessWithReviewer Tests");	
		log.info("UpdateSubDomaAndAccessWithReviewer() Test Completed");
	}
	
	
	@Test(description="Verify that User is able to create subDomain for Team's",priority=8)
	public void checkDataInTeamsAfterShowEverything() throws Exception {
		log.info("UpdateSubDomainTeamMember() Test Started");
		softAssert = new SoftAssert();
		String randString=commonPage.generateRndmString(driver);
		String domainUrl= "https://" +randString+"."+"quickreviewer.com";
		String user1=testDataObj.getInviteeEmail();
		String user1Pwd=testDataObj.getInviteePassword();
		String user2=testDataObj.getUser2Email();
		String user2Pwd=testDataObj.getUser2Pwd();
		
	}
	


	//@AfterClass (alwaysRun = true)
	public void tearDown() 
	{
		this.driver.quit();
		this.driver = null;
	}
}
