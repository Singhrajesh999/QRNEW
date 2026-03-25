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
import pages.SignUpPage;
import testData.TestData;
import utils.FileOperations;
import utils.GenericMethods;

public class SignUpTests {
	SoftAssert softAssert;
	Logger log=null;
	public RemoteWebDriver driver;
	public DriverFactory driverFactory;


	String testDataFile = System.getProperty("user.dir")+ File.separator + "testdata" + File.separator;
	CommonPage commonPage = new CommonPage();


	String srcFolder = System.getProperty("user.dir") + File.separator + "src/main/java"; 
	String folderName = "testData";
	String testDataPropertyFile = "testData.properties";
    String fileConfigPath = srcFolder + File.separator + folderName + File.separator + testDataFile;
	
	Constants constants = new Constants();
	FileOperations fileOperations = new FileOperations();
	GenericMethods genericMethods= new GenericMethods();
	TestData testDataObj= new TestData();
	SignUpPage signUpPage= new SignUpPage();
	
	int randInt=genericMethods.generateRandomNumber(4);
	
	
	
	@BeforeClass(alwaysRun = true)
	public void loginIntoApp() throws Exception 
	{
		log = Logger.getLogger(SignUpTests.class);
		PropertyConfigurator.configure(constants.CONFIG_LOG4J_FILE_PATH);
		this.driverFactory = new DriverFactory();
		this.driver = DriverFactory.getDriver();
		DriverFactory.setDriverFactory(this.driverFactory);
		driver.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		log.info("URL is entered in browser");
	}
	
	@Test(description="Registration On App",priority=1)
	public void SignUp() throws ConfigurationException, IOException {
		log.info("SignUp() Test Started");
		softAssert = new SoftAssert();
		String userName=testDataObj.getUserName();
		String userEmail="automationprojectqa"+randInt+"@gmail.com";
		String password=testDataObj.getPassword();
		
		signUpPage.ClickOnHeaderLoginBtn(driver);
		commonPage.switchWindows(driver, 1);
		signUpPage.ClickOnSignUpLink(driver);
		signUpPage.enterUserName(driver, userName);
		signUpPage.enterUserEmail(driver, userEmail);
		signUpPage.enterPassword(driver, password);
		signUpPage.enterCPassword(driver, password);
		fileOperations.updateValueToPropertyFile(fileConfigPath, "userName", userEmail);
		signUpPage.ClickOnCaptchaCheckBox(driver);
		signUpPage.ClickOnSubmitBtn(driver);
		softAssert.assertAll();
		ReportListener.logToReport("Verified SignUp Tests");	
		log.info("SignUp() Test Completed");
	}
	
	
	@Test(description="Registration On App With Already Registe",priority=2)
	public void SignUpWithAlreadyRegisteredEmail() throws ConfigurationException, IOException {
		log.info("SignUpWithAlreadyRegisteredEmail() Test Started");
		softAssert = new SoftAssert();
		String userName=testDataObj.getUserName();
		String userEmail=testDataObj.getUserEmail();
		String password=testDataObj.getPassword();
		String expectedErrorMsg=testDataObj.getExpectedAlreadyRegisteredEmailMsg();
		
		signUpPage.ClickOnHeaderLoginBtn(driver);
		commonPage.switchWindows(driver, 1);
		signUpPage.ClickOnSignUpLink(driver);
		signUpPage.enterUserName(driver, userName);
		signUpPage.enterUserEmail(driver, userEmail);
		signUpPage.enterPassword(driver, password);
		signUpPage.enterCPassword(driver, password);
		fileOperations.updateValueToPropertyFile(fileConfigPath, "userName", userEmail);
		signUpPage.ClickOnCaptchaCheckBox(driver);
		signUpPage.ClickOnSubmitBtn(driver);
		String actualErrorMsg=signUpPage .getInvalidPasswordErrorMsg(driver);	
		softAssert.assertEquals(actualErrorMsg, expectedErrorMsg,"Error Msg is not same as expected.");
		softAssert.assertAll();
		ReportListener.logToReport("Verified SignUpWithAlreadyRegisteredEmail Tests");	
		log.info("SignUpWithAlreadyRegisteredEmail() Test Completed");
		
	}
	
	
	
	
	@AfterClass (alwaysRun = true)
	public void tearDown() 
	{
		this.driver.quit();
		this.driver = null;
	}

}
