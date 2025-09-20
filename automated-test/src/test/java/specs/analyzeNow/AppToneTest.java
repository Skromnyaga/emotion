package specs.analyzeNow;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import specs.BaseTest;

import static specs.BaseConstant.Accounts.ACCOUNT_ID;
import static specs.BaseConstant.Accounts.NEW_UNIQUE_COMPANY;
import static specs.BaseConstant.AppToneErrors.NOTIFY_TOO_LOW_BALANCE;
import static specs.BaseConstant.AppToneData.*;
import static specs.BaseConstant.LoginInformation.*;
import static specs.BaseConstant.SelenideElements.*;

public class AppToneTest extends BaseTest {

    @Description("Check that Settings, Reports and Questionnarie tabs is visible for Admin")
    @Severity(SeverityLevel.BLOCKER)
    @Test
    public void appToneTablesByAdmin() {
        loginPage.logout();
        loginPage.login(DEFAULT_APPTONE_USER, PASSWORD2);
        sidebarBlock.openingAnalyzeNow();
        sidebarBlock.openingAppTone();
        appTonePage.checkingQuestionnairesTabs();
        appTonePage.openQuestionnarieTab();
        appTonePage.checkingQuestionnairesManagementTabTable();
        appTonePage.openHistoryTab();
        appTonePage.checkingHistoryTab();
        appTonePage.checkReportsColumnsAreVisible();
    }

    @Description("Check that filter by choosen questionnaire name is work on the reports tab")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkingWorkOfFilterByQuestionnaireNameReports() {
        loginPage.logout();
        loginPage.login(DEFAULT_APPTONE_USER, PASSWORD2);
        sidebarBlock.openingAnalyzeNow();
        sidebarBlock.openingAppTone();
        appTonePage.openHistoryTab();
        appTonePage.chooseFilterByAtestOfQuestionnaireReportsTab();
        appTonePage.checkSearchByInput(QUESTIONARIE_ATEST, QUESTIONARIE_MAIN_TEST);
    }

    @Description("Check that filter by choosen status is work on the reports tab")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkFilterByCompletedStatusReports() {
        loginPage.logout();
        loginPage.login(DEFAULT_APPTONE_USER, PASSWORD2);
        sidebarBlock.openingAnalyzeNow();
        sidebarBlock.openingAppTone();
        appTonePage.openHistoryTab();
        appTonePage.chooseFilterByStatusReports(COMPLETED_STATUS);
        appTonePage.checkSearchByInput(COMPLETED_STATUS_TEXT, CANCELED_STATUS_TEXT);
    }

    @Description("Check that filter by choosen status is work on the reports tab")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkFilterByFailedStatusReports() {
        loginPage.logout();
        loginPage.login(DEFAULT_APPTONE_USER, PASSWORD2);
        sidebarBlock.openingAnalyzeNow();
        sidebarBlock.openingAppTone();
        appTonePage.openHistoryTab();
        appTonePage.chooseFilterByStatusReports(FAILED_STATUS);
        appTonePage.checkSearchByInput(FAILED_STATUS_TEXT, CANCELED_STATUS_TEXT);
    }

    @Description("Check that filter by choosen status is work on the reports tab")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkFilterByCanceledStatusReports() {
        loginPage.logout();
        loginPage.login(DEFAULT_APPTONE_USER, PASSWORD2);
        sidebarBlock.openingAnalyzeNow();
        sidebarBlock.openingAppTone();
        appTonePage.openHistoryTab();
        appTonePage.chooseFilterByStatusReports(CANCELED_STATUS);
        appTonePage.checkSearchByInput(CANCELED_STATUS_TEXT, COMPLETED_STATUS_TEXT);
    }

    @Description("Check that all columns are visible for report table")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkAppToneReportsColumnsAreExists() {
        loginPage.logout();
        loginPage.login(DEFAULT_APPTONE_USER, PASSWORD2);
        sidebarBlock.openingAnalyzeNow();
        sidebarBlock.openingAppTone();
        appTonePage.openHistoryTab();
        appTonePage.checkReportsColumnsAreVisible();
    }

