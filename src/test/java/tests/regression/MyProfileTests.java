package tests.regression;

import java.io.File;
import java.io.IOException;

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
import pages.FileActionsPage;
import pages.LoginPage;
import pages.MyProfilePage;
import pages.PreviewPage;
import testData.TestData;
import utils.FileOperations;

public class MyProfileTests {
	SoftAssert softAssert;
	Logger log=null;
	public RemoteWebDriver driver;
	public DriverFactory driverFactory;

	Constants constants = new Constants();
	FileOperations fileOperations = new FileOperations();
	TestData testDataObj= new TestData();
	CommonPage commonPage= new CommonPage();
	LoginPage loginPage=new LoginPage();
	MyProfilePage myProfilePage=new MyProfilePage();
	FileActionsPage fileActionsPage= new FileActionsPage();
	PreviewPage previewPage=new PreviewPage();


	String loginEmail=testDataObj.getUserLoginEmail();
	String loginpassword=testDataObj.getLoginPassword();
	String newPassword=testDataObj.getNewPassword();
	String randString=commonPage.generateRndmString(driver);

	String testDataFile = System.getProperty("user.dir")+ File.separator + "testdata" + File.separator;
	String srcFolder = System.getProperty("user.dir") + File.separator + "src/main/java"; 
	String folderName = "testData";
	String testDataPropertyFile = "testData.properties";
	String fileConfigPath = srcFolder + File.separator + folderName + File.separator + testDataPropertyFile;

	//Bulk data file Path
	String fileAttachmentPath=System.getProperty("user.dir")+File.separator +"bulkData"+File.separator;
	int randInt=commonPage.generateRndmInt(driver);

	String pdfFile=testDataObj.getPdfFile();


	@BeforeClass(alwaysRun = true)
	public void loginIntoApp() throws Exception 
	{
		log = Logger.getLogger(MyProfileTests.class);
		PropertyConfigurator.configure(constants.CONFIG_LOG4J_FILE_PATH);
		this.driverFactory = new DriverFactory();
		this.driver = DriverFactory.getDriver();
		DriverFactory.setDriverFactory(this.driverFactory);
		this.driver.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		log.info("URL is entered in browser");
		loginPage.loginIntoApp(driver, loginEmail, loginpassword);

	}

	@Test(description="verify that User is able to Update profile or not",priority=1)
	public void UpdateProfile() throws InterruptedException {
		log.info("UpdateProfile() Test Started");
		softAssert = new SoftAssert();
		String userName=testDataObj.getUserName();
		commonPage.WaitForLogo(driver);
		myProfilePage.SelectProfileSubMenuValue(driver, "My Profile");
		String actualPageHeading=commonPage.getPageHeading(driver);
		softAssert.assertEquals(actualPageHeading, "User Details","Page heading is not same as expected");
		commonPage.hardWait(2000);

		//Verify Email Id
		String actualEmailId=myProfilePage.getEmailID(driver);
		softAssert.assertEquals(actualEmailId, loginEmail, "Email Id Is not Same As Expected");
		myProfilePage.clickOnEditBtn(driver);
		myProfilePage.enterUserName(driver, userName);
		myProfilePage.clickOnUpdateBtn(driver);
		String actualSuccessfullMsg=commonPage.getFlashMsg(driver);
		String expectedSuccesfullMsg=testDataObj.getExpectedProfileUpdatedMsg();
		softAssert.assertEquals(actualSuccessfullMsg, expectedSuccesfullMsg, "Profile Updated Succesfully Msg is not As Expected");

		//verify Updated user Name
		String actualUserName=commonPage.getProfileName(driver);
		softAssert.assertEquals(actualUserName, userName, "User Name Is not As Updated");
		//		String status=myProfilePage.IsCheckBoxChecked(driver);
		//		softAssert.assertEquals(status,"true","CheckBox is not checked");	
		softAssert.assertAll();
		//		ReportListener.logToReport("Verified UpdateProfile() Tests");	
		log.info("UpdateProfile() Test Completed");
	}


