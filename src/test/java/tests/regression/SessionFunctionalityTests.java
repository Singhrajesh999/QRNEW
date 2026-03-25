package tests.regression;

import java.io.File;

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
import pages.VideoProofingPage;
import testData.TestData;
import utils.FileOperations;

public class SessionFunctionalityTests {
	SoftAssert softAssert;
	Logger log=null;
	public RemoteWebDriver driver;
	public DriverFactory driverFactory;

	Constants constants = new Constants();
	FileOperations fileOperations = new FileOperations();
	TestData testDataObj= new TestData();
	CommonPage commonPage= new CommonPage();
	LoginPage loginPage=new LoginPage();
	FileActionsPage fileActionsPage=new FileActionsPage();
	MyProfilePage myProfilePage= new MyProfilePage();
	VideoProofingPage videoProofingPage= new VideoProofingPage();
	FolderActionPage folderActionPage= new FolderActionPage();

	int randInt=commonPage.generateRndmInt(driver);
	String loginEmail=testDataObj.getUserLoginEmail();
	String loginpassword=testDataObj.getLoginPassword();

	String pdfFile=testDataObj.getPdfFile();
	String videoFile=testDataObj.getVideoFile();

	String fileExactName;

	//Bulk data file Path
	String fileAttachmentPath=System.getProperty("user.dir")+File.separator +"bulkData"+File.separator;

	@BeforeClass(alwaysRun = true)
	public void loginIntoApp() throws Exception 
	{
		log = Logger.getLogger(SearchTests.class);
		PropertyConfigurator.configure(constants.CONFIG_LOG4J_FILE_PATH);
		this.driverFactory = new DriverFactory();
		this.driver = DriverFactory.getDriver();
		DriverFactory.setDriverFactory(this.driverFactory);
		this.driver.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		log.info("URL is entered in browser");
		loginPage.loginIntoApp(driver, loginEmail, loginpassword);
	}

	@Test(description="Verify that User is not able to Access File Using Proofing URL",priority=1)
	public void verifyUserCannotAccessFileUsingProofingURL() throws InterruptedException {
		log.info("verifyUserCannotAccessFileUsingProofingURL() Test Started");
		softAssert = new SoftAssert();	
		commonPage.WaitForLogo(driver);
		fileExactName=pdfFile.trim().split("\\.")[0];	

		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath, pdfFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,pdfFile);
		String actualFilesName=fileActionsPage.getFileName(driver, pdfFile);
		softAssert.assertTrue(actualFilesName.contains(fileExactName),"File is not Uploaded");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, fileExactName, "Preview");
		commonPage.waitForInvisibilityOfLoader(driver);
		fileActionsPage.switchWindows(driver, 1);
		String proofingWindowUrl=driver.getCurrentUrl();
		fileActionsPage.closeCurrentWindow(driver);
		fileActionsPage.switchWindows(driver,0);
		myProfilePage.SelectProfileSubMenuValue(driver,"Logout");
		driver.get(proofingWindowUrl);
		String actualAlertBoxBodyTxt=videoProofingPage.getLoginAlertBoxBodyText(driver);
		softAssert.assertTrue(actualAlertBoxBodyTxt.contains(testDataObj.getExpectedLoginAlertBoxBodyTxt()),"Alert Box Msg is not Same As Expected.");
		videoProofingPage.clickOnAlertBoxOKBtn(driver);
		fileActionsPage.hardWait(3000);
//		softAssert.assertTrue(videoProofingPage.IsProofingLoaderDisplayed(driver),"Proofing Window Actions Are Not Disabled");
		driver.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driver, loginEmail, loginpassword);
		commonPage.WaitForLogo(driver);
		fileActionsPage.deleteUploadedFile(driver,pdfFile, "Remove");
		softAssert.assertAll();