    @Description("Check that Templates tab opens first if My questionnaire tab is empty")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkThatTemplatesTabOpensFirst() {
        loginPage.logout();
        loginPage.login(EMPTY_APPTONE_USER, DEFAULT_USER_PASS);
        sidebarBlock.openingAnalyzeNowWithoutDiscoveryReportAnalyzeFile();
        sidebarBlock.openingAppTone();
        appTonePage.openQuestionnarieTab();
        appTonePage.checkThatUserOnTheTemplatesTab();
        customFramework.checkThatActivityIsExistById(PUBLICK_ACTIVITY_APPTONE);
        appTonePage.openMyQuestionnaireTab();
        customFramework.checkThatActivityIsNotExistById(PUBLICK_ACTIVITY_APPTONE);
    }

    @Description("Check that MyQuestionnaire tab opens first if My questionnaire tab is not empty")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkThatMyQuestionnaireTabOpensFirst() {
        loginPage.logout();
        loginPage.login(DEFAULT_APPTONE_USER, PASSWORD2);
        sidebarBlock.openingAnalyzeNow();
        sidebarBlock.openingAppTone();
        appTonePage.openQuestionnarieTab();
        appTonePage.checkThatUserOnTheMyQuestionnaireTab();
        customFramework.checkThatActivityIsExistById(ATEST_ACTIVITY_APPTONE);
    }

    @Description("Check copie of the templates")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkOfCopiedTemplate() {
        loginPage.logout();
        loginPage.login(ORG_APPTONE_ADMIN, DEFAULT_USER_PASS);
        sidebarBlock.openingAnalyzeNowViaAppToneAdmin();
        sidebarBlock.openingAppTone();
        appTonePage.openQuestionnarieTab();
        appTonePage.openTemplatesTab();
        appTonePage.copieTemplate(COPIE_PUBLICK_ACTIVITY_APPTONE);
        appTonePage.openMyQuestionnaireTab();
        Selenide.refresh();
        Configuration.timeout = 10000;
        customFramework.checkThatActivityIsExistByName(PUBLICK_ACTIVITY_NAME_APPTONE);
        appTonePage.clickEditIcon(PUBLICK_COPY_EDIT_ID, PUBLICK_ACTIVITY_NAME_APPTONE);
        appTonePage.deleteTemplate();
        customFramework.checkThatActivityIsNotExistByName(PUBLICK_ACTIVITY_NAME_APPTONE);
        appTonePage.openTemplatesTab();
        customFramework.checkThatActivityIsExistById(PUBLICK_ACTIVITY_APPTONE);

    }

    @Description("Check that you can restore an archived questionnaire; after restoration it appears in the My Questionnaires tab")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkArchiveAndRestoreTemplate() {
        loginPage.logout();
        loginPage.login(ORG_APPTONE_ADMIN, DEFAULT_USER_PASS);
        sidebarBlock.openingAnalyzeNowViaAppToneAdmin();
        sidebarBlock.openingAppTone();
        appTonePage.openQuestionnarieTab();
        appTonePage.openMyQuestionnaireTab();
        customFramework.checkThatActivityIsExistById(ARCHIVE_ACTIVITY_APPTONE);
        appTonePage.clickEditIcon(ARCHIVE_QUESTIONNAIRE_EDIT_ICON, ARCHIVE_QUESTIONNAIRE_ID);
        appTonePage.archiveTemplate();
        customFramework.checkThatActivityIsNotExistById(ARCHIVE_ACTIVITY_APPTONE);
        appTonePage.clickOnArchiveToggle();
        customFramework.checkThatActivityIsExistById(ARCHIVE_ACTIVITY_APPTONE);
        appTonePage.restoreTemplateFromArchive( ARCHIVE_QUESTIONNAIRE_ID, ARCHIVE_QUESTIONNAIRE_EDIT_ICON);
        customFramework.checkThatActivityIsNotExistById(ARCHIVE_ACTIVITY_APPTONE);
        appTonePage.clickOnArchiveToggle();
        customFramework.checkThatActivityIsExistById(ARCHIVE_ACTIVITY_APPTONE);
    }

