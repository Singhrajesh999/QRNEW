package tests.regression;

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
import pages.LoginPage;
import pages.MyProfilePage;
import testData.TestData;
import utils.FileOperations;

public class LoginTests {
	SoftAssert softAssert;
	Logger log=null;
	public RemoteWebDriver driver;
	public DriverFactory driverFactory;


	Constants constants = new Constants();
	FileOperations fileOperations = new FileOperations();
	TestData testDataObj= new TestData();
	LoginPage loginPage=new LoginPage();
	CommonPage commonPage= new CommonPage();
	MyProfilePage myProfilePage=new MyProfilePage();

	@BeforeClass(alwaysRun = true)
	public void loginIntoApp() throws Exception 
	{
		log = Logger.getLogger(LoginTests.class);
		PropertyConfigurator.configure(constants.CONFIG_LOG4J_FILE_PATH);
		this.driverFactory = new DriverFactory();
		this.driver = DriverFactory.getDriver();
		DriverFactory.setDriverFactory(this.driverFactory);
		this.driver.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		log.info("URL is entered in browser");
	}

	@Test(description="Login into App")
	public void LoginIntoApp() {
		log.info("LoginIntoApp() Test Started");
		softAssert = new SoftAssert();
		String invalidFormatEmail=testDataObj.getInvalidUserEmail();
		String loginEmail=testDataObj.getUserLoginEmail();
		String loginpassword=testDataObj.getLoginPassword();
		String invalidPassword=testDataObj.getPassword();
		String expectedInvalidemailErrorMsg=testDataObj.getExpectedInvalidEmailErrorMsg();
		String expectedInvalidPasswordErrorMsg=testDataObj.getExpectedInvalidPasswordErrorMsg();
		String actualText=loginPage.getFormHeading(driver);
		String expectedLoginText=testDataObj.getExpectedSignInPageTxt();

		softAssert.assertEquals(actualText, expectedLoginText,"Sign In Text Is Not Same As Expected");
		loginPage.ClickOnSubmitBtn(driver);
		List<String> actualErrorMsg=loginPage.getAllFieldsErrorMsgs(driver);
		ArrayList<String> expectedErrorMsg = new ArrayList<String>(Arrays.asList("Email is required.","Password is required."));
		softAssert.assertEquals(actualErrorMsg, expectedErrorMsg,"field Required Msgs Are Not Same As Expected");


		loginPage.enterUserEmail(driver, invalidFormatEmail);
		loginPage.enterPassword(driver, loginpassword);
		loginPage.ClickOnSubmitBtn(driver);
		softAssert.assertEquals(loginPage.getValidationMsg(driver),
				expectedInvalidemailErrorMsg,"(Invalid Email Error Msg Is Not Same As Expected");
		loginPage.enterUserEmail(driver, loginEmail);
		loginPage.enterPassword(driver, invalidPassword);
		loginPage.ClickOnSubmitBtn(driver);
		String actualInvalidPasswordErrorMsg=loginPage.getAlertErrorMsg(driver); 
		softAssert.assertEquals(actualInvalidPasswordErrorMsg, expectedInvalidPasswordErrorMsg,"Invalid Password Error Msg Is Not Same As Expected");	
		commonPage.pageRefresh(driver);
		loginPage.enterUserEmail(driver, loginEmail);
		loginPage.enterPassword(driver, loginpassword);
		loginPage.ClickOnSubmitBtn(driver);
		softAssert.assertEquals(loginPage.IsLogoDisplayed(driver), true,"QuickReviewer Logo is not displayed");
		//verify page heading
		String actualPageHeading=commonPage.getPageHeading(driver);
		softAssert.assertEquals(actualPageHeading,testDataObj.getExpectedMyDocumentsPageHeadingTxt(),"Page is not Redirected to my Documents Page.");
		myProfilePage.SelectProfileSubMenuValue(driver, "Logout");
		softAssert.assertAll();
		//ReportListener.logToReport("Verified LoginWithValidCredentials Tests");	
		log.info("LoginIntoApp() Test Completed");

	}

	@AfterClass (alwaysRun = true)
	public void tearDown() 
	{
		this.driver.quit();
		this.driver = null;
	}

}
