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
import pages.ForgotPasswordPage;
import pages.LoginPage;
import pages.MyProfilePage;
import testData.TestData;
import utils.FileOperations;
import utils.ReadingEmails;

public class ForgotPasswordTests {

	SoftAssert softAssert;
	Logger log=null;
	public RemoteWebDriver driver;
	public DriverFactory driverFactory;


	Constants constants = new Constants();
	FileOperations fileOperations = new FileOperations();
	TestData testDataObj= new TestData();
	CommonPage commonPage= new CommonPage();
	LoginPage loginPage=new LoginPage();
	ForgotPasswordPage forgotPasswordPage= new ForgotPasswordPage();
	ReadingEmails readingEmails=new ReadingEmails();
	MyProfilePage myProfilePage=new MyProfilePage();

	String email=testDataObj.getUserLoginEmail();
	String randString=commonPage.generateRndmString(driver);

	String testDataFile = System.getProperty("user.dir")+ File.separator + "testdata" + File.separator;
	String srcFolder = System.getProperty("user.dir") + File.separator + "src/main/java"; 
	String folderName = "testData";
	String testDataPropertyFile = "testData.properties";
	String fileConfigPath = srcFolder + File.separator + folderName + File.separator + testDataPropertyFile;

	@BeforeClass(alwaysRun = true)
	public void loginIntoApp() throws Exception 
	{
		log = Logger.getLogger(ForgotPasswordTests.class);
		PropertyConfigurator.configure(constants.CONFIG_LOG4J_FILE_PATH);
		this.driverFactory = new DriverFactory();
		this.driver = DriverFactory.getDriver();
		DriverFactory.setDriverFactory(this.driverFactory);
		this.driver.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		log.info("URL is entered in browser");
	}

	@Test(description="Reset Password")
	public void ResetPassword() throws Exception {
		log.info("ResetPassword() Test Started");
		softAssert = new SoftAssert();
		String pwd=testDataObj.getNewPwd();
		String invalidPwd=testDataObj.getLoginPassword();
		String nonExistingEmailId=testDataObj.getNonExistingEmailId();
		String expectedInvalidemailErrorMsg=testDataObj.getNonExistingAccountErrorMsg();

		forgotPasswordPage.clickOnForgotPwdLink(driver);
		String actualPageHeading=forgotPasswordPage.getFormHeading(driver);
		softAssert.assertEquals(actualPageHeading,testDataObj.getForgotPwdPageHeading(),"Page Heading is not Same as Expected");
		forgotPasswordPage.clickOnSendBtn(driver);
		String actualErrorMsg=forgotPasswordPage.getValidationMsg(driver);
		softAssert.assertEquals(actualErrorMsg,testDataObj.getExpectedEmailRequiredMsg(),"Required Error Msg is not Same as Expected");

		forgotPasswordPage.enterEmail(driver, nonExistingEmailId);
		forgotPasswordPage.clickOnSendBtn(driver);
		String actualInvalidEmailErrorMsg=forgotPasswordPage.getAlertMsg(driver);
		softAssert.assertEquals(actualInvalidEmailErrorMsg, expectedInvalidemailErrorMsg,"Account Does'nt Exist Error Msg Is Not Same As Expected");
		commonPage.pageRefresh(driver);
		forgotPasswordPage.enterEmail(driver, email);
		forgotPasswordPage.clickOnSendBtn(driver);
		commonPage.hardWait(2000);
		String actualResetLinkSentMsg=forgotPasswordPage.getAlertMsg(driver);
		softAssert.assertEquals(actualResetLinkSentMsg,testDataObj.getExpectedLinkSuccesFullSentMsg()+" "+email+".","Password Reset Link Msg is not Same as Expected");

		String subject="You requested to reset your password";
		String link=readingEmails.getForgotPwdLink(subject);
		driver.get(link);
		commonPage.hardWait(2000);
		String actualHeading=forgotPasswordPage.getFormHeading(driver);
		softAssert.assertEquals(actualHeading,testDataObj.getResetPwdPageHeading(),"Page Heading is not Same as Expected");

		forgotPasswordPage.enterNewPwd(driver, pwd);
		forgotPasswordPage.enterConfirmPwd(driver, invalidPwd);
		forgotPasswordPage.clickOnSendBtn(driver);
		String actualInvalidPwdErrorMsg=forgotPasswordPage.getValidationMsg(driver);
		softAssert.assertEquals(actualInvalidPwdErrorMsg, testDataObj.getDiffPwdErrorMsg(),"Password did not Msg is not Same as Expected");


		forgotPasswordPage.enterNewPwd(driver, pwd+randString);
		forgotPasswordPage.enterConfirmPwd(driver, pwd+randString);
		forgotPasswordPage.clickOnSendBtn(driver);

		softAssert.assertEquals(forgotPasswordPage.getPwdSuccesfullyChangedMsg(driver),testDataObj.getExpectedPwdSuccesfullyChangedMsg(),"Password Successfully Changed Msg is not Same as Expected");
		fileOperations.updateValueToPropertyFile(fileConfigPath, "loginPassword"," ");
		fileOperations.updateValueToPropertyFile(fileConfigPath, "loginPassword", pwd+randString);
		forgotPasswordPage.clickOnBackToLoginBtn(driver);
		loginPage.enterUserEmail(driver, email);
		loginPage.enterPassword(driver, pwd+randString);
		loginPage.ClickOnSubmitBtn(driver);
		commonPage.WaitForLogo(driver);
		softAssert.assertEquals(loginPage.IsLogoDisplayed(driver), true,"QuickReviewer Logo is not displayed");
		myProfilePage.SelectProfileSubMenuValue(driver, "Logout");
		softAssert.assertAll();
		//ReportListener.logToReport("Verified ResetPassword() Tests");	
		log.info("ResetPassword() Test Completed");
	}


	//	@AfterClass (alwaysRun = true)
	public void tearDown() 
	{
		this.driver.quit();
		this.driver = null;
	}
}
