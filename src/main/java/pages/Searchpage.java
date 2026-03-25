package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Searchpage extends BasePage { 


	By searchField=By.xpath("//input[@placeholder='Search...']");
	By clearSearch= By.xpath("//span//i[@nztype='close-circle']");
	By newNameField=By.xpath("//div//input[@placeholder='Enter website URL']");

	//****************UNIT ACTIONS**********************//


	public void enterValueInSearchfield(RemoteWebDriver driver,String value)
	{
		hardWait(3000);
		enterDataAndPressEnter(driver, searchField, value);

	}	

	public void enterValueInSearchField(RemoteWebDriver driver,String searchData) {
		waitForElementVisibility(driver, searchField);
		enterDataAndPressEnterTwoTimes(driver, searchField, searchData);
	}
	
	public void clearSearchField(RemoteWebDriver driver)
	{
		waitForElementVisibility(driver, searchField);
		click(driver,clearSearch);
	}
	
	public void enterName(RemoteWebDriver driver,String folderOrFileName) {
		waitForElementVisibility(driver, newNameField);
		enterData(driver, newNameField, folderOrFileName);
	}

}












