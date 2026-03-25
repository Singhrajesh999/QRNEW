package tests.regression;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.ParseException;
import java.util.List;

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
import pages.LoginPage;
import pages.MyProfilePage;
import pages.finderJsPage;
import testData.TestData;
import utils.FileOperations;

public class finderJsTest {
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
	
	
	int randInt=commonPage.generateRndmInt(driver);
	String loginEmail=testDataObj.getUserLoginEmail();
	String loginpassword=testDataObj.getLoginPassword();
	String gmailLogin=testDataObj.getGmailId();
	

	//Bulk data file Path
		String fileAttachmentPath=System.getProperty("user.dir")+File.separator +"bulkData"+File.separator;
		//test Data Download Path
		Path currentRelativePath = Paths.get("");
		String path = currentRelativePath.toAbsolutePath().toString();
		String downloadDataPath = path + File.separator + "testDownloadedItems" + File.separator;
		RemoteWebDriver driverIncognito=null;
		RemoteWebDriver driverIncognito1=null;


		@BeforeClass(alwaysRun = true)
		public void loginIntoApp() throws Exception 
		{
			log = Logger.getLogger(finderJsTest.class);
			PropertyConfigurator.configure(constants.CONFIG_LOG4J_FILE_PATH);
			this.driverFactory = new DriverFactory();
			this.driver = DriverFactory.getDriver();
			DriverFactory.setDriverFactory(this.driverFactory);
			this.driver.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
			log.info("URL is entered in browser");
			loginPage.loginIntoApp(driver, loginEmail, loginpassword);
			
			
		}
		
//		@Test(description="Verify that User is able to clickOnGridViewBtn",priority=1)
//		public void clickOnGridViewBtn() throws ConfigurationException, IOException, ParseException {
//			log.info("clickOnGridViewBtn() Test Started");
//			softAssert = new SoftAssert();
//		}
//		
//		@Test(description="Verify that User is able to Create,Rename,Delete Folder",priority=2)
//		public void CreateRenameDeleteFolder() throws ConfigurationException, IOException, ParseException {
//			log.info("CreateRenameDeleteFolder() Test Started");
//			softAssert = new SoftAssert();	
//
//			commonPage.WaitForLogo(driver);
//			commonPage.clickOnNewButton(driver);
//			commonPage.SelectNewBtnMenuValue(driver, "Folder");
//			commonPage.enterName(driver, folderName);
//			finderJsTest.clickOnGridViewBtn(driver);
//			String actualSuccessfullMsg=commonPage.getFlashMsg(driver);
//			softAssert.assertEquals(actualSuccessfullMsg,testDataObj.getExpectedFolderCreatedMsg(), "Folder created Succesfully Msg is not As Expected");
//			commonPage.SelectSideBarMenu(driver,"My Documents");
//			//Verify Created Folder Data
//			String actualFolderName=clickOnGridViewBtn.getFolderName(driver, folderName);
//			softAssert.assertEquals(actualFolderName, folderName,"Folder Name Is Not Same As Expected.");
//
//			commonPage.SelectSideBarMenu(driver, "My Documents");
//			commonPage.hardWait(2000);
//			finderJsTest.rightClickOnParticularFolderAndSelectOption(driver, folderName, "Rename");
//			softAssert.assertEquals(commonPage.getDialogueContainerHeading(driver),"Rename Folder","Dialouge Container Heading is Not Same As Expected");
//			commonPage.enterName(driver,newFolderName);
//			finderJsTest.clickOnOKBtn(driver);
//			String actualMsg=commonPage.getFlashMsg(driver);
//			softAssert.assertEquals(actualMsg,testDataObj.getExpectedFolderRenamedMsg(), "Folder Renamed Succesfully Msg is not As Expected");
//			String actualFoldersName=finderJsTest.getFolderName(driver, newFolderName);
//			softAssert.assertEquals(actualFoldersName, newFolderName,"Updated Folder Name Is Not Same As Expected.");
//
//			//Delete Folder
//			commonPage.SelectSideBarMenu(driver, "My Documents");
//			commonPage.hardWait(2000);
//			finderJsTest.rightClickOnParticularFolderAndSelectOption(driver, newFolderName, "Remove");
//			String actualDeleteHeading=commonPage.getDialogueContainerHeading(driver);
//			softAssert.assertEquals(actualDeleteHeading,"Delete Folder","Dialouge Container Heading is Not Same As Expected");
//			finderJsTest.clickOnOKBtn(driver);	
//			String actualDeleteMsg=commonPage.getFlashMsg(driver);
//			softAssert.assertEquals(actualDeleteMsg,testDataObj.getExpectedFolderTrashedMsg(), "Folder Trashed Succesfully Msg is not As Expected");
//			commonPage.clickChangeToListView(driver);
//			List<String> allFolderNames = finderJsTest.getAllFolderNames(driver);
//			softAssert.assertFalse(allFolderNames.contains(newFolderName),"Folder Is Not Removed From My Documents");	
//			softAssert.assertAll();
//			ReportListener.logToReport("Verified CreateRenameDeleteFolder Tests");	
//			log.info("CreateRenameDeleteFolder() Test Completed");
//		}
//
//
//		
		
				
			
	@AfterClass (alwaysRun = true)
	public void tearDown() 
	{
		this.driver.quit();
		this.driver = null;
	}

}