    @Description("Check that after send survey to the second account, the survey is appear ih the second account")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkThatWorkingOfShareFeature() {
        sidebarBlock.openingAnalyzeNow();
        sidebarBlock.openingAppTone();
        appTonePage.openQuestionnarieTab();
        appTonePage.shareWithQuestionnaire(ACCOUNT_ID);
        loginPage.logout();
        loginPage.login(ORG_APPTONE_ADMIN, DEFAULT_USER_PASS);
        sidebarBlock.openingAnalyzeNowViaAppToneAdmin();
        sidebarBlock.openingAppTone();
        appTonePage.openQuestionnarieTab();
        customFramework.checkThatActivityIsExistByName(ATEST_ACTIVITY_APPTONE_FOOTER);
        appTonePage.clickEditIcon(ATEST_EDIT_ID, ATEST_ACTIVITY_APPTONE_FOOTER);
        appTonePage.deleteTemplate();
        customFramework.checkThatActivityIsNotExistByName(ATEST_ACTIVITY_APPTONE_FOOTER);
    }

    @Description("Check validation fields for Send To Customer")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkValidationSendToCustomer() {
        loginPage.logout();
        loginPage.login(DEFAULT_APPTONE_USER, PASSWORD2);
        sidebarBlock.openingAnalyzeNow();
        sidebarBlock.openingAppTone();
        appTonePage.openQuestionnarieTab();
        appTonePage.openMyQuestionnaireTab();
        appTonePage.checkingSendToCustomer("Daniel", SEND_TO_CUSTOMER_PHONE);
    }

    @Description("Check validation of name field for Send To Customer")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkValidationOfNameFieldSendToCustomer() {
        loginPage.logout();
        loginPage.login(DEFAULT_APPTONE_USER, PASSWORD2);
        sidebarBlock.openingAnalyzeNow();
        sidebarBlock.openingAppTone();
        appTonePage.openQuestionnarieTab();
        appTonePage.openMyQuestionnaireTab();
        appTonePage.checkingNameFiledValidationSendToCustomer("Daniel", DANIEL_PHONE_NUMBER);
    }

    @Description("Check closing of Send To Customer window")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkCloseSendToCustomer() {
        loginPage.logout();
        loginPage.login(DEFAULT_APPTONE_USER, PASSWORD2);
        sidebarBlock.openingAnalyzeNow();
        sidebarBlock.openingAppTone();
        appTonePage.openQuestionnarieTab();
        appTonePage.openMyQuestionnaireTab();
        appTonePage.checkingClosingOfSendToCustomer();
        customFramework.checkThatActivityIsExistById(ATEST_ACTIVITY_APPTONE);
    }

    @Description("Check validation fields for Settings tab")
    @Severity(SeverityLevel.NORMAL)
    @Disabled
    @Test
    public void checkValidationSettingsTab() {
        loginPage.logout();
        loginPage.login(ORG_APPTONE_ADMIN, DEFAULT_USER_PASS);
        sidebarBlock.openingAnalyzeNowViaAppToneAdmin();
        sidebarBlock.openingAppTone();
        appTonePage.checkingValidationOnTheSettingsTabFields("1", "1", "1");
    }
    @Description("Check that after click on Pullback icon, status change to Admin")//*[name()='path' and contains(@d,'M12 2.2495')]
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkPullBackFeature() {
        loginPage.logout();
        loginPage.login(DEFAULT_APPTONE_USER, PASSWORD2);
        sidebarBlock.openingAnalyzeNow();
        sidebarBlock.openingAppTone();
        appTonePage.openQuestionnarieTab();
        appTonePage.sendToCustomer(NEW_UNIQUE_COMPANY, DANIEL_PHONE_NUMBER, ATEST_ACTIVITY_APPTONE);
        appTonePage.openHistoryTab();
        appTonePage.checkingPullBackIconFeature();
    }

