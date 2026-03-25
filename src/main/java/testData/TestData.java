package testData;

import constants.Constants;
import utils.FileOperations;

public class TestData {
	FileOperations fileOperations = new FileOperations();
	Constants constants = new Constants();
	
	public String getUrl() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "url");
	}
		
	public String getUrlForNonPaidUsers() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "urlForNonPaidUsers");
	}
	
	public String getGmailId(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "gmailId");
	}
	
	public String getTestFolderName() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "newTestFolder");
	}
	
	public String getAcceptRejectTemplateLoginBtn(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "acceptRejectTemplateLoginbutton");
	}
	
	public String getGmailPwd(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "gmailPwd");
	}
	
	public String getUserName(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "userName");
	}

	public String getResetPwd(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "PwdForReset");
	}
	
	public String getUserEmail(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "userEmail");
	}
	
	public String getPassword(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "password");
	}
	
	public String getUserLoginEmail(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "loginEmail");
	}
	
	public String getLoginPassword(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "loginPassword");
	}
	
	public String getInvalidUserEmail(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "invalidUserEmail");
	}
		
	public String getFolderName(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "folderName");
	}
		
	public String getUser2Email(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "User2Email");
	}
	
	public String getUser2Pwd(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "user2Pwd");
	}
	
	
	public String getFolderSharedNoteMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "FolderSharedNote");
	}
	
	public String getFileSharedNoteMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "FileSharedNote");
	}
	
	public String getWorkSpaceSharedNoteMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "WorkSpaceSharedNote");
	}
	
	public String getforgotPwdGmailID() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "forgotPwdGmailId");
	}
	
	public String getInviteeEmail(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "inviteeEmail");
	}
	
	public String getInviteePassword(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "inviteePassword");
	}
	
	public String getNewFileName(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "newFileName");
	}
	
	public String getNewPwd(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "newPwd");
	}
	
	public String getGroupName() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "groupName");
	}
	
	public String getGroupDescription() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "groupDescription");
	}
	
	public String getStatusName() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "statusName"); 
	}
	
	public String getStatusDescription() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "statusDescription");
	}
	
	public String getReviewStatusName() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "firstStatusName");
	}
	
	public String getApprovedStatusName() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "secondStatusName");
	}
	
	public String getPendingStatusName() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "thirdStatusName");
	}
	
	public String getRejectedStatusName() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "fourthStatusName");
	}
	
	public String getUploadedStatusName() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "fifthStatusName");
	}
	
	public String getInvalidPassword() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "invalidPassword");
	}
	
	public String getNewPassword() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "newPassword");
	}
	
	public String getSupportSubject() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "supportSubject");
	}
	
	public String getSupportComment() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "supportComment");
	}
	
	
	public String getForgotPwdPageHeading() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedForgotPasswordPageheading");
	}
		
	public String getNonExistingEmailId() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "nonExistingEmailId");
	}
	
	
	public String getResetPwdPageHeading() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedResetPwdPageHeading");
	}
	
	public String getDiffPwdErrorMsg() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedDiffrentPwdErrorMsg");
	}
	
	
	public String getNonExistingAccountErrorMsg() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedNonExistingAccountErrorMsg");
	}
	public String getPngFile() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "pngFile");
	}
	
	public String getJpgFile() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "jpgFile");
	}
	
	public String getPdfFile() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "pdfFile");
	}
	
	public String getZipFile() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "zipFile");
	}
	
	public String getAudioFile() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "audioFile");
	}
	
	public String getAnimatedGifFile() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "animatedGifFile");
	}
	
	
	public String getVideoFile() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "videofile");
	}
	
	public String getNewPngFile() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "newPngFile");
	}
	
	public String getNewJpgFile() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "newJpgFile");
	}
	
	public String getNewZipFile() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "newZipFile");
	}
	
	public String getNewCPEmail() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "cpEmail");
	}
	
	public String getNewCPPassword() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "cpPassword");
	}
	
	public String getFolderTemplate() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "templateType2");
	}
	
	public String getFileTemplate() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "templateType1");
	}
	
	public String getAcceptAndRejectTemplate() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "templateType3");
	}
	
	public String getCommentNotificationsTemplate() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "templateType5");
	}
	
	public String getRevisionNotificationTemplate() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "templateType6");
	}
	
	public String getResetPwdNotificationTemplate() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "templateType7");
	}
	
	
	public String getWorkSpaceShareTemplate() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "templateType4");
	}
	
	public String getFolderTemplateName() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "folderTemplateName");
	}
	
	public String getFolderTemplateSubject() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "folderTemplateSubject");
	}
	
	public String getFileTemplateName() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "fileTemplateName");
	}
	
	public String getFileTemplateSubject() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "fileTemplateSubject");
	}
	
	public String getWorkSpaceTemplateName() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "WorkSpaceTemplateName");
	}
	
	public String getWorkSpaceTemplateSubject() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "WorkSpaceTemplateSubject");
	}
	
	public String getAcceptRejectTemplateName() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "acceptRejectTemplateName");
	}
	
	public String getAcceptRejectTemplateSubject() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "acceptRejectTemplateSubject");
	}
	
	public String getCommentNotificationTemplateName() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "commentNotificationTemplateName");
	}
	
	public String getCommentNotificationTemplateSubject() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "commentNotificationTemplateSubject");
	}
	
	public String getRevisionNotificationTemplateName() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "revisionNotificationTemplateName");
	}
	
	public String getRevisionNotificationTemplateSubject() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "revisionNotificationTemplateSubject");
	}
	
	public String getResetPwdNotificationTemplateName() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "resetPwdNotificationTemplateName");
	}
	
	public String getResetPwdNotificationTemplateSubject() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "resetPwdNotificationTemplateSubject");
	}
	
	public String getTempFileStatus() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "tempfileStatus");
	}
	
	public String getAppLogo(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "appLogo");
	}
	
	public String getTempFolderOpnBtn() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "templateFolderOpenBtn");
	}

	public String getTempFileOpnBtn() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "templateFileOpenBtn");
	}
	
	
	public String getTempWorkSpaceOpnBtn() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "templateWorkSpaceOpenBtn");
	}
	
	public String getTempBodyAppUrlText() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "tempBodyUrlText");
	}
	
	public String getTempBodyCommentText() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "tempBodyCommentText");
	}
	
	public String getTempBodyDocOpenBtnText() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "tempBodyDocOpenBtnText");
	}
	
	public String getTempBodyDocOpenLinkText() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "tempBodyDocOpenLinkText");
	}
	
	public String getTempBodyDocTitleText() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "tempBodyDocTitleText");
	}
	
	public String getTempBodyDocThumbnailText() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "tempBodyDocThumbnailText");
	}
	
	public String getTempBodyFolderNameText() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "tempBodyFolderNameText");
	}
	
	public String getTempBodyFolderOpnBtnText() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "tempBodyFolderOpnBtnText");
	}
	
	public String getTempBodyFolerOpnLinkText() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "tempBodyFolderOpenLinkText");
	}
	
	public String getTempBodyLogoText() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "tempBodyLogoText");
	}
	
	public String getTempBodyNoteText() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "tempBodyNoteText");
	}
	
	public String getTempBodyStatusText() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "tempBodyStatusText");
	}
	
	public String getTempBodyShareByText() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "tempBodyShareByText");
	}
	
	public String getTempBodySiteNameText() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "tempBodySiteNameText");
	}
	
	public String getTempBodyUserNameText() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "tempBodyUserNameText");
	}
	
	public String getTempBodyWorkSpaceNameText() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "tempBodyWorkSpaceNameText");
	}
	
	public String getTempBodyWorkSpaceOpnBtnText() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "tempBodyWorkSpaceOpnBtn");
	}
	
	public String getTempBodyWorkSpaceOpnLinkText() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "tempBodyWorkSpaceOpnLink");
	}
	
	public String getTempBodyResetPwdBtnText() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "tempBodyResetPwdBtn");
	}
	
	public String getTempBodyResetPwdLinkText() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "tempBodyResetPwdLink");
	}
	
	
	public String getCompanyName() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "companyName");
	}
	
	public String getSmtpHostName() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "smtpHostName");
	}
	
	public String getSmtpUserName() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "smtpUserName");
	}
	
	public String getSmtpPwd() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "smtpPassword");
	}
	
	public String getSmtpPortNo() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "smtpPortNo");
	}
	
	public String getSmtpSSlProtocol() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "smtpProtocolType1");
	}
	
	public String getSmtTlsProtocol() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "smtpProtocolType2");
	}
	
	public String getWebProofName() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedWebProofName");
	}
	
	public String getNewWebProofName() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedNewWebProofName");
	}
	
	public String getInvalidWebProofText() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedInvalidWebProofMsg");
	}
	
	
	public String getTeamRole1() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "teamRole1");
	}
	
	public String getTeamRole2() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "teamRole2");
	}
	
	public String getTeamRole3() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "teamRole3");
	}
	
		
		
	//*****************GET VERIFICATION DATA********************//
	

	public String getExpectedInvalidEmailErrorMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedInvalidEmailErrorMsg");
	}
	
	public String getExpectedInvalidPasswordErrorMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedInvalidPasswordErrorMsg");
	}
	
	public String getExpectedSignInPageTxt(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedLoginText");
	}
	
	public String getExpectedAlreadyRegisteredEmailMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedAlreadyRegisteredEmailErrorMsg");
	}
	
	public String getExpectedFolderCreatedMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedFolderCreatedMsg");
	}
	
	public String getExpectedFolderRenamedMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedFolderRenameMsg");
	}
	
	public String getExpectedFolderTrashedMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedFoldertrashedMsg");
	}
	
	public String getExpectedFolderSharedMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedFolderSharedMsg");
	}
	
	public String getExpectedFileRenamedMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedFileRenamedMsg");
	}
	
	public String getExpectedFileSharedMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedFileSharedMsg");
	}

	public String getExpectedFileStarredMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedFileStarredMsg");
	}
	
	public String getExpectedFileRemovedFromStarredMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedFileRemovedFromStarredMsg");
	}
	
	public String getExpectedFileSetExpiryMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedFileSetExpiaryDateMsg");
	}
	
	public String getExpectedFileMovedMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedFileMovedMsg");
	}
	
	public String getExpectedPwdSuccesfullyChangedMsg() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedPwdChangedSuccesfullyMsg");
	}
	
	public String getExpectedLinkSuccesFullSentMsg() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedResetPwdLinkSentMsg");
	}
		
	public String getExpectedMsgForNoStarredFiles() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedNoStarredMsg");
	}
		
	public String getExpectedCreateMailGroupMsg() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedMailGroupCreatedMsg");
	}
	
	public String getExpectedEditMailGroupMsg() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedMailGroupEditMsg");
	}

	public String getExpectedDeleteMailGroupMsg() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedMailGroupDeleteMsg");
	}
	
	public String getExpectedCreateWorkSpaceMsg() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedWorkSpaceCreateMsg");
	}
	
	public String getExpectedSharedWorkSpaceMsg() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedWorkSpaceSharedMsg");
	}
		
	public String getExpectedWorkSpaceDeleteMsg() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedWorkSpaceDeleteMsg");
	}
	
	public String getExpectedWorkSpaceRenameMsg() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedWorkSpaceRenameMsg");
	}
		
	
	public String getexpectedStatusAddedMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedStatusAddedMsg");
	}
	
	public String getExpectedStatusEditedMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedStatusEditedMsg");
	}
	
	public String getExpectedStatusDeletedMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedStatusDeletedMsg");
	}
		
	public String getExpectedStatusAddedMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedStatusAlreadyAddedMsg");
	}
	
	public String getExpectedStatusChangedMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedStatusChangedMsg");
	}
	
	public String getExpectedFileRestoredMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedFileRestoredMsg");
	}
	
	public String getExpectedFolderRestoredMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedFolderRestoredMsg");
	}
	
	public String getExpectedFolderDeletedMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedFolderDeletedMsg");
	}
	
	public String getExpectedFileDeletedMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedFileDeletedMsg");
	}
	
	public String expectedNoTrashFilesMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedNoTrashMsg");
	}
	
	public String expectedPwdChangedMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedPwdChangedMsg");
	}
	
	public String getChangePasswordPageHeading() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedChangePwdPageheadingTxt");
	}
	
	public String getExpectedInvalidPwdLengthMsg() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedInvalidPwdLengthMsg");
	}
	
	public String getExpectedInvalidPwdMsg() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedInvalidPwdMsg");
	}
	
	public String getExpectedFeedbackSendMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedFeedBackSendMsg");
	}
	
	public String getImageNameForRecentSection(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "imageNameForRecent");
	}
	
	public String getExpectedStatusChangeMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedStatusChangeMsg");
	}
	
	public String getExpectedFileTrashedMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedFiletrashedMsg");
	}
	
	public String getExpectedTempCreateMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedTemplateCreateMsg");
	}
	
	public String getExpectedTempEditMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedTemplateEditMsg");
	}
	
	public String getExpectedTempDeleteMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedTemplateDeleteMsg");
	}
	
	public String getExpectedTempAlreadyCreatedMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedTemplateAlreadyCreatedMsg");
	}
	
	public String getExpectedPlanPageText(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedPlanPageText");
	}
	
	public String getExpectedProfileUpdatedMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedProfileUpdatedMsg");
	}
	
	public String getGmailSignInAccountEmail(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "gmailSignInAccountEmail");
	}
	
	public String getGmailSignInAccountPassword(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "gmailSignInAccountPassword");
	}
	
	public String getExpecetdServerReadyMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedServerReadyMsg");
	}
	
	public String getExpectedAlertBoxMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedAlertBoxMsg");
	}
	
	
	public String getExpectedDirName(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedDirName");
	}
	
	public String getTeamMailID(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "teamMailId");
	}
	
	public String getExpectedFileUnSharedMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedFileUnsharedMsg");
	}
	
	public String getFileSharedDefaultMailSubject(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedFileSharedDefaultMailSubject");
	}
	
	public String getFolderSharedDefaultMailSubject(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedFolderShareDefaultMailSubject");
	}
	
	public String getWorkSpaceSharedDefaultMailSubject(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedWorkSpaceShareDefaultMailSubject");
	}
	
	public String getApproveFileDefaultMailSubject(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedApproveFileDefaultMailSubject");
	}
	
	public String getInvitationDefaultMailSubject(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedInvitationDefaultMailSubject");
	}
	
	
	public String getRejectFileDefaultMailSubject(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedRejectFileDefaultMailSubject");
	}
	
	
	public String getExpectedWebProofCreatedMsg() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedWebProofCreatedMsg");
	}
	
	public String getExpectedWebLinkRenamedMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH,"expectedWebLinkRenamedMsg");
	}
	
	public String getExpectedApprovedActivityLogMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH,"expectedApprovedActivityLogMsg");
	}
	
	public String getExpectedRejectedActivityLogMsg(){
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH,"expectedRejectedActivityLogMsg");
	}
	
	public String getExpectedUrlName() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedUrl");	
	}
	
	public String getExpectedTeamAddedMsg() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedTeamCreatedMsg");
	}
	
	public String getExpectedTeamUpdatedMsg() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedTeamUpdatedMsg");	
	}
	
	public String getExpectedTeamDeletedMsg() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedTeamDeletetedMsg");	
	}
	
	
	public String getExpectedMailExistMsg() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedAlreadyAddedEmailMsg");	
	}
	
	
	/////
	public String getExpectedNewWebProofText() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedNewWebProofText");
	}

	public String getExpectedHttpType() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "httpType");
	}
	public String getExpectedHttpsType() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "httpsType");
	}
	
	public String getExpectedResetPwdLink() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "templateBodyResetPwdLink");
	}
	
	public String getExpectedResetPwdBtnText() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "templateResetPwdBtn");
	}
	
	public String getExpectedVersionIncrementedMsg() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedVersionIncrementedMsg");
	}
	
	public String getExpectedAlreadyAddedGroupMsg() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedAlreadyAddedGroupMsg");
	}
	
	public String getExpectedEmailRequiredMsg() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedEmailRequiredMsg");
	}
	
	public String getExpectedExpirySetActivityLogMsg() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedExpirySetActivityLogMsg");
	}
	
	public String getExpectedFileApprovedMsg() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedFileApprovedMsg");
	}
	
	public String getExpectedFileRejectedMsg() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedFileRejectedMsg");
	}
	
	public String getExpectedMyDocumentsPageHeadingTxt() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedMyDocumentsPageHeadingTxt");
	}
	
	public String getExpectedLoginAlertBoxBodyTxt() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedLoginAlertBoxBodyTxt");
	}
	
	public String getExpectedBillBoxAddTxt() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedBillBoxAddTxt");
	}

	public String getAddressChangeTxt() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "expectedAddressChangeTxt");
	}
	
	public String getInvalidAddressTxt() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "InvalidAddressTxt");
	}

	public String getInvalidAlertTxt() {
		return fileOperations.getValueFromPropertyFile(constants.TestData_FILE_PATH, "InvalidAlertTxt");
	}

	
	
	

}
