package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import testData.TestData;

public class WebProofPage extends BasePage {

	//***************LOCATORS**********************//		
	By webProofdropDown=By.xpath("//nz-option-item");
	By arrowIcon=By.xpath("//nz-select-item[@title='http://']");
	By incrementVersionIcon=By.xpath("//span[@mattooltip='Increment Version']");
	By fileNameList=By.xpath("//span[@class='title']");
	By versionNoText=By.xpath("//td[@class='fileVersion']");
	By invalidWebProofText=By.xpath("//qr-remove-file//p[text()]");
	By dialogueBoxText=By.xpath("//input[@placeholder='Enter website URL']");
    By cancelBtn=By.xpath("//qr-remove-file//button[1]");
    By okBtn=By.xpath("//button[@type='submit']");
    By okbutton=By.xpath("//nz-form-control//following::button[2]");
    By webProoffCommentBtn=By.xpath("//div[contains(@class,'qr_toolBox')]//button[@aria-describedby='cdk-describedby-message-6']");
    By clickOnApprove=By.xpath("//i[@class='fas fa-check text-success']");
    By clickOnReject=By.xpath("//i[@class='fas fa-times text-danger']");
    By clickOnYesBtn=By.xpath("//div/button[text()='Yes']");
	//****************UNIT ACTIONS**********************//
    TestData td = new TestData();

	public void SelectWebProofMenuValue(RemoteWebDriver driver,String text) {
		hardWait(3000);
		click(driver, arrowIcon);
		List<WebElement> allValues=getWebElements(driver, webProofdropDown);
		waitForvisibilityOfAllElements(driver, allValues);
		hardWait(2000);
		for(WebElement value:allValues) {
			waitForElementVisibility(driver, value);
			if(value.getText().trim().equals(text)) {
				waitForElementClickability(driver, value);
				hardWait(1000);
				value.click();
				break;
			}
		}
	}

	public void incrementVersionOfWebProof(RemoteWebDriver driver,String expWebProofName) {
		List<WebElement> allWebProofList=getWebElements(driver, By.xpath("//table//tbody"));
		waitForvisibilityOfAllElements(driver, allWebProofList);
		for(WebElement list:allWebProofList) {
			if(list.findElement(By.xpath("//tr")).getText().trim().contains(expWebProofName)) {
				list.findElement(By.xpath("//span[@mattooltip='Increment Version']")).click();
				break;	
			}		
		}
	}




	//***************************Get Methods****************//

	public String getInvalidWebProofText(RemoteWebDriver driver) {
		waitForElementVisibility(driver, invalidWebProofText);
		return getText(driver, invalidWebProofText);

	}

	public String getVersionOfWebProof(RemoteWebDriver driver,String expWebProofName) {
		String webProofName=null;
		List<WebElement> allWebProofList=getWebElements(driver, By.xpath("//table//tbody"));
		waitForvisibilityOfAllElements(driver, allWebProofList);
		//List<WebElement> allfileList=getWebElements(driver, fileNameList);
		for(WebElement list:allWebProofList) {
			if(list.findElement(By.xpath("//div[contains(@class,'text-ellipsis')]")).getText().trim().equals(expWebProofName)) {
				webProofName=list.findElement(By.xpath("//tr//div[contains(@class,'text-right')]")).getText().trim();
				break;	
			}		
		}
		return webProofName;
	}
	public String getDialogueContainerBox(RemoteWebDriver driver) {
		waitForElementVisibility(driver, dialogueBoxText);
		return getText(driver, dialogueBoxText);
	}
	
	public void clickOnCancelBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, cancelBtn);
		click(driver, cancelBtn);
	}
	
	public void clickOnOkBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, okBtn);
		click(driver, okBtn);
	}

	public void clickOnOkButton(RemoteWebDriver driver) {
		waitForElementVisibility(driver, okbutton);
		click(driver, okbutton);
	}

	public void clickOnWebProofComment(RemoteWebDriver driver) {
		waitForElementVisibility(driver,webProoffCommentBtn);
		click(driver, webProoffCommentBtn);
	}
	
	public void clickOnRejectBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, clickOnReject);
		click(driver, clickOnReject);
		hardWait(2000);
		click(driver,clickOnYesBtn);
	}
	
	public void clickOnApproveBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, clickOnApprove);
		click(driver, clickOnApprove);
		hardWait(2000);
		click(driver,clickOnYesBtn);
	}
	
	public void enterNewUrl(RemoteWebDriver driver,String folderOrFileName) {
		waitForElementVisibility(driver, dialogueBoxText);
		enterData(driver, dialogueBoxText, folderOrFileName);
	}

}