	//@Test(description="Open Proofing Window In Same Tab",priority=2)
	public void openPreviewWindowInSameTab() throws InterruptedException {
		log.info("openPreviewWindowInSameTab() Test Started");
		softAssert = new SoftAssert();
		String	fileExactName=pdfFile.trim().split("\\.")[0];	
		commonPage.WaitForLogo(driver);
		myProfilePage.SelectProfileSubMenuValue(driver, "My Profile");
		String actualPageHeading=commonPage.getPageHeading(driver);
		softAssert.assertEquals(actualPageHeading, "User Details","Page heading is not same as expected");		
		//	myProfilePage.clickOnNoNewTabCheckBox(driver);
		//	myProfilePage.clickOnUpdateBtn(driver);
		commonPage.pageRefresh(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath, pdfFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath, pdfFile);
		String actualFilesName=fileActionsPage.getFileName(driver, pdfFile);
		softAssert.assertTrue(actualFilesName.contains(fileExactName),"File is not Uploaded");	
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver,fileExactName,"Preview");
		int actualWindowSize=commonPage.getWindowsCount(driver);
		System.out.println("size"+actualWindowSize);
		previewPage.switchToIframeById(driver,"proof");
		previewPage.clickOnCloseProofBtn(driver);
		softAssert.assertEquals(actualWindowSize,1,"Proof is not Opened in Same Tab");
		previewPage.switchOutFromIframe(driver);
		//		commonPage.deleteUploadedFile(driver, "My Documents",pdfFile,"Remove");
		softAssert.assertAll();
		//ReportListener.logToReport("Verified openPreviewWindowInSameTab() Tests");	
		log.info("openPreviewWindowInSameTab() Test Completed");
	}

	
	//@Test(description="Open Proofing Window in New Tab",priority=3)

	public void openPreviewWindowInNewTab() throws InterruptedException {
		log.info("openPreviewWindowInNewTab() Test Started");
		softAssert = new SoftAssert();
		String	fileExactName=pdfFile.trim().split("\\.")[0];	
		commonPage.WaitForLogo(driver);
		myProfilePage.SelectProfileSubMenuValue(driver, "My Profile");
		String actualPageHeading=commonPage.getPageHeading(driver);
		softAssert.assertEquals(actualPageHeading, "User Details","Page heading is not same as expected");		
		//		myProfilePage.clickOnNewTabCheckbox(driver);
		//		myProfilePage.clickOnUpdateBtn(driver);
		commonPage.pageRefresh(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath, pdfFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath, pdfFile);
		String actualFilesName=fileActionsPage.getFileName(driver, pdfFile);
		softAssert.assertTrue(actualFilesName.contains(fileExactName),"File is not Uploaded");	
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, fileExactName, "Preview");
		int actualWindowSize=commonPage.getWindowsCount(driver);
		commonPage.switchWindows(driver,1);
		commonPage.closeCurrentWindow(driver);
		commonPage.switchWindows(driver,0);
		softAssert.assertEquals(actualWindowSize,2,"Proof is not Opened in New Tab");
		//	commonPage.deleteUploadedFile(driver, "My Documents",pdfFile,"Remove");
		softAssert.assertAll();
		ReportListener.logToReport("Verified openPreviewWindowInNewTab() Tests");	
		log.info("openPreviewWindowInNewTab() Test Completed");
	}



	//@Test(description="Verify that User is able to Change Password Or not",priority=4)
	public void changePasswordFromMyProfileSection() throws ConfigurationException, IOException {
		log.info("changePasswordFromMyProfileSection() Test Started");
		softAssert = new SoftAssert();	

		String invalidPassword=testDataObj.getInvalidPassword();
		String expectedInvalidLengthMsg=testDataObj.getExpectedInvalidPwdLengthMsg();
		String expectedInvalidPwdMsg=testDataObj.getExpectedInvalidPwdMsg();
		String expectedSuccessfullMsg=testDataObj.expectedPwdChangedMsg();



		commonPage.WaitForLogo(driver);
		myProfilePage.SelectProfileSubMenuValue(driver, "My Profile");

		//verify page heading
		String actualPageHeading=commonPage.getPageHeading(driver);
		softAssert.assertEquals(actualPageHeading,"User Details","Page heading is not same as expected");
		myProfilePage.enterCurrentPassword(driver,loginpassword);
		myProfilePage.enterNewPassword(driver, newPassword+randString);
		myProfilePage.enterConfirmPassword(driver, loginpassword);
		myProfilePage.clickOnSaveBtn(driver);
		//verify Password does not Match Msg
		String actualInvalidPwdMsg=myProfilePage.getInvalidPwdMsg(driver);
		softAssert.assertEquals(actualInvalidPwdMsg, expectedInvalidPwdMsg,"Password did not matched Msg is not same as expected");
		myProfilePage.enterNewPassword(driver, invalidPassword);
		myProfilePage.enterConfirmPassword(driver, invalidPassword);
		myProfilePage.clickOnSaveBtn(driver);

		//verify Invalid Password length Msg
		String actualInvalidlengthMsg=myProfilePage.getInvalidPwdLengthMsg(driver);
		softAssert.assertEquals(actualInvalidlengthMsg, expectedInvalidLengthMsg,"Invalid Password Length Msg is not same as expected");

		myProfilePage.enterNewPassword(driver, newPassword);
		myProfilePage.enterConfirmPassword(driver, newPassword);
		myProfilePage.clickOnSaveBtn(driver);	

		String actualSuccessfullMsg=commonPage.getFlashMsg(driver);
		softAssert.assertEquals(actualSuccessfullMsg,expectedSuccessfullMsg, "Password Changed Successfull Msg is not same as expected");
		//		fileOperations.updateValueToPropertyFile(fileConfigPath, "loginPassword"," ");
		//		myProfilePage.clickOnOkBtn(driver);
		myProfilePage.SelectProfileSubMenuValue(driver, "Logout");
		fileOperations.updateValueToPropertyFile(fileConfigPath, "loginPassword", newPassword);
		loginPage.enterUserEmail(driver, loginEmail);
		loginPage.enterPassword(driver, newPassword);
		loginPage.ClickOnSubmitBtn(driver);
		commonPage.WaitForLogo(driver);
		softAssert.assertEquals(loginPage.IsLogoDisplayed(driver), true,"QuickReviewer Logo is not displayed");
		myProfilePage.SelectProfileSubMenuValue(driver, "Logout");
		softAssert.assertAll();
		//		ReportListener.logToReport("Verified changePasswordFromMyProfileSection Tests");	
		log.info("changePasswordFromMyProfileSection()Test Completed");
	}

	
	@Test(description="Verify that User is able to add and edit billing address",priority=5)
	public void addBillingAddressInProfileSection() throws ConfigurationException, IOException {
		log.info("addBillingAddressInProfileSection() Test Started");
		softAssert = new SoftAssert();	

		String billingAddress=testDataObj.getExpectedBillBoxAddTxt();
		String expectedSuccessfullMsg=testDataObj.getAddressChangeTxt();
		String invalidBillAddress=testDataObj.getInvalidAddressTxt();
		String expectedAlertBoxMsg=testDataObj.getInvalidAlertTxt();

		commonPage.WaitForLogo(driver);
		myProfilePage.SelectProfileSubMenuValue(driver, "My Profile");

		//verify page heading
		String actualPageHeading=commonPage.getPageHeading(driver);
		softAssert.assertEquals(actualPageHeading,"User Details","Page heading is not same as expected");
		String actualBillingBoxHeading=myProfilePage.getBillingBoxHeading(driver);
		softAssert.assertEquals(actualBillingBoxHeading,"Billing Address", "Billingbox heading is not same as expected");
		//verify user is not bale to add invalid billing address
		myProfilePage.clickOnBillBoxEditBtn(driver);
		myProfilePage.enterbillingAdress(driver, invalidBillAddress);
		String actualSuccessfullMsg=myProfilePage.getInvalidAddressMsg(driver);
		softAssert.assertEquals(actualSuccessfullMsg,expectedAlertBoxMsg, "invalid Billing Adress alert Msg is not same as expected");

		//verify user is able to add billing address  
		commonPage.pageRefresh(driver);
		myProfilePage.clickOnBillBoxEditBtn(driver);
		myProfilePage.enterbillingAdress(driver, billingAddress);
		myProfilePage.clickOnSaveBtn(driver);
		String actualSuccessfullMsg1=commonPage.getFlashMsg(driver);
		softAssert.assertEquals(actualSuccessfullMsg1,expectedSuccessfullMsg, "Billing Adress added Successfull Msg is not same as expected");

		//verify user is able to edit billing Address
		myProfilePage.clickOnBillBoxEditBtn(driver);
		myProfilePage.enterbillingAdress(driver, billingAddress+randInt);
		myProfilePage.clickOnSaveBtn(driver);
		String actualSuccessfullMsg2=commonPage.getFlashMsg(driver);
		softAssert.assertEquals(actualSuccessfullMsg2,expectedSuccessfullMsg, "Billing2 Adress added Successfull Msg is not same as expected");
		softAssert.assertAll();
		//ReportListener.logToReport("Verified changePasswordFromMyProfileSection Tests");	
		log.info("addBillingAddressInProfileSection()Test Completed");
	}

	@AfterClass (alwaysRun = true)
	public void tearDown() 
	{
		this.driver.quit();
		this.driver = null;
	}

}