//		ReportListener.logToReport("Verified verifyUserCannotAccessFileUsingProofingURL() Tests");	
		log.info("verifyUserCannotAccessFileUsingProofingURL() Test Completed");
	}

	@Test(description="Verify that User is not able to Access File On Proofing Window If Account is Logout",priority=2)
	public void verifyUserCanNotAccessProofingWindowIfAccountIsLogOut() throws InterruptedException {
		log.info("verifyUserCanNotAccessProofingWindowIfAccountIsLogOut() Test Started");
		softAssert = new SoftAssert();	
		commonPage.WaitForLogo(driver);
		fileExactName=videoFile.trim().split("\\.")[0];	

		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath, videoFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,videoFile);
		String actualFilesName=fileActionsPage.getFileName(driver, videoFile);
		softAssert.assertTrue(actualFilesName.contains(fileExactName),"File is not Uploaded");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, fileExactName, "Preview");
		fileActionsPage.switchWindows(driver, 1);
		videoProofingPage.IsFreeHandToolDisplayed(driver);
		fileActionsPage.switchWindows(driver,0);
		myProfilePage.SelectProfileSubMenuValue(driver, "Logout");
		fileActionsPage.switchWindows(driver, 1);
		fileActionsPage.hardWait(15000);
		String actualAlertBoxBodyTxt=videoProofingPage.getLoginAlertBoxBodyText(driver);
		System.out.println(actualAlertBoxBodyTxt);
		softAssert.assertTrue(actualAlertBoxBodyTxt.contains(testDataObj.getExpectedLoginAlertBoxBodyTxt()),"Alert Box Msg is not Same As Expected.");
		fileActionsPage.switchWindows(driver,0);
		driver.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driver, loginEmail, loginpassword);
		commonPage.WaitForLogo(driver);
		fileActionsPage.deleteUploadedFile(driver,videoFile, "Remove");
		softAssert.assertAll();
//		ReportListener.logToReport("Verified verifyUserCanNotAccessProofingWindowIfAccountIsLogOut() Tests");	
		log.info("verifyUserCanNotAccessProofingWindowIfAccountIsLogOut() Test Completed");
	}

	@Test(description="Verify that User is able to Access File Shareable links On Incognito window",priority=3)
	public void verifyUserIsAbleToAccessFileShareableLinkInIncognitoWindow() throws InterruptedException {
		log.info("verifyUserIsAbleToAccessFileShareableLinkInIncognitoWindow() Test Started");
		softAssert = new SoftAssert();	
		commonPage.WaitForLogo(driver);
		fileExactName=videoFile.trim().split("\\.")[0];	

		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath, videoFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,videoFile);
		String actualFilesName=fileActionsPage.getFileName(driver, videoFile);
		softAssert.assertTrue(actualFilesName.contains(fileExactName),"File is not Uploaded");
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, videoFile, "Share");
		folderActionPage.clickOnDisableDownloadCheckBox(driver);
		String actualCopyLink=folderActionPage.getShareLinkText(driver);
		folderActionPage.clickOnCancelBtn(driver);
		folderActionPage.clickOnDoneBtn(driver);
		myProfilePage.SelectProfileSubMenuValue(driver, "Logout");
		
		RemoteWebDriver driverIncognito1=folderActionPage.openNewIncognitoTab();
		driverIncognito1.get(actualCopyLink);
		folderActionPage.switchWindows(driverIncognito1,1);
		videoProofingPage.enterAnonymousName(driverIncognito1, testDataObj.getUserName());
		videoProofingPage.clickOnStartReviewingBtn(driverIncognito1);
		softAssert.assertTrue(videoProofingPage.IsCommentIconDisplayed(driverIncognito1), "comment icon is not displayed");
		softAssert.assertTrue(videoProofingPage.IsStickyNoteIconDisplayed(driverIncognito1),"Sticky Note icon is not displayed");
		softAssert.assertTrue(videoProofingPage.IsDownloadBtnDisplayed(driverIncognito1),"Download Option is Not Disabled");
		folderActionPage.closeCurrentWindow(driverIncognito1);
		
		driver.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		loginPage.loginIntoApp(driver, loginEmail, loginpassword);
		commonPage.WaitForLogo(driver);
		fileActionsPage.deleteUploadedFile(driver,videoFile, "Remove");
		softAssert.assertAll();
//		ReportListener.logToReport("Verified verifyUserIsAbleToAccessFileShareableLinkInIncognitoWindow() Tests");	
		log.info("verifyUserIsAbleToAccessFileShareableLinkInIncognitoWindow() Test Completed");
	}
	
	@AfterClass (alwaysRun = true)
	public void tearDown() 
	{
		this.driver.quit();
		this.driver = null;
	}
}
