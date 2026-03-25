package pages;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

public class finderJsPage extends BasePage{ 
	
	//*****************LOCATORS***************//
	
	By gridViewBtn =By.xpath("//i[@class='fe fe-grid ng-star-inserted']");
	By shareBtn =By.xpath("//li[@class='ng-tns-c319-12 ant-dropdown-menu-item ng-star-inserted'][1]");
	By removeBtn =By.xpath("//li[@class='ng-tns-c319-12 ant-dropdown-menu-item ng-star-inserted'][2]");
	By renameBtn =By.xpath("//li[@class='ng-tns-c319-12 ant-dropdown-menu-item ng-star-inserted'][3]");
	By okBtn =By.xpath("//button[@class='ant-btn ant-btn-primary']");
	By cancelBtn =By.xpath("//button[@class='ant-btn ant-btn-secondary mr-3']");
	
	
	
	//****************UNIT ACTIONS*************//

		/**
		 * @param driver
		 */
		public void gridViewBtn(RemoteWebDriver driver) {
			waitForElementVisibility(driver, gridViewBtn);
			click(driver, gridViewBtn);
		}
		/**
		 * @param driver
		 */
		public void shareBtn(RemoteWebDriver driver) {
			waitForElementVisibility(driver, shareBtn);
			click(driver, shareBtn);
		}
		/**
		 * @param driver
		 */
		public void removeBtn(RemoteWebDriver driver) {
			waitForElementVisibility(driver, removeBtn);
			click(driver, removeBtn);
		}
		/**
		 * @param driver
		 */
		public void renameBtn(RemoteWebDriver driver) {
			waitForElementVisibility(driver, renameBtn);
			click(driver, renameBtn);
		}
		/**
		 * @param driver
		 */
		public void okBtn(RemoteWebDriver driver) {
			waitForElementVisibility(driver, okBtn);
			click(driver, okBtn);
		}
		
		/**
		 * @param driver
		 */
		public void cancelBtn(RemoteWebDriver driver) {
			waitForElementVisibility(driver, cancelBtn);
			click(driver, cancelBtn);
		}
		
		public void gridViewBtn(RemoteWebDriver driver,String expMailGroupName) {
			hardWait(2000);
			waitForElementInVisibility(driver, pageLoader,10);
			List<WebElement>allList=getWebElements(driver, By.xpath("//i[@class='fe fe-grid ng-star-inserted']"));
			waitForvisibilityOfAllElements(driver, allList);
			for(WebElement list:allList) {
				if(list.findElement(By.xpath("//td[text()='"+expMailGroupName+"']")).getText().trim().contains(expMailGroupName)) {
					list.findElement(By.xpath("//span//i[@class='fe fe-trash']")).click();
					break;		
	
	

	
	
			
				}
			}
	
		}
}
