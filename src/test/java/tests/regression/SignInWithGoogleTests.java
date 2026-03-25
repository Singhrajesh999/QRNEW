package tests.regression;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.openqa.selenium.WebElement;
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
import pages.SignInWithGooglePage;
import testData.TestData;
import utils.FileOperations;

public class SignInWithGoogleTests {

	SoftAssert softAssert;
	Logger log=null;
	public RemoteWebDriver driver;
	public DriverFactory driverFactory;

	Constants constants = new Constants();
	FileOperations fileOperations = new FileOperations();
	TestData testDataObj= new TestData();
	CommonPage commonPage= new CommonPage();	
	SignInWithGooglePage signInWithGooglePage = new SignInWithGooglePage();
	LoginPage loginPage= new LoginPage();

	@BeforeClass(alwaysRun = true)
	public void loginIntoApp() throws Exception 
	{
		log = Logger.getLogger(SignInWithGoogleTests.class);
		PropertyConfigurator.configure(constants.CONFIG_LOG4J_FILE_PATH);
		this.driverFactory = new DriverFactory();
		this.driver = DriverFactory.getDriver();
		DriverFactory.setDriverFactory(this.driverFactory);
		this.driver.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		log.info("URL is entered in browser");
	}


	@Test(description="Login with Valid credentials on Google")
	public void loginOnGoogleWithValidCredentials() {
		log.info("loginOnGoogleWithValidCredentials() Test Started");
		softAssert = new SoftAssert();	
		signInWithGooglePage.clickOnSignInWithGoogleButton(driver);
		commonPage.switchWindows(driver, 1);

		signInWithGooglePage.enterEmailAddressInGoogle(driver,"qrtest00@gmail.com");


		//signInWithGooglePage.enterEmailAddressInGoogle(driver,fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "gmailSignInAccountEmail"));
		signInWithGooglePage.clickOnEmailNextBtn(driver);
		commonPage.hardWait(3500);
		signInWithGooglePage.enterPasswordInGoogle(driver,testDataObj.getGmailPwd());
		signInWithGooglePage.clickOnPwdNextBtn(driver);
		commonPage.hardWait(3500);
		commonPage.switchWindows(driver, 0);
		commonPage.hardWait(7000);
		/*commonPage.WaitForLogo(driver);
		int logoSize = commonPage.getLogoCount(driver);
		softAssert.assertEquals(logoSize, 1, "Logo Size doesnt matched");
		String actualText = commonPage.getMyDocumentsText(driver);
		softAssert.assertEquals(actualText, "MY DOCUMENTS");		
		 */softAssert.assertAll();
		 //ReportListener.logToReport("Verified loginOnGoogleWithValidCredentials() Tests");	
		 log.info("loginOnGoogleWithValidCredentials() Test Completed");
	}

	//@AfterClass (alwaysRun = true)
	public void tearDown() 
	{
		this.driver.quit();
		this.driver = null;
	}

}
