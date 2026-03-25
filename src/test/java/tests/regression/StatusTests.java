package tests.regression;

import java.text.ParseException;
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
import pages.StatusPage;
import testData.TestData;
import utils.FileOperations;
import utils.GenericMethods;

public class StatusTests {
	SoftAssert softAssert;
	Logger log=null;
	public RemoteWebDriver driver;
	public DriverFactory driverFactory;


	Constants constants = new Constants();
	FileOperations fileOperations = new FileOperations();
	TestData testDataObj= new TestData();
	LoginPage loginPage=new LoginPage();
	CommonPage commonPage= new CommonPage();
	StatusPage statusPage =  new StatusPage();
	GenericMethods genericMethods= new GenericMethods();
	MyProfilePage myProfilePage=new MyProfilePage();
	String loginEmail=testDataObj.getUserLoginEmail();
	String loginpassword=testDataObj.getLoginPassword();
	int randInt=commonPage.generateRandomNumber(2);


	String statusName=testDataObj.getStatusName()+randInt;
	String statusDescription=testDataObj.getStatusDescription();
	String newStatusName="Auto"+" "+statusName;
	String newStatusDescription="Automate"+" "+statusDescription;

	@BeforeClass(alwaysRun = true)
	public void loginIntoApp() throws Exception 
	{
		log = Logger.getLogger(StatusTests.class);
		PropertyConfigurator.configure(constants.CONFIG_LOG4J_FILE_PATH);
		this.driverFactory = new DriverFactory();
		this.driver = DriverFactory.getDriver();
		DriverFactory.setDriverFactory(this.driverFactory);
		this.driver.get(fileOperations.getValueFromPropertyFile(constants.CONFIG_WEB_FILE_PATH, "appUrl"));
		log.info("URL is entered in browser");
		loginPage.loginIntoApp(driver, loginEmail, loginpassword);
	}
	
