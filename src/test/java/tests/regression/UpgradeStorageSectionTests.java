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
import pages.LoginPage;
import pages.UpgradeStoragePage;
import testData.TestData;
import utils.FileOperations;

public class UpgradeStorageSectionTests {
	SoftAssert softAssert;
	Logger log=null;
	public RemoteWebDriver driver;
	public DriverFactory driverFactory;


	//Bulk data file Path
	String fileAttachmentPath=System.getProperty("user.dir")+File.separator +"bulkData"+File.separator;

	Constants constants = new Constants();
	FileOperations fileOperations = new FileOperations();
	TestData testDataObj= new TestData();
	CommonPage commonPage= new CommonPage();
	UpgradeStoragePage upgradeStoragePage= new UpgradeStoragePage();
	LoginPage loginPage=new LoginPage();

	String loginEmail=testDataObj.getUserLoginEmail();
	String loginPassword=testDataObj.getLoginPassword();

	String sharedNoteMsg=testDataObj.getFileSharedNoteMsg();
	String inviteeEmail=testDataObj.getInviteeEmail();

	@BeforeClass(alwaysRun = true)
	public void loginIntoApp() throws Exception 
	{
		log = Logger.getLogger(UpgradeStorageSectionTests.class);
		PropertyConfigurator.configure(constants.CONFIG_LOG4J_FILE_PATH);
		this.driverFactory = new DriverFactory();
		this.driver = DriverFactory.getDriver();
		DriverFactory.setDriverFactory(this.driverFactory);
		this.driver.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		log.info("URL is entered in browser");
		loginPage.enterUserEmail(driver, loginEmail);
		loginPage.enterPassword(driver, loginPassword);
		loginPage.ClickOnSubmitBtn(driver);
	}

	@Test(description="verify user is able to view plan page or not")
	public void VerifyUpgradeStoragePlansPage() {
		log.info("VerifyUpgradeStoragePlansPage() Test Started");
		softAssert = new SoftAssert();	
		commonPage.WaitForLogo(driver);
		String expectedPageText=testDataObj.getExpectedPlanPageText();
		upgradeStoragePage.clickOnUpgradeStorageLink(driver);

		//Verify Dialogue Container
		String actualHeading=commonPage.getDialogueContainerHeading(driver);
		softAssert.assertEquals(actualHeading,"Upgrade Storage","Dialouge Container Heading is Not Same As Expected");	

		upgradeStoragePage.clickOnUpgradeStorageCheckBox(driver);
		upgradeStoragePage.clickOnBuyNowBtn(driver);
		commonPage.switchWindows(driver, 1);
		String actualPlanPageText=upgradeStoragePage.getPageText(driver);
		softAssert.assertEquals(actualPlanPageText, expectedPageText,"Plan Page Text Is not Same as expected");
		commonPage.switchWindows(driver, 0);
		upgradeStoragePage.clickOnCancelBtn(driver);
//		myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");
		softAssert.assertAll();
		ReportListener.logToReport("Verified VerifyUpgradeStoragePlansPage() Tests");	
		log.info("VerifyUpgradeStoragePlansPage() Test Completed");
	}

	@AfterClass (alwaysRun = true)
	public void browserQuit() {
		this.driver.quit(); 
		this.driver = null;
	}
}