    @Description("Check that after click on Delete icon, report disappear from the Report table")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkDeleteFeatureFromReportTable() {
        loginPage.logout();
        loginPage.login(DEFAULT_APPTONE_USER, PASSWORD2);
        sidebarBlock.openingAnalyzeNow();
        sidebarBlock.openingAppTone();
        appTonePage.openQuestionnarieTab();
        appTonePage.sendToCustomer(NEW_UNIQUE_COMPANY, DANIEL_PHONE_NUMBER, ATEST_ACTIVITY_APPTONE);
        appTonePage.openHistoryTab();
        appTonePage.deleteReportFromReportsTab();
    }

    @Description("Check that error appear if user has too low balance")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkErrorTooLowBalance() {
        loginPage.logout();
        loginPage.login(LOW_BALANCE_LOGIN, DEFAULT_USER_PASS);
        sidebarBlock.openingAnalyzeNow();
        sidebarBlock.openingAppTone();
        appTonePage.openQuestionnarieTab();
        appTonePage.sendToCustomer(NEW_UNIQUE_COMPANY, DANIEL_PHONE_NUMBER, PUBLICK_COPY_ACTIVITY_APPTONE);
        customFramework.checkThatNotifyErrorMessageIsAppear(NOTIFY_TOO_LOW_BALANCE);
    }

//    @Description("Check that data of the questionnarie is edited after click on Save button")
//    @Severity(SeverityLevel.BLOCKER)
//    @Test
//    @Disabled
//    public void editQuestionnaire() {
//        sidebarBlock.openingAnalyzeNow();
//        sidebarBlock.openingAppTone();
//        appTonePage.openQuestionnarieTab();
//
//        appTonePage.clickEditIcon(TEST_QUESTIONNAIRE_EDIT_ICON);
//        appTonePage.editQuestionnaireGeneralTab(EDIT_QUESTION_NAME, EDIT_QUESTION_DESCRIPTION);
//        appTonePage.editQuestionnaireTopicsTab(EDIT_QUESTION_CLOSING_AREA, EDIT_QUESTION_RETRY_MESSAGE);
//        appTonePage.editQuestionnaireGptTab(EDIT_QUESTION_GPT_MESSAGE, EDIT_QUESTION_TEMPERATURE, EDIT_QUESTION_IMAGE);
////        appTonePage.editQuestionsSpreadsheet(EDIT_TOPIC_TITLE, EDIT_QUESTION_TEXT);
//
//        sidebarBlock.openingAppTone();
//        appTonePage.openQuestionnarieTab();
//        appTonePage.checkNameAndDescriptionOfEditedSurvey(EDIT_QUESTION_NAME, EDIT_QUESTION_DESCRIPTION);
//
//        appTonePage.clickEditIcon(TEST_QUESTIONNAIRE_EDIT_ICON);
////        appTonePage.checkEditedQuestionsSpreadsheet(EDIT_TOPIC_TITLE, EDIT_QUESTION_TEXT);
//        appTonePage.editQuestionnaireGeneralTab(RETURN_QUESTION_NAME, RETURN_QUESTION_DESCRIPTION);
//        appTonePage.editQuestionnaireTopicsTab(RETURN_QUESTION_CLOSING_MESSAGE, RETURN_QUESTION_RETRY_MESSAGE);
//        appTonePage.editQuestionnaireGptTab(RETURN_QUESTION_GPT, RETURN_QUESTION_TEMPERATURE, RETURN_QUESTION_IMAGE);
////        appTonePage.editQuestionsSpreadsheet(RETURN_TOPIC_TITLE, RETURN_QUESTION_TITLE);
//
//        sidebarBlock.openingAppTone();
//        appTonePage.openQuestionnarieTab();
//        appTonePage.checkNameAndDescriptionOfEditedSurvey(RETURN_QUESTION_NAME, RETURN_QUESTION_DESCRIPTION);
//        appTonePage.clickEditIcon(TEST_QUESTIONNAIRE_EDIT_ICON);
////        appTonePage.checkEditedQuestionsSpreadsheet(RETURN_TOPIC_TITLE, RETURN_QUESTION_TITLE);
//    }

}
