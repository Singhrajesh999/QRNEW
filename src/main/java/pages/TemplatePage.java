package pages;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import utils.ReadingEmails;

public class TemplatePage extends BasePage {

	ReadingEmails readingEmails= new ReadingEmails();

	//**********************LOCATORS***********************//

	By newtemplateBtn=By.xpath("//button[text()='New Template']");
	By emailFunDropDownArrow=By.xpath("//div//nz-select[@formcontrolname='funcId']");
	By templateList=By.xpath("//nz-option-item[contains(@class,'ant-select-item')]");
	By templateNameField=By.xpath("//input[@formcontrolname='name']");
	By subjectField=By.xpath("//input[@formcontrolname='subject']");
	By mailtemplateBody=By.xpath("//div[@role='textbox']");
	By saveBtn=By.xpath("//button[@type='submit' and text()='Save']");
	By pageLoader=By.xpath("//mat-progress-spinner");
	By deleteTemplateBtn = By.xpath("//qr-email-list//i[contains(@class,'fe fe-trash')]");
	By okBtn=By.xpath("//qr-confirmation-dialog//button[text()='OK']");
    By tempHeader=By.xpath("//div[@role='tab' and text()=' Templates ']");
    By clickOnCancelBtn= By.xpath("//div//button[contains(@class,'ant') and text()='Cancel']");
	//*******************UNIT ACTIONS****************//

	/**
	 * @param driver
	 * @param templateName
	 */
	public void enterTemplateName(RemoteWebDriver driver,String templateName) {
		waitForElementVisibility(driver, templateNameField);
		enterData(driver, templateNameField, templateName);
	}

	/**
	 * @param driver
	 * @param templateSubject
	 */
	public void enterTemplateSubject(RemoteWebDriver driver,String templateSubject) {
		waitForElementVisibility(driver, subjectField);

		enterData(driver, subjectField, templateSubject);
	}

	public void clickDeleteAllExistingTemplate(RemoteWebDriver driver)
	{
		hardWait(2000);
		if(getWebElements(driver, deleteTemplateBtn).size()>0) {
			if(checkIfElementIsClickable(driver, deleteTemplateBtn)) {
				for (int i = 0; i < getWebElements(driver, deleteTemplateBtn).size(); i++) {
					waitForElementVisibility(driver, getWebElements(driver, deleteTemplateBtn).get(i));
					getWebElements(driver, deleteTemplateBtn).get(i).click();
					clickOnOKBtn(driver);
					waitForElementInVisibility(driver,By.xpath("//div[contains(@class,'loader-text')]"),30);
					hardWait(4000);

				}
			}
		}
	}

	/**
	 * @param driver
	 */
	public void clickNewTemplateBtn(RemoteWebDriver driver) {
		clickDeleteAllExistingTemplate(driver);
		waitForElementInVisibility(driver, pageLoader,10);
		hardWait(1500);
		waitForElementVisibility(driver, newtemplateBtn);
		click(driver, newtemplateBtn);
	}

	/**
	 * @param driver
	 */
	public void clickTemplateNewBtn(RemoteWebDriver driver) {
		waitForElementInVisibility(driver, pageLoader,10);
		hardWait(1500);
		waitForElementVisibility(driver, newtemplateBtn);
		click(driver, newtemplateBtn);
	}

	public void clickOnTemplateBodyOptionList(RemoteWebDriver driver,ArrayList<String> expOptionValues){
		switchToIFrame(driver, By.xpath("//iframe[@class='cke_wysiwyg_frame cke_reset']"));
		click(driver, By.xpath("//body[contains(@class,'cke_editable cke_editable_themed')]"));
		//click(driver, By.xpath("//div[@role='textbox']"));s
		switchOutFromIframe(driver);
		int flag=0;
		List<WebElement> allOptionList=getWebElements(driver, By.xpath("//div[contains(@class,'chip-container')]//div"));
		for(WebElement options:allOptionList) {
			if(options.getText().trim().equals(expOptionValues.get(flag))) {
				options.click();
				switchToIFrame(driver, By.xpath("//iframe[@class='cke_wysiwyg_frame cke_reset']"));

				getWebElement(driver, By.xpath("//body[contains(@class,'cke_editable cke_editable_themed')]/p[last()]")).sendKeys(Keys.ENTER);

				//		getWebElement(driver, By.xpath("//div[@role='textbox']/p[last()]")).sendKeys(Keys.ENTER);
				switchOutFromIframe(driver);
				flag++;
			}
			if(flag==expOptionValues.size()) {
				break;
			}
		}
	}

