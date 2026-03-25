//package tests.regression;
//
//import java.io.File;
//import java.nio.file.Path;
//import java.nio.file.Paths;
//import java.text.ParseException;
//import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.List;
//
//import org.apache.log4j.Logger;
//import org.apache.log4j.PropertyConfigurator;
//import org.openqa.selenium.remote.RemoteWebDriver;
//import org.testng.annotations.BeforeClass;
//import org.testng.annotations.Optional;
//import org.testng.annotations.Parameters;
//import org.testng.annotations.Test;
//import org.testng.asserts.SoftAssert;
//
//import constants.Constants;
//import init.DriverFactory;
//import listener.ReportListener;
//import pages.CommonPage;
//import pages.FileActionsPage;
//import pages.FolderActionPage;
//import pages.LoginPage;
//import pages.RecentPage;
//import pages.StatusPage;
//import pages.TeamPage;
//import pages.TemplatePage;
//import pages.TrashSectionPage;
//import testData.CustomUrlData;
//import testData.TestData;
//import utils.FileOperations;
//import utils.GenericMethods;
//import utils.ReadingEmails;
//
//public class CustomUrlTests {
//	SoftAssert softAssert;
//	Logger log=null;
//	public RemoteWebDriver driver;
//	public DriverFactory driverFactory;
//	Constants constants = new Constants();
//	FileOperations fileOperations = new FileOperations();
//	RecentPage recentPage = new RecentPage();
//	CommonPage commonPage= new CommonPage();
//	LoginPage loginPage=new LoginPage();
//	ReadingEmails readingEmails=new ReadingEmails();
//	CustomUrlData customUrlDataObj=new CustomUrlData();
//	TrashSectionPage trashSectionPage=new TrashSectionPage();
//	GenericMethods genericMethods= new GenericMethods();
//	StatusPage statusPage=new StatusPage();
//	FileActionsPage fileActionsPage= new FileActionsPage();
//	TeamPage teamPage= new TeamPage();
//	TestData testDataObj= new TestData();
//	int randInt=commonPage.generateRndmInt(driver);
//	TemplatePage templatePage= new TemplatePage();
//	FolderActionPage folderActionPage=new FolderActionPage();
//
//
//	String gmailID=testDataObj.getGmailId();
//	String inviterGmailid=testDataObj.getUserLoginEmail();
//	String gmailPwd=testDataObj.getGmailPwd();
//	String url=testDataObj.getUrl();
//	String applogo=testDataObj.getAppLogo();	
//	String mailBodyAppUrl=testDataObj.getTempBodyAppUrlText();
//	String mailBodyLogo=testDataObj.getTempBodyLogoText();
//	String mailBodyNote=testDataObj.getTempBodyNoteText();
//	String mailBodyShareBy=testDataObj.getTempBodyShareByText();
//	String mailBodySiteName=testDataObj.getTempBodySiteNameText();
//	String mailBodyUserName=testDataObj.getTempBodyUserNameText();
//	String inviteeEmail=testDataObj.getInviteeEmail();
//	String fileExactName;
//	String createfolderName="TestFolder"+randInt;
//	//Bulk data file Path
//	String fileAttachmentPath=System.getProperty("user.dir")+File.separator +"bulkData"+File.separator;
//	String testDataFile = System.getProperty("user.dir")+ File.separator + "testdata" + File.separator;
//	String srcFolder = System.getProperty("user.dir") + File.separator + "src/main/java"; 
//	String testDataFolderName = "testData";
//	String testDataPropertyFile = "testData.properties";
//	String fileConfigPath = srcFolder + File.separator + testDataFolderName + File.separator + testDataPropertyFile;
//
//
//	@Parameters({"customUrl"})
//	@BeforeClass(alwaysRun = true)
//	public void loginIntoApp(@Optional("https://beta.clavistechnologies.com") String customUrl) throws Exception 
//	{
//		log = Logger.getLogger(FileActionsTests.class);
//		PropertyConfigurator.configure(constants.CONFIG_LOG4J_FILE_PATH);
//		this.driverFactory = new DriverFactory();
//		this.driver = DriverFactory.getDriver();
//		DriverFactory.setDriverFactory(this.driverFactory);
//		this.driver.get(customUrl);
//		log.info("URL is entered in browser");
//		loginPage.loginIntoApp(driver,customUrlDataObj.getCustomUrlOwnerEmail(),customUrlDataObj.getCustomUrlOwnerPwd());
//		commonPage.SelectSideBarMenu(driver, "Team");
//		teamPage.clickOnHeaderTab(driver, "Team");
//		teamPage.clickDeleteAllExistingTeam(driver);
//		teamPage.clickDeleteAllExistingTeam(driver);
//		teamPage.clickOnInviteBtn(driver);
//		teamPage.enterTeamEmailId(driver,customUrlDataObj.getCustomUrlUser1());
//		teamPage.clickOnHeading(driver);
//		teamPage.selectRole(driver,testDataObj.getTeamRole2());
//		teamPage.clickOnSaveBtn(driver);
//		commonPage.pageRefresh(driver);
//		commonPage.hardWait(2000);
//		commonPage.SelectSideBarMenu(driver, "Team");
//		teamPage.clickOnHeaderTab(driver, "Team");
//		teamPage.clickOnInviteBtn(driver);
//		teamPage.enterTeamEmailId(driver,customUrlDataObj.getCustomUrlUser2());
//		teamPage.clickOnHeading(driver);
//		teamPage.selectRole(driver,testDataObj.getTeamRole1());
//		teamPage.clickOnSaveBtn(driver);
//
//	}
//
//	@Test(description="Verify that added Team Member is able to Login or not",priority=1)
//	public void AddTeamMemberAndLoginWithTeamMember() throws Exception {
//		log.info("AddTeamAndLoginWithTeamMember() Test Started");
//		softAssert = new SoftAssert();
//		commonPage.pageRefresh(driver);
//		commonPage.WaitForLogo(driver);
//		commonPage.SelectSideBarMenu(driver, "Team");
//		teamPage.clickOnHeaderTab(driver, "Team");
//		teamPage.clickDeleteAllExistingTeam(driver);
//		teamPage.clickDeleteAllExistingTeam(driver);
//		teamPage.clickOnInviteBtn(driver);
//		teamPage.enterTeamEmailId(driver,customUrlDataObj.getCustomUrlUser1());
//		teamPage.clickOnHeading(driver);
//		teamPage.selectRole(driver,testDataObj.getTeamRole2());
//		teamPage.clickOnSaveBtn(driver);
//		String actualSuccessullMsg=commonPage.getFlashMsg(driver);
//		softAssert.assertEquals(actualSuccessullMsg, testDataObj.getExpectedTeamAddedMsg(),"Team Added Msg is not same as Expected");
//		commonPage.pageRefresh(driver);
//		commonPage.hardWait(2000);
//		commonPage.SelectSideBarMenu(driver, "Team");
//		teamPage.clickOnHeaderTab(driver, "Team");
//		teamPage.clickOnInviteBtn(driver);
//		teamPage.enterTeamEmailId(driver,customUrlDataObj.getCustomUrlUser2());
//		teamPage.clickOnHeading(driver);
//		teamPage.selectRole(driver,testDataObj.getTeamRole1());
//		teamPage.clickOnSaveBtn(driver);
//		commonPage.pageRefresh(driver);
//		commonPage.SelectProfileSubMenuValue(driver, "Sign Out");
//		loginPage.loginIntoApp(driver, customUrlDataObj.getCustomUrlUser1(), customUrlDataObj.getCustomUrlUserPwd());
//		softAssert.assertEquals(loginPage.IsLogoDisplayed(driver), true,"QuickReviewer Logo is not displayed");
//		String actualPageHeading=commonPage.getPageHeading(driver);
//		softAssert.assertEquals(actualPageHeading, "MY DOCUMENTS","Page is not Redirected to my Documents Page.");
//		commonPage.SelectProfileSubMenuValue(driver, "Sign Out");
//		loginPage.loginIntoApp(driver, customUrlDataObj.getCustomUrlUser2(), customUrlDataObj.getCustomUrlUserPwd());
//		softAssert.assertEquals(loginPage.IsLogoDisplayed(driver), true,"QuickReviewer Logo is not displayed");
//		String actualHeading=commonPage.getPageHeading(driver);
//		softAssert.assertEquals(actualHeading, "MY DOCUMENTS","Page is not Redirected to my Documents Page.");
//		commonPage.SelectProfileSubMenuValue(driver, "Sign Out");
//		loginPage.loginIntoApp(driver,customUrlDataObj.getCustomUrlOwnerEmail(),customUrlDataObj.getCustomUrlOwnerPwd());
//		softAssert.assertAll();
//		ReportListener.logToReport("Verified AddTeamAndLoginWithTeamMember Tests");	
//		log.info("AddTeamAndLoginWithTeamMember() Test Completed");
//	}
//
//	@Test(description="verify that Status Created  by Owner is displayed to Users",priority=2)
//	public void createStatusFromOwner() throws ParseException {
//		log.info("createStatusFromOwner() Test Started");
//		softAssert = new SoftAssert();
//		String pdfFile=testDataObj.getPdfFile();
//		fileExactName=pdfFile.trim().split("\\.")[0];
//
//		commonPage.pageRefresh(driver);
//		commonPage.WaitForLogo(driver);
//		commonPage.SelectSideBarMenu(driver, "My Documents");
//		commonPage.SelectSideBarMenu(driver, "Status");
//		statusPage.clickOnNewStatusBtn(driver);		
//		String actualHeading=commonPage.getDialogueContainerHeading(driver);
//		softAssert.assertEquals(actualHeading,"Add","Dialouge Container Heading is not Same As Expected");
//		statusPage.enterStatusName(driver, customUrlDataObj.getStatusName());
//		statusPage.enterStatusDescription(driver, customUrlDataObj.getStatusDescription());
//		statusPage.clickOnSaveBtn(driver);
//		String actualSuccessfullMsg=commonPage.getFlashMsg(driver);
//		String expectedSuccesfullMsg=testDataObj.getexpectedStatusAddedMsg();
//		softAssert.assertEquals(actualSuccessfullMsg, expectedSuccesfullMsg, "Status Added Succesfully Msg is not As Expected");
//		commonPage.hardWait(3000);
//		//Verify Added Status Details
//		ArrayList<String> headerValues = new ArrayList<String>(Arrays.asList("Created","Name","Description"));	
//		List<String> actualValue=commonPage.getTableData(driver,headerValues);
//		String createdDate=genericMethods.getCurrentDateWithDiffFormat(driver);
//		ArrayList<String> expectedValues = new ArrayList<String>(Arrays.asList(createdDate,customUrlDataObj.getStatusName(),customUrlDataObj.getStatusDescription()));	
//		for(int i=0;i<actualValue.size();i++) {
//			boolean status = genericMethods.getDateMatcher(actualValue.get(i));
//			if(status == true) {
//				softAssert.assertTrue(actualValue.get(i).contains(expectedValues.get(i)),headerValues.get(i)+" Date is Not Same As Expected");
//			}
//			else
//			{
//				softAssert.assertEquals(actualValue.get(i),expectedValues.get(i),headerValues.get(i)+" is Not Same As Expected");
//			}
//		}
//
//		commonPage.SelectProfileSubMenuValue(driver, "Sign Out");
//		loginPage.loginIntoApp(driver, customUrlDataObj.getCustomUrlUser1(), customUrlDataObj.getCustomUrlUserPwd());
//		commonPage.SelectSideBarMenu(driver, "My Documents");
//		commonPage.clickOnNewButton(driver);
//		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,pdfFile);
//		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,pdfFile);
//		String actualFilesName=fileActionsPage.getFileName(driver, pdfFile);
//		softAssert.assertTrue(actualFilesName.contains(fileExactName),"File is not Uploaded");	
//		commonPage.SelectSideBarMenu(driver, "My Documents");
//		commonPage.changeStatusForFile(driver, fileExactName,customUrlDataObj.getStatusName());
//		String actualStatus = commonPage.checkStatusForFile(driver, fileExactName);
//		softAssert.assertEquals(actualStatus,customUrlDataObj.getStatusName(), "Status Doesn't Matched");
//		commonPage.deleteUploadedFile(driver, "My Documents", fileExactName,"Remove");
//		commonPage.SelectProfileSubMenuValue(driver, "Sign Out");
//		loginPage.loginIntoApp(driver,customUrlDataObj.getCustomUrlOwnerEmail(),customUrlDataObj.getCustomUrlOwnerPwd());
//		softAssert.assertAll();
//		ReportListener.logToReport("Verified createStatusFromOwner() Tests");	
//		log.info("createStatusFromOwner() Test Completed");
//	}
//
//	@Test(description="Verify that user is able to create folder Share template or not",priority=2)
//	public void CreateFolderShareTemplateAndVerifyMailData() throws Exception {
//		log.info("CreateFolderShareTemplateAndVerifyMailData() Test Started");
//		softAssert = new SoftAssert();	
//		String sharedNoteMsg=testDataObj.getFolderSharedNoteMsg();
//		String folderTemplate=testDataObj.getFolderTemplate();
//		String templateName="Owner"+testDataObj.getFolderTemplateName();
//		String templateSubject="Owner"+testDataObj.getFolderTemplateSubject();
//		String folderOpenBtn=testDataObj.getTempFolderOpnBtn();
//		String mailBodyFolderName=testDataObj.getTempBodyFolderNameText();
//		String mailBodyFolderBtn=testDataObj.getTempBodyFolderOpnBtnText();
//
//		//		loginPage.loginIntoApp(driver,customUrlDataObj.getCustomUrlOwnerEmail(),customUrlDataObj.getCustomUrlOwnerPwd());
//		fileOperations.updateValueToPropertyFile(fileConfigPath, "companyName"," ");
//		commonPage.WaitForLogo(driver);
//		commonPage.SelectProfileSubMenuValue(driver, "My Profile");
//		String SenderUserName=commonPage.getProfileName(driver);
//
//		//Create Template
//		commonPage.SelectSideBarMenu(driver, "Mail Templates");
//		templatePage.clickNewTemplateBtn(driver);
//		templatePage.SelectTemplateType(driver,folderTemplate);
//		templatePage.enterTemplateName(driver, templateName);
//		templatePage.enterTemplateSubject(driver, templateSubject);
//		ArrayList<String> expectedValues = new ArrayList<String>(Arrays.asList(mailBodyFolderName,mailBodyFolderBtn,mailBodyLogo,mailBodyShareBy,mailBodySiteName,mailBodyUserName));	
//		templatePage.clickOnTemplateBodyOptionList(driver, expectedValues);
//		templatePage.clickOnSaveBtn(driver);
//		commonPage.pageRefresh(driver);
//	//	commonPage.SelectSideBarMenu(driver, "Mail Templates");
//		commonPage.hardWait(2000);
////		//verify template Data
////		ArrayList<String> headerValues = new ArrayList<String>(Arrays.asList("Name","Subject"));	
////		List<String> actualData=commonPage.getTableData(driver,headerValues);
////		ArrayList<String> expectedData = new ArrayList<String>(Arrays.asList(templateName,templateSubject));
////		softAssert.assertEquals(actualData, expectedData,"Folder Template Data is not Same as Expected");
//		String pageTitle=driver.getTitle();
//		commonPage.SelectProfileSubMenuValue(driver, "Sign Out");
//		fileOperations.updateValueToPropertyFile(fileConfigPath, "companyName",pageTitle);
//
//		loginPage.loginIntoApp(driver, customUrlDataObj.getCustomUrlUser1(), customUrlDataObj.getCustomUrlUserPwd());
//		commonPage.SelectSideBarMenu(driver, "My Documents");
//		String cNameUserSiteName=driver.getTitle();
//		softAssert.assertEquals(cNameUserSiteName,pageTitle,"Custom Url User's Site name is diffrent From Owner's Site Name");
//		commonPage.clickOnNewButton(driver);
//		commonPage.SelectNewBtnMenuValue(driver, "Folder");
//		commonPage.enterName(driver, createfolderName);
//		folderActionPage.clickOnCreateBtn(driver);
//		commonPage.SelectSideBarMenu(driver, "My Documents");
//		folderActionPage.rightClickOnFolderName(driver, createfolderName);
//		commonPage.SelectMenuValue(driver, "Share");
//		folderActionPage.enterInviteeName(driver,customUrlDataObj.getCustomUrlUser2());
//		folderActionPage.clickOninvitePeopleHeading(driver);
//		folderActionPage.enterSharedNote(driver, sharedNoteMsg);
//		folderActionPage.clickOnShareBtn(driver);
//		folderActionPage.clickOnDoneBtn(driver);
//		commonPage.SelectProfileSubMenuValue(driver, "Sign Out");
//
//		//login with invitee Account and get user name
//		loginPage.loginIntoApp(driver, customUrlDataObj.getCustomUrlUser2(), customUrlDataObj.getCustomUrlUserPwd());
//		commonPage.SelectProfileSubMenuValue(driver, "My Profile");
//		String cNameUserSiteName2=driver.getTitle();
//		softAssert.assertEquals(cNameUserSiteName2,pageTitle,"Custom Url User's Site name is diffrent From Owner's Site Name");
//		String ReceiverUserName=commonPage.getProfileName(driver);
//		commonPage.SelectProfileSubMenuValue(driver, "Sign Out");
//
//		//login with user and delete the template
//		loginPage.loginIntoApp(driver,customUrlDataObj.getCustomUrlOwnerEmail(),customUrlDataObj.getCustomUrlOwnerPwd());
//		commonPage.SelectSideBarMenu(driver, "Mail Templates");
//		templatePage.clickDeleteIcon(driver, templateName);
//		folderActionPage.clickOnOKBtn(driver);
//
//
//		String[] actualMailData=templatePage.getMailBody(driver, customUrlDataObj.getCustomUrlUser2(), gmailPwd, templateSubject,createfolderName);		
//		String [] expectedMailData= {createfolderName,folderOpenBtn,applogo,SenderUserName,pageTitle,ReceiverUserName};
//		for(int i=0;i<expectedMailData.length;i++) {
//			softAssert.assertTrue(actualMailData[i].contains(expectedMailData[i]),expectedMailData[i]+" Data is not Same As Expected");
//			System.out.println(actualMailData[i]);
//			System.out.println(expectedMailData[i]);
//		}
//		softAssert.assertAll();
//		ReportListener.logToReport("Verified CreateFolderShareTemplateAndVerifyMailData Tests");	
//		log.info("CreateFolderShareTemplateAndVerifyMailData()Test Completed");
//	}
//
//
//}
