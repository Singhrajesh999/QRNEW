package testData;

import constants.Constants;
import utils.FileOperations;

public class CustomUrlData {
	FileOperations fileOperations = new FileOperations();
	Constants constants = new Constants();
	
	public String getCustomUrl() {
		return fileOperations.getValueFromPropertyFile(constants.CustomUrlData_FILE_PATH, "customUrl");
	}
	
	public String getCustomUrlOwnerEmail() {
		return fileOperations.getValueFromPropertyFile(constants.CustomUrlData_FILE_PATH, "customUrlOwner");
	}
	
	public String getCustomUrlOwnerPwd() {
		return fileOperations.getValueFromPropertyFile(constants.CustomUrlData_FILE_PATH, "customUrlOwnerPwd");
	}
	
	public String getCustomUrlUser1() {
		return fileOperations.getValueFromPropertyFile(constants.CustomUrlData_FILE_PATH, "customUrlUser1");
	}
	
	public String getCustomUrlUser2() {
		return fileOperations.getValueFromPropertyFile(constants.CustomUrlData_FILE_PATH, "customUrlUser2");
	}
	
	public String getCustomUrlUserPwd() {
		return fileOperations.getValueFromPropertyFile(constants.CustomUrlData_FILE_PATH, "customUrlUserPwd");
	}
	
	public String getStatusName() {
		return fileOperations.getValueFromPropertyFile(constants.CustomUrlData_FILE_PATH, "statusName"); 
	}
	
	public String getStatusDescription() {
		return fileOperations.getValueFromPropertyFile(constants.CustomUrlData_FILE_PATH, "statusDescription");
	}
	
	
	
}