	//	public void clickOnTemplateBodyOptionList(RemoteWebDriver driver,ArrayList<String> expOptionValues){
	//			switchToIFrame(driver, By.xpath("//iframe[@class='cke_wysiwyg_frame cke_reset']"));
	//			click(driver, By.xpath("//body[contains(@class,'cke_editable cke_editable_themed')]"));
	//		
	//			//click(driver, By.xpath("//body[contains(@class,'cke_editable cke_editable_themed')]"));
	//
	//		//	click(driver, By.xpath("//div[@role='textbox']"));
	//
	//			switchOutFromIframe(driver);
	//			int flag=0;
	//			List<WebElement> allOptionList=getWebElements(driver, By.xpath("//mat-chip//span"));
	//			for(WebElement options:allOptionList) {
	//				if(options.getText().trim().equals(expOptionValues.get(flag))) {
	//					options.click();
	//					switchToIFrame(driver, By.xpath("//iframe[@class='cke_wysiwyg_frame cke_reset']"));
	//					
	//				getWebElement(driver, By.xpath("//body[contains(@class,'cke_editable cke_editable_themed')]/p[last()]")).sendKeys(Keys.ENTER);
	//
	//			//	getWebElement(driver, By.xpath("//div[@role='textbox']/p[last()]")).sendKeys(Keys.ENTER);
	//					switchOutFromIframe(driver);
	//					flag++;
	//				}
	//				if(flag==expOptionValues.size()) {
	//					break;
	//				}
	//			}
	//		}

	/**
	 * @param driver
	 */
	public void clickTemplateBody(RemoteWebDriver driver) {
		waitForElementVisibility(driver, mailtemplateBody);
		click(driver, mailtemplateBody);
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
	public void clickOnOKBtn(RemoteWebDriver driver) {
		waitForElementVisibility(driver, okBtn);
		waitForElementClickability(driver, okBtn);
		click(driver, okBtn);
	}

	/**Used to Select Template Type
	 * @param driver
	 * @param expName
	 */
	public void SelectTemplateType(RemoteWebDriver driver,String expName) {
		waitForElementVisibility(driver, emailFunDropDownArrow);
		hardWait(3000);
		click(driver, emailFunDropDownArrow);
		List<WebElement> allListValues=getWebElements(driver, templateList);
		waitForvisibilityOfAllElements(driver, allListValues);
		for(WebElement value:allListValues) {
			waitForElementVisibility(driver, value);
			if(value.getText().trim().contains(expName)) {
				waitForElementClickability(driver, value);
				scrollToElement(driver, value);
				value.click();
				break;
			}
		}
	}

	public void clickEditIcon(RemoteWebDriver driver,String expectedFilename) {
		hardWait(2000);
		List<WebElement> allfolderList=getWebElements(driver, By.xpath("//table//tbody//tr"));
		waitForvisibilityOfAllElements(driver, allfolderList);
		hardWait(2000);
		for(WebElement list:allfolderList) {
			if(list.findElement(By.xpath("//td[text()='"+expectedFilename+"']")).getText().trim().contains(expectedFilename)) {
				list.findElement(By.xpath("//span//i[contains(@class,'fe fe-edit-2')]")).click();
				break;		
			}
		}
	}

	public void clickDeleteIcon(RemoteWebDriver driver,String expectedFilename) {
		hardWait(4000);
		List<WebElement> allfolderList=getWebElements(driver, By.xpath("//tbody//tr[contains(@class,'ant-table-row')]"));
		waitForvisibilityOfAllElements(driver, allfolderList);
		for(WebElement list:allfolderList) {
			if(list.findElement(By.xpath("//td[text()='"+expectedFilename+"']")).getText().trim().contains(expectedFilename)) {
				list.findElement(By.xpath("//span//i[contains(@class,'fe fe-trash cursor-pointer')]")).click();
				click(driver,okBtn);
				break;		
			}
		
		}
	}

	//***************GET METHODS****************//

	/**
	 * @param driver
	 * @param userName
	 * @param password
	 * @param subject
	 * @throws Exception
	 */
	public String[] getMailBody(RemoteWebDriver driver,String userName,String password,String subject,String mailBodyUniqueContent) throws Exception {
		String body=readingEmails.getMailBodyContent(userName, password, subject, mailBodyUniqueContent);
		String removeSpace = body.replaceAll("<p>&nbsp;</p>", "");
		String finalMailBody=removeSpace.replaceAll("<p>", "");	
		String[] actualMailBody=finalMailBody.split("</p>");
		return actualMailBody;
	}

	public List<String> getAllTemplateNames(RemoteWebDriver driver) {
		hardWait(2000);
		List<WebElement> allTemplateList=getWebElements(driver, By.xpath("//table//tbody//tr//td[1]"));
		List<String> options = new ArrayList<>();
		hardWait(2000);
		for(WebElement tempList : allTemplateList) {
			String name = tempList.getText().trim();
			options.add(name);
		}
		return options;
	}

	public void clickOnTemplateHeader(RemoteWebDriver driver) {
		waitForElementVisibility(driver, tempHeader);
		click(driver, tempHeader);
		
	}

	public void clickOnCancelBtn(RemoteWebDriver driver) {
		
		waitForElementVisibility(driver,clickOnCancelBtn );
		click(driver,clickOnCancelBtn );		
		
	}

}


