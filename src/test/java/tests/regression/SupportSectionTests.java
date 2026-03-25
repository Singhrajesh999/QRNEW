package tests.regression;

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
import pages.LoginPage;
import pages.SupportSectionPage;
import testData.TestData;
import utils.FileOperations;

public class SupportSectionTests {
	SoftAssert softAssert;
	Logger log=null;
	public RemoteWebDriver driver;
	public DriverFactory driverFactory;

	Constants constants = new Constants();
	FileOperations fileOperations = new FileOperations();
	TestData testDataObj= new TestData();
	CommonPage commonPage= new CommonPage();
	LoginPage loginPage=new LoginPage();
	SupportSectionPage supportSectionPage= new SupportSectionPage();

	String loginEmail=testDataObj.getUserLoginEmail();
	String loginpassword=testDataObj.getLoginPassword();

	String newPassword=testDataObj.getNewPassword();
	String subject=testDataObj.getSupportSubject();
	String comment=testDataObj.getSupportComment();



	@BeforeClass(alwaysRun = true)
	public void loginIntoApp() throws Exception 
	{
		log = Logger.getLogger(SupportSectionTests.class);
		PropertyConfigurator.configure(constants.CONFIG_LOG4J_FILE_PATH);
		this.driverFactory = new DriverFactory();
		this.driver = DriverFactory.getDriver();
		DriverFactory.setDriverFactory(this.driverFactory);
		this.driver.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		log.info("URL is entered in browser");
		loginPage.enterUserEmail(driver, loginEmail);
		loginPage.enterPassword(driver, loginpassword);
		loginPage.ClickOnSubmitBtn(driver);
	}

	@Test(description="verify that User is able to reset feedBack form or not",priority=1)
	public void ResetFeedBackForm() {
		log.info("ResetFeedBackForm() Test Started");
		softAssert = new SoftAssert();
		String subject=testDataObj.getSupportSubject();
		String comment=testDataObj.getSupportComment();

		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "Support / Feedback");
		softAssert.assertEquals(commonPage.getPageHeading(driver), "Support","Page heading is not same as expected");
		supportSectionPage.enterSubject(driver, subject);
		supportSectionPage.enterComment(driver, comment);
		supportSectionPage.clickOnResetBtn(driver);
		softAssert.assertFalse(supportSectionPage.IsValuePresentInSubjectField(driver, subject), "subject field values are not reset");
		softAssert.assertFalse(supportSectionPage.IsValuePresentInCommentField(driver, comment), "Comment field Values are not Reset.");
		softAssert.assertAll();
        commonPage.SelectSideBarMenu(driver, "My Documents");
//	    ReportListener.logToReport("Verified ResetFeedBackForm() Tests");	
		log.info("SendFeedBack() Test Completed");
	}

	@Test(description="verify that User is able to send feedback or not",priority=2)
	public void SendFeedBack() {
		log.info("SendFeedBack() Test Started");
		softAssert = new SoftAssert();
		commonPage.SelectSideBarMenu(driver, "Support / Feedback");
		supportSectionPage.enterSubject(driver, subject);
		supportSectionPage.enterComment(driver, comment);
		supportSectionPage.clickOnSendBtn(driver);
		softAssert.assertEquals(commonPage.getFlashMsg(driver), testDataObj.getExpectedFeedbackSendMsg(),"Feedback Send Succesfully Msg is not As Expected");
		softAssert.assertAll();
		//		ReportListener.logToReport("Verified SendFeedBack() Tests");	
		log.info("SendFeedBack() Test Completed");
	}

	@AfterClass (alwaysRun = true)
	public void tearDown() 
	{
		this.driver.quit();
		this.driver = null;
	}

}
