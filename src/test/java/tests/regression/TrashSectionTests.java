package tests.regression;

import java.io.File;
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
import pages.FolderActionPage;
import pages.FileActionsPage;
import pages.LoginPage;
import pages.RecentPage;
import pages.TrashSectionPage;
import testData.TestData;
import utils.FileOperations;

public class TrashSectionTests {
	SoftAssert softAssert;
	Logger log=null;
	public RemoteWebDriver driver;
	public DriverFactory driverFactory;


	//test data file Path
	String fileAttachmentPath=System.getProperty("user.dir")+File.separator +"bulkData"+File.separator;

	Constants constants = new Constants();
	FileOperations fileOperations = new FileOperations();
	TestData testDataObj= new TestData();
	CommonPage commonPage= new CommonPage();
	LoginPage loginPage=new LoginPage();
	FolderActionPage folderActionsPage= new FolderActionPage();
	FileActionsPage fileActionsPage=new FileActionsPage();
	RecentPage recentPage=new RecentPage();
	TrashSectionPage trashSectionPage= new TrashSectionPage();


	int randInt=commonPage.generateRndmInt(driver);
	String loginEmail=testDataObj.getUserLoginEmail();
	String loginpassword=testDataObj.getLoginPassword();
	String folderName="TestFolder"+randInt;
	String pdfFile=testDataObj.getPdfFile();
	String jpgFile=testDataObj.getJpgFile();
	String pngFile=testDataObj.getPngFile();
	String zipNewFile=testDataObj.getZipFile();


	@BeforeClass(alwaysRun = true)
	public void loginIntoApp() throws Exception 
	{
		log = Logger.getLogger(TrashSectionTests.class);
		PropertyConfigurator.configure(constants.CONFIG_LOG4J_FILE_PATH);
		this.driverFactory = new DriverFactory();
		this.driver = DriverFactory.getDriver();
		DriverFactory.setDriverFactory(this.driverFactory);
		this.driver.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		log.info("URL is entered in browser");
		loginPage.loginIntoApp(driver, loginEmail, loginpassword);
	}

	@Test(description="Verify that all deleted files are displayed on trash section or not",priority=1)
	public void VerifyAllDeletedFilesInTrashSection() {
		log.info("VerifyAllDeletedFilesInTrashSection() Test Started");
		softAssert = new SoftAssert();
		String zipFileExactName=zipNewFile.trim().split("\\.")[0];
		String pdfFileExactName=pdfFile.trim().split("\\.")[0];
		String pngFileExactname=pngFile.trim().split("\\.")[0];
		String jpgFileExactname=jpgFile.trim().split("\\.")[0];

		commonPage.WaitForLogo(driver);
		//	trashSectionPage.emptyTrashSection(driver);
		//	commonPage.hardWait(2000);
		//Upload Multiple Files
		commonPage.SelectSideBarMenu(driver,"My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadMultipleFileAttachments(driver, fileAttachmentPath, jpgFile, fileAttachmentPath, pngFile, fileAttachmentPath, pdfFile, fileAttachmentPath, zipNewFile);
		fileActionsPage.closeMultipleFileUploadContainerCloseBtn(driver);
		//Delete Files

		//Delete Uploaded File.
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver,pngFileExactname, "Remove");
		fileActionsPage.deleteUploadedFile(driver,pdfFileExactName, "Remove");
		fileActionsPage.deleteUploadedFile(driver,zipFileExactName, "Remove");
		fileActionsPage.deleteUploadedFile(driver,jpgFileExactname, "Remove");

		commonPage.SelectSideBarMenu(driver, "Trash");
		commonPage.hardWait(2000);		
		int actualfileInFolder=fileActionsPage.getCountOFFilesInFolder(driver);
		softAssert.assertEquals(actualfileInFolder,4,"File Count In Trash Section is not Same as Expected");
		softAssert.assertAll();
		//		ReportListener.logToReport("Verified VerifyAllDeletedFilesInTrashSection() Tests");	
		log.info("VerifyAllDeletedFilesInTrashSection() Test Completed");
	}

	@Test(description="Verify that User is able to Restore Deleted File or not",priority=2)
	public void RestoreFile() {
		log.info("RestoreFile() Test Started");
		softAssert = new SoftAssert();
		String expectedSuccesfullMsg=testDataObj.getExpectedFolderRestoredMsg();
		String pdfFileExactName=pdfFile.trim().split("\\.")[0];

		commonPage.WaitForLogo(driver);		
		commonPage.hardWait(2000);
		//		trashSectionPage.emptyTrashSection(driver);
		//Upload File And Delete it.	
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,pdfFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,pdfFile);
		fileActionsPage.deleteUploadedFile(driver,pdfFileExactName, "Remove");

		//Create folder and Delete it.
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Folder");
		commonPage.enterName(driver, folderName);
		folderActionsPage.clickOnCreateBtn(driver);
		folderActionsPage.deleteUploadedFolder(driver,folderName, "Remove");

		//Restore Folder From Trash Section
		commonPage.SelectSideBarMenu(driver, "Trash");
		commonPage.hardWait(2000);
		folderActionsPage.rightClickOnParticularFolderAndSelectOption(driver, folderName, "Restore");
		softAssert.assertEquals(commonPage.getFlashMsg(driver), expectedSuccesfullMsg, "Folder Restored Succesfully Msg is not As Expected");

		//Restore File From Trash Section
		fileActionsPage.rightClickOnParticularFileAndSelectOption(driver, pdfFile, "Restore");

		/*
		 * //Verify Folder is Restored or not commonPage.SelectSideBarMenu(driver,
		 * "My Documents"); commonPage.hardWait(2000); String
		 * actualFolderName=folderActionsPage.getFolderName(driver, folderName);
		 * softAssert.assertEquals(actualFolderName, folderName,"Folder is not found.");
		 * 
		 * //Verify File Is Restored or not String
		 * actualFileName=fileActionsPage.getFileName(driver, pdfFile);
		 * softAssert.assertTrue(actualFileName.contains(pdfFileExactName)
		 * ,"File is not found."); fileActionsPage.deleteUploadedFile(driver, pdfFile,
		 * "Remove"); folderActionsPage.deleteUploadedFolder(driver, folderName,
		 * "Remove"); //softAssert.assertAll();
		 */		//		ReportListener.logToReport("Verified RestoreFile() Tests");	
		log.info("RestoreFile() Test Completed");
	}


	@Test(description="Verify that User is able to delete File completely from Trash section or not",priority=3)
	public void DeleteForeverFile() {
		log.info("DeleteForeverFile() Test Started");
		softAssert = new SoftAssert();
		String expectedSuccesfullMsg=testDataObj.getExpectedFolderDeletedMsg();
		String expectedNoTrashAvailableMsg=testDataObj.expectedNoTrashFilesMsg();

		commonPage.pageRefresh(driver);
		commonPage.WaitForLogo(driver);		
		commonPage.hardWait(2000);
		trashSectionPage.emptyTrashSection(driver);

		//Upload File And Delete it.	
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,pdfFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,pdfFile);
		fileActionsPage.deleteUploadedFile(driver,pdfFile, "Remove");

		//Create folder and Delete it.
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Folder");
		commonPage.enterName(driver, folderName);
		folderActionsPage.clickOnCreateBtn(driver);
		folderActionsPage.deleteUploadedFolder(driver,folderName, "Remove");

		//Delete Forever File From Trash Section
		commonPage.SelectSideBarMenu(driver, "Trash");
		commonPage.hardWait(2000);
		folderActionsPage.rightClickOnParticularFolderAndSelectOption(driver, folderName, "Delete Forever");
		folderActionsPage.clickOnOKBtn(driver);

		//Verify Successful Msg
		String actualSuccessfullMsg=commonPage.getFlashMsg(driver);
		softAssert.assertEquals(actualSuccessfullMsg, expectedSuccesfullMsg, "Folder Deleted Succesfully Msg is not As Expected");

		//Delete Forever File From Trash Section
		fileActionsPage.deleteUploadedFile(driver, pdfFile, "Delete Forever");
		commonPage.hardWait(2000);
		String actualNoTrashMsg=trashSectionPage.getNoTrashFileMsg(driver);
		softAssert.assertEquals(actualNoTrashMsg,expectedNoTrashAvailableMsg, "No Trashed Files Available Msg is not As Expected");

		//verify file is deleted or not
		List<String> allFileNames = fileActionsPage.getAllFileNames(driver);
		softAssert.assertFalse(allFileNames.contains(pdfFile),"File is not Deleted");

		//Verify folder is not deleted.
		List<String> allFolderNames = folderActionsPage.getAllFolderNames(driver);
		softAssert.assertFalse(allFolderNames.contains(folderName),"Folder is not Deleted");
		softAssert.assertAll();
		//		ReportListener.logToReport("Verified DeleteForeverFile() Tests");	
		log.info("DeleteForeverFile() Test Completed");
	}

	@Test(description="Verify that User is able to delete all Files completely from Trash section or not",priority=4)
	public void DeleteAllFilesFromTrashSection() {
		log.info("DeleteAllFilesFromTrashSection() Test Started");
		softAssert = new SoftAssert();

		String expectedNoTrashAvailableMsg=testDataObj.expectedNoTrashFilesMsg();

		//Upload File And Delete it.
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,pdfFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,pdfFile);
		fileActionsPage.deleteUploadedFile(driver,pdfFile, "Remove");

		//Create folder and Delete it.
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Folder");
		commonPage.enterName(driver, folderName);
		folderActionsPage.clickOnCreateBtn(driver);	
		folderActionsPage.deleteUploadedFolder(driver,folderName,"Remove");

		//Delete All Files From Trash Section
		commonPage.SelectSideBarMenu(driver, "Trash");
		commonPage.hardWait(2000);
		trashSectionPage.clickOnEmptyBtn(driver);
		trashSectionPage.clickOnYesBtn(driver);
		commonPage.hardWait(2000);
		String actualNoTrashMsg=trashSectionPage.getNoTrashFileMsg(driver);
		softAssert.assertEquals(actualNoTrashMsg,expectedNoTrashAvailableMsg, "No Trashed Files Available Msg is not As Expected");
		int actualRowCount = commonPage.getCountOfTableRows(driver);
		softAssert.assertEquals(actualRowCount, 0, "Row Count doesnt matched");
		softAssert.assertAll();
		//	    ReportListener.logToReport("Verified DeleteAllFilesFromTrashSection() Tests");	
		log.info("DeleteAllFilesFromTrashSection() Test Completed");

	}

	//@AfterClass (alwaysRun = true)
	public void tearDown() 
	{
		this.driver.quit();
		this.driver = null;
	}

}
