package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

public class StatusPage extends BasePage {

	// *************Locators***********//

	By newStatusBtn=By.xpath("//button[text()='New Status']");
	By addStatusNameField = By.xpath("//input[@formcontrolname='name']");
	By descriptionField = By.xpath("//textarea[@formcontrolname='description']");
	By saveBtn=By.xpath("//button[contains(@class,'save-btn')]");
	By editBtn=By.xpath("//i[contains(@class,'fe-edit')]");
	By deleteBtn=By.xpath("//i[@class='fe fe-trash']");
	By okBtn=By.xpath("//qr-confirmation-dialog//button[last()]");
	By cancelBtn=By.xpath("//button[@type='button' and text()='Cancel']");
	By pageLoader=By.xpath("//mat-progress-spinner");
	

	
	
	// ******************UNIT ACTIONS*******************//



	/**
	 * @param driver
	 */
	public void clickOnNewStatusBtn(RemoteWebDriver driver) {
//		waitForElementInVisibility(driver, pageLoader,10);
		clickDeleteAllExistingStatus(driver);
		hardWait(1000);
		waitForElementVisibility(driver, newStatusBtn);
		hardWait(1000);
		click(driver, newStatusBtn);
	}
	
	/**
	 * @param driver
	 */
	public void clickNewStatusBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, newStatusBtn);
		hardWait(1000);
		click(driver, newStatusBtn);
	}

	/**
	 * @param driver
	 * @param statusName
	 */
	public void enterStatusName(RemoteWebDriver driver, String statusName) {
		waitForElementVisibility(driver, addStatusNameField);
		enterData(driver, addStatusNameField, statusName);
	}

	/**
	 * @param driver
	 * @param statusdescription
	 */
	public void enterStatusDescription(RemoteWebDriver driver, String statusdescription) {
		enterData(driver, descriptionField, statusdescription);
	}

	/**
	 * @param driver
	 */
	public void clickOnSaveBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, saveBtn);
		click(driver, saveBtn);
	}

	/**
	 * @param driver
	 */
	public void clickOnEditBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, editBtn);
		click(driver, editBtn);
	}

//	public void clickOnEditIcon(RemoteWebDriver driver,String expStatusName) {
//		hardWait(2000);
//		List<WebElement> allTableRows=getWebElements(driver, By.xpath("//table//tbody//tr"));
////		waitForvisibilityOfAllElements(driver, allTableRows);
//		for(WebElement list:allTableRows) {
//			System.out.println(list.findElement(By.xpath("//td[@class='ant-table-cell']")).getText().trim());
//			if(list.findElement(By.xpath("//td[@class='ant-table-cell']")).getText().trim().contains(expStatusName)) {
//				list.findElement(By.xpath("td/button[@mattooltip='Edit production status']")).click();
//				break;		
//			}
//		}
//	}
	
	public void sortTable(RemoteWebDriver driver) {
		hardWait(2000);
		click(driver,By.xpath("//nz-table-sorters"));
	}
	
	public void clickOnEditIcon(RemoteWebDriver driver,String expStatusName) {
		hardWait(2000);
	//	click(driver,By.xpath("//nz-table-sorters"));
		hardWait(2000);
		List<WebElement> allTableRows=getWebElements(driver, By.xpath("//table//tbody//tr"));
//		waitForvisibilityOfAllElements(driver, allTableRows);
		for(WebElement list:allTableRows) {
 			if(list.findElement(By.xpath("//td[text()='"+expStatusName+"']")).getText().trim().contains(expStatusName)) {
				list.findElement(By.xpath("//td/span/i[contains(@class,'fe-edit')]")).click();
				break;		
			}
		}
	}
	
	
	/**
	 * @param driver
	 */
	public void clickOnDeleteBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, deleteBtn);
		click(driver, deleteBtn);
	}

	public void clickOnDeleteIcon(RemoteWebDriver driver,String expStatusName) {
		hardWait(2000);
//		click(driver,By.xpath("//nz-table-sorters"));
		hardWait(2000);
		List<WebElement> allfolderList=getWebElements(driver, By.xpath("//table//tbody//tr"));
//		waitForvisibilityOfAllElements(driver, allfolderList);
		for(WebElement list:allfolderList) {
			System.out.println(list.findElement(By.xpath("//td[text()='"+expStatusName+"']")).getText().trim());
			if(list.findElement(By.xpath("//td[text()='"+expStatusName+"']")).getText().trim().contains(expStatusName)) {
				list.findElement(By.xpath("//td//i[@class='fe fe-trash']")).click();
				break;		
			}
		}
	}
	
	/**
	 * @param driver
	 */
	public void clickOnOkBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver,okBtn);
		click(driver, okBtn);
	}
	
	public void clickDeleteAllExistingStatus(RemoteWebDriver driver)
	{
		hardWait(2000);
		if(getWebElements(driver, deleteBtn).size()>0) {
			if(checkIfElementIsClickable(driver, deleteBtn)) {
				for (int i = 0; i < getWebElements(driver, deleteBtn).size(); i++) {
		//			waitForElementVisibility(driver, getWebElements(driver, deleteBtn).get(i));
					getWebElements(driver, deleteBtn).get(i).click();
					hardWait(1000);
					clickOnOkBtn(driver);
					hardWait(4000);
				}
			}
		}
	}
	
	
	
	
	/**
	 * @param driver
	 */
	public void clickOnCancelBtn(RemoteWebDriver driver) {
	//	waitForElementVisibility(driver,cancelBtn);
		click(driver, cancelBtn);
	}

}
