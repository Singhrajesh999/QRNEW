package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;

public class WorkSpacePage extends BasePage {

	//****************LOCATORS*************//

	By workSpaceList=By.xpath("//tr//td[contains(@class,'text-ellipsis')]");
	By subMenuList=By.xpath("//div[contains(@class,'ant-dropdown')]//ul//li");



	//*********************UNIT ACTIONS*************//


	/**Used for right click on particular WorkSpace
	 * @param driver
	 * @param expectedName
	 */
	public void rightClickOnParticularWorkSpaceAndSelectOption(RemoteWebDriver driver,String expectedName,String expectedOption) {
		hardWait(3000);
		Actions actions = new Actions(driver);
		List<WebElement> allWorkSpaceList=getWebElements(driver, workSpaceList);
		waitForvisibilityOfAllElements(driver, allWorkSpaceList);
		for(WebElement list:allWorkSpaceList) {
			waitForElementVisibility(driver, list);
			if(list.getText().trim().equals(expectedName)) {
				actions.contextClick(list).perform();
				hardWait(2000);
				List<WebElement> allValues=getWebElements(driver, subMenuList);
				waitForvisibilityOfAllElements(driver, allValues);
				for(WebElement value:allValues) {
					waitForElementVisibility(driver, value);
					if(value.getText().trim().equals(expectedOption)) {
						waitForElementClickability(driver, value);
						hardWait(2000);
						value.click();
						break;
					}
			}
		}
			break;
	}
	}

	/**
	 * @param driver
	 * @param expectedName
	 * @param softAssert
	 */
	public void openWorkSpace(RemoteWebDriver driver,String expectedName) {
		hardWait(4000);
		Actions action= new Actions(driver);
		List<WebElement> allWorkSpaceList=getWebElements(driver, workSpaceList);
		waitForvisibilityOfAllElements(driver, allWorkSpaceList);
		for(WebElement list:allWorkSpaceList) {
			waitForElementVisibility(driver, list);
			if(list.getText().trim().equals(expectedName)) {
				action.doubleClick(list).build().perform();
				break;
			}
		}
	}
	

	public void deleteUploadedWorkSpace(RemoteWebDriver driver,String expectedWorkSpaceName,String expectedMenuValue) {
		hardWait(2000);
		rightClickOnParticularWorkSpaceAndSelectOption(driver,expectedWorkSpaceName,expectedMenuValue);
		click(driver, By.xpath("//button[@type='submit']"));
		hardWait(2000);
	}




	/**For Getting WorkSpace Name
	 * @param driver
	 * @param expectedName
	 * @param softAssert
	 */
	public String getWorkSpaceName(RemoteWebDriver driver,String expectedName) {			
		hardWait(2000);	
		String workSpaceName=null;
		List<WebElement> allWorkSpaceList=getWebElements(driver, workSpaceList);
		waitForvisibilityOfAllElements(driver, allWorkSpaceList);
		for(WebElement list:allWorkSpaceList) {
			waitForElementVisibility(driver, list);
			if(list.getText().trim().equals(expectedName)) {
				workSpaceName=list.getText().trim();
				break;
			}
		}
		return workSpaceName;
	}

	
	/**For Getting WorkSpace Name
	 * @param driver
	 * @param expectedName
	 * @param softAssert
	 */
	public List<String> getShareListOnSharePopup(RemoteWebDriver driver,List<String> expectedName) {			
		hardWait(2000);	
		String ShareList=null;
		List<String> options = new ArrayList<>();
		int flag=0;
		List<WebElement> allShareList=getWebElements(driver, By.xpath("//mat-chip"));
		waitForvisibilityOfAllElements(driver, allShareList);
		for(WebElement list:allShareList) {
			waitForElementVisibility(driver, list);
			if(list.getText().trim().equals(expectedName.get(flag))) {
				ShareList=list.getText().trim();
				options.add(ShareList);
				flag++;
			}
			if(flag==expectedName.size()) {
				break;
			}
		}
		return options;
	}
	
	
	
	
	
	
	/**
	 * @param driver
	 * @return
	 */
	public List<String> getAllWorkSpaceName(RemoteWebDriver driver) {
		hardWait(2000);
		List<WebElement> allWorkSpaceList=getWebElements(driver, workSpaceList);
		List<String> options = new ArrayList<>();
		hardWait(2000);
		for(WebElement WorkSpaceList : allWorkSpaceList) {
			String name = WorkSpaceList.getText().trim();
			options.add(name);
		}
		return options;
	}
}