	@Test(description="verify that user is able to create,edit,delete status",priority=1)
	public void CreateEditDeleteStatus() throws ParseException {
		log.info("CreateEditDeleteStatus() Test Started");
		softAssert = new SoftAssert();		
        statusPage.hardWait(2000);
//		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver,fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "StatusLink"));
		statusPage.clickOnNewStatusBtn(driver);		
		String actualHeading=commonPage.getDialogueContainerHeading(driver);
		softAssert.assertEquals(actualHeading,"Add Status","Dialouge Container Heading is not Same As Expected");
	    statusPage.enterStatusName(driver, statusName);
		statusPage.enterStatusDescription(driver, statusDescription);
		statusPage.clickOnSaveBtn(driver);
	    softAssert.assertEquals(commonPage.getFlashMsg(driver), testDataObj.getexpectedStatusAddedMsg(), "Status Added Succesfully Msg is not As Expected");
	//	commonPage.pageRefresh(driver);
	   // statusPage.sortTable(driver);
	    //statusPage.sortTable(driver);
		//Verify Added Status Details
		ArrayList<String> headerValues = new ArrayList<String>(Arrays.asList("Created","Name","Description"));	
		List<String> actualValue=commonPage.getTableData(driver,headerValues);
		String createdDate=genericMethods.getCurrentDateWithDiffFormat(driver);
		ArrayList<String> expectedValues = new ArrayList<String>(Arrays.asList(createdDate,statusName,statusDescription));	
		for(int i=0;i<actualValue.size();i++) {
			boolean status = genericMethods.getDateMatcher(actualValue.get(i));
			if(status == true) {
				softAssert.assertTrue(actualValue.get(i).contains(expectedValues.get(i)),headerValues.get(i)+" Date is Not Same As Expected");
				System.out.println(actualValue.get(i));
				System.out.println(expectedValues.get(i));
			}
			else
			{
				softAssert.assertEquals(actualValue.get(i),expectedValues.get(i),headerValues.get(i)+" is Not Same As Expected");
			}
		}
		
		//Edit Status	
		statusPage.clickOnEditIcon(driver, statusName);	
		String actualEditHeading=commonPage.getDialogueContainerHeading(driver);
		softAssert.assertEquals(actualEditHeading,"Edit Status","Dialouge Container Heading is not Same As Expected");
		statusPage.enterStatusName(driver,newStatusName);
		statusPage.enterStatusDescription(driver,newStatusDescription);
		statusPage.clickOnSaveBtn(driver);
		softAssert.assertEquals(commonPage.getFlashMsg(driver), testDataObj.getExpectedStatusEditedMsg(), "Status Edited Succesfully Msg is not As Expected");
//		commonPage.pageRefresh(driver);
		// statusPage.sortTable(driver);
		//    statusPage.sortTable(driver);
		//Verify Added Status Details
		List<String> actualEditValue=commonPage.getTableData(driver,headerValues);
		String createdNewDate=genericMethods.getCurrentDateWithDiffFormat(driver);
		ArrayList<String> expectedEditValues = new ArrayList<String>(Arrays.asList(createdNewDate,newStatusName,newStatusDescription));	
		for(int i=0;i<actualEditValue.size();i++) {
			boolean status = genericMethods.getDateMatcher(actualValue.get(i));
			if(status == true) {
				softAssert.assertTrue(actualEditValue.get(i).contains(expectedEditValues.get(i)),headerValues.get(i)+" Date is Not Same As Expected");
			}
			else
			{
				softAssert.assertEquals(actualEditValue.get(i),expectedEditValues.get(i),headerValues.get(i)+" is Not Same As Expected");
			}
		}
		
		//Delete Status
		statusPage.clickOnDeleteIcon(driver, newStatusName);
		String actualDeleteHeading=commonPage.getDialogueContainerHeading(driver);
		softAssert.assertEquals(actualDeleteHeading,"Delete Status","Dialouge Container Heading is not Same As Expected");
		statusPage.clickOnOkBtn(driver);
		softAssert.assertEquals(commonPage.getFlashMsg(driver), testDataObj.getExpectedStatusDeletedMsg(), "Status Deleted Succesfully Msg is not As Expected");
		softAssert.assertAll();
		//ReportListener.logToReport("Verified CreateEditDeleteStatus() Tests");	
		log.info("CreateEditDeleteStatus() Test Completed");

	}
	
	@Test(description = "Verify That User is Not able to Add Already Added Status",priority=2)
	public void AddAlreadyAddedStatus() throws Exception {
		log.info("AddAlreadyAddedStatus() Test Started");
		softAssert = new SoftAssert();		

//		commonPage.WaitForLogo(driver);
		commonPage.SelectSideBarMenu(driver,fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "StatusLink"));
		statusPage.clickNewStatusBtn(driver);		
		statusPage.enterStatusName(driver, statusName);
		statusPage.enterStatusDescription(driver, statusDescription);
		statusPage.clickOnSaveBtn(driver);
		commonPage.hardWait(2000);
		statusPage.clickNewStatusBtn(driver);		
		statusPage.enterStatusName(driver, statusName);
		statusPage.enterStatusDescription(driver, statusDescription);
		statusPage.clickOnSaveBtn(driver);
		commonPage.hardWait(2000);

		//Verify Error Message
		String actualErrorMsg=loginPage.getAlertErrorMsg(driver);
		String expectedErrorMsg=testDataObj.getExpectedStatusAddedMsg();
		softAssert.assertEquals(actualErrorMsg, expectedErrorMsg, "Status Already Added Msg is not same as Expected");
		statusPage.clickOnCancelBtn(driver);

		//Delete status
		statusPage.clickOnDeleteIcon(driver, statusName);
		statusPage.clickOnOkBtn(driver);	
		myProfilePage.SelectProfileSubMenuValue(driver, "Sign Out");
		softAssert.assertAll();
		//ReportListener.logToReport("Verified AddAlreadyAddedStatus() Tests");	
		log.info("AddAlreadyAddedStatus() Test Completed");
	}

	@AfterClass (alwaysRun = true)
	public void browserQuit() {
		this.driver.quit(); 
		this.driver = null;
	}



}