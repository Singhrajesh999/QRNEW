package tests.regression;

import java.io.File;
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
import pages.Searchpage;
import pages.TrashSectionPage;
import pages.WebProofPage;
import pages.WorkSpacePage;
import testData.TestData;
import utils.FileOperations;

public class SearchTests {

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
	FileActionsPage fileActionsPage=new FileActionsPage();
	FolderActionPage folderActionsPage= new FolderActionPage();
	TrashSectionPage trashSectionPage=new TrashSectionPage();
	WebProofPage webProofPage=new WebProofPage();
	WorkSpacePage workspacePage= new WorkSpacePage();
	LoginPage loginPage=new LoginPage();
	Searchpage searchPage=new Searchpage();
	RecentPage recentPage = new RecentPage();

	int randInt=commonPage.generateRndmInt(driver);


	String loginEmail=testDataObj.getUserLoginEmail();
	String loginpassword=testDataObj.getLoginPassword();
	String folderName="TestFolder"+randInt;	
	String workSpaceName="TestWorkSpace"+randInt;
	String pdfFile=testDataObj.getPdfFile();

	String fileExactName;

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

	@Test(description="Verify that User is able to search file,folder,workspace or not",priority=1)
	public void SearchFileFolderAndWorkSpace() {
		log.info("SearchFileFolderAndWorkSpace() Test Started");
		softAssert = new SoftAssert();
		fileExactName=pdfFile.trim().split("\\.")[0];	
		//upload File
		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,pdfFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,pdfFile);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.hardWait(2000);
		String uploadedFileName=fileActionsPage.getFirstFileName(driver);	
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.WaitForLogo(driver);
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Folder");
		commonPage.enterName(driver, folderName);
		folderActionsPage.clickOnCreateBtn(driver);

	    commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.WaitForLogo(driver);
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Workspace");
		commonPage.enterName(driver, workSpaceName);
		folderActionsPage.clickOnCreateBtn(driver);

		//search File
		commonPage.SelectSideBarMenu(driver, "My Documents");
		searchPage.enterValueInSearchField(driver, uploadedFileName);
		commonPage.hardWait(2000);
		List<String> allFileNames = fileActionsPage.getAllFileNames(driver);
		softAssert.assertTrue(allFileNames.contains(uploadedFileName),"File Name Is Not Same As Expected.");
		commonPage.hardWait(2000);
		fileActionsPage.deleteUploadedFile(driver,fileExactName, "Remove");

		//Search Folder
		commonPage.SelectSideBarMenu(driver, "My Documents");
		searchPage.enterValueInSearchField(driver, folderName);
		commonPage.hardWait(2000);
		String actualFolderName=folderActionsPage.getFolderName(driver, folderName);
		softAssert.assertEquals(actualFolderName, folderName,"folder Name Is Not Same As Expected.");
		folderActionsPage.deleteUploadedFolder(driver, folderName, "Remove");

		//search WorkSpace
		commonPage.SelectSideBarMenu(driver, "My Documents");
		searchPage.enterValueInSearchField(driver, workSpaceName);
		commonPage.hardWait(2000);
		String actualWorkSpaceName=workspacePage.getWorkSpaceName(driver, workSpaceName);
		softAssert.assertEquals(actualWorkSpaceName, workSpaceName,"WorkSpace Name Is Not As Expected");
		workspacePage.deleteUploadedWorkSpace(driver,workSpaceName,"Remove");
		
		commonPage.SelectSideBarMenu(driver, "My Documents");
//		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
//		ReportListener.logToReport("Verified SearchFileFolderAndWorkSpace() Tests");	
		log.info("SearchFileFolderAndWorkSpace() Test Completed");

	}

	//@Test(description="Verify that User is able to search weblink or not",priority=2)
	public void SearchWebProof() {
		log.info("SearchWebProof() Test Started");
		softAssert = new SoftAssert();
		String webProofName=testDataObj.getWebProofName();
		String httpsType=testDataObj.getExpectedHttpsType();

		commonPage.pageRefresh(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver); 
		commonPage.SelectNewBtnMenuValue(driver, "Website");
		webProofPage.SelectWebProofMenuValue(driver,httpsType);
		searchPage.enterName(driver, webProofName);
		commonPage.clickOnCreateBtn(driver);
		commonPage.hardWait(3000);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		String actualWeblinkName=fileActionsPage.getFileName(driver, httpsType+webProofName);
		softAssert.assertEquals(actualWeblinkName, httpsType+webProofName,"WebProof Name Is Not Same As Expected.");	

		//search File
		searchPage.enterValueInSearchField(driver, httpsType+webProofName);
		String actualName=fileActionsPage.getFileName(driver, httpsType+webProofName);
		softAssert.assertEquals(actualName, httpsType+webProofName,"WebProof Name Is Not Same As Expected.");	
		commonPage.SelectSideBarMenu(driver, "My Documents");
		fileActionsPage.deleteUploadedFile(driver,httpsType+webProofName,"Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
		//ReportListener.logToReport("Verified SearchWebProof() Tests");	
		log.info("SearchWebProof() Test Completed");
	}

	@Test(description="Verify that User is not able to search with invalid name",priority=3)
	public void notAbleToSearchWithInvalidName() {
		log.info("notAbleToSearchWithInvalidName() Test Started");
		softAssert = new SoftAssert();
		commonPage.pageRefresh(driver);	
		commonPage.hardWait(2000);
		String invalidName = "jhgjg";
		searchPage.enterValueInSearchField(driver, invalidName);
		commonPage.hardWait(8000);
		int actualRowCount = commonPage.getCountOfTableRows(driver);
		softAssert.assertEquals(actualRowCount, 0, "Row Count doesnt matched");
		softAssert.assertAll();
//		ReportListener.logToReport("Verified notAbleToSearchWithInvalidName() Tests");	
		log.info("notAbleToSearchWithInvalidName() Test Completed");
	}

	@Test(description="Search file inside a folder",priority=4)
	public void  searchfileinsideafolder()
	{
		log.info("Searchinsideafolder() Test started");
		softAssert = new SoftAssert();
		String folderName=testDataObj.getTestFolderName()+randInt;
		fileExactName=pdfFile.trim().split("\\.")[0];
		commonPage.pageRefresh(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Folder");
		commonPage.enterName(driver, folderName);
		folderActionsPage.clickOnCreateBtn(driver);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionsPage.openFolder(driver,folderName);
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,pdfFile);
		commonPage.hardWait(2000);
		String actualfileName=fileActionsPage.getFirstFileName(driver);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,pdfFile);
		commonPage.SelectSideBarMenu(driver, "My Documents");
		searchPage.enterValueInSearchField(driver,actualfileName);
		commonPage.hardWait(3000);
		softAssert.assertTrue(actualfileName.contains(fileExactName),"File name is not same as expected");
		commonPage.SelectSideBarMenu(driver, "My Documents");
		folderActionsPage.deleteUploadedFolder(driver,folderName,"Remove");
		trashSectionPage.emptyTrashSection(driver);
		softAssert.assertAll();
//		ReportListener.logToReport("Verified searchfileinsideafolder() Tests");	
		log.info("searchfileinsideafolder() Test Completed");

	}

	@Test(description="Search File and folder Inside WorkSpace",priority=5)
	public void searchfileandFolderInsideWorkspace() throws Exception {
		log.info("searchfileandFolderinsideworkspace() Test started");
		softAssert = new SoftAssert();
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Workspace");
		commonPage.enterName(driver,workSpaceName);
		folderActionsPage.clickOnCreateBtn(driver);
		commonPage.hardWait(2000);
		workspacePage.openWorkSpace(driver, workSpaceName);
		commonPage.clickOnNewButton(driver);
		commonPage.SelectNewBtnMenuValue(driver, "Folder");
		commonPage.enterName(driver, folderName);
		folderActionsPage.clickOnCreateBtn(driver);
		String actualFolderName=folderActionsPage.getFolderName(driver, folderName);
		softAssert.assertEquals(actualFolderName, folderName,"folder is not available.");
		commonPage.hardWait(2000);
		commonPage.clickOnNewButton(driver);
		fileActionsPage.uploadFileAttachments(driver, fileAttachmentPath,pdfFile);
		fileActionsPage.clickOnUploadContainerCloseBtn(driver,fileAttachmentPath,pdfFile);
		String actualFileName=fileActionsPage.getFirstFileName(driver);
		//verify File Name
		String fileName=fileActionsPage.getFileName(driver, pdfFile);
		softAssert.assertTrue(fileName.contains( actualFileName),"File Name Is Not Same As Expected.");	
		commonPage.SelectSideBarMenu(driver, "My Documents");
		searchPage.enterValueInSearchfield(driver,folderName );
		String FolderName=folderActionsPage.getFolderName(driver, folderName);
		softAssert.assertEquals(FolderName, folderName,"folder is available");
		commonPage.hardWait(5000);
		searchPage.enterValueInSearchfield(driver,actualFileName);
		List<String> allFileNames =fileActionsPage.getFileNames(driver);
		softAssert.assertTrue(allFileNames.contains(actualFileName),"File Name Is Not Same As Expected.");	
		commonPage.deleteParticularWorkspace(driver, workSpaceName, "Remove");
		softAssert.assertAll();
//		ReportListener.logToReport("searchfileandFolderinsideworkspace() Tests");	
		log.info("searchfileandFolderinsideworkspace() Test Completed");		
	}

	@AfterClass (alwaysRun = true)
	public void browserQuit() {
		this.driver.quit(); 
		this.driver = null;
	}


}
