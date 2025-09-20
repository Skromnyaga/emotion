package specs.analyzeNow;

import com.codeborne.selenide.Configuration;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import specs.BaseTest;
import utils.CustomFramework;

import static specs.BaseConstant.AppToneData.*;
import static specs.BaseConstant.EmotionalDiamond.BACKGROUND_NOISE;
import static specs.BaseConstant.FeelGptAi.*;
import static specs.BaseConstant.FilesForAnalysis.*;
import static specs.BaseConstant.LoginInformation.*;
import static specs.BaseConstant.ProjectInformation.APPROVE_ACTION;
import static specs.BaseConstant.SelenideElements.*;

public class EmotionalDiamondTest extends BaseTest {

    @Description("")
    @Severity(SeverityLevel.BLOCKER)
    @Test
    public void advancedInsightAppAnalyseVideo() {
        sidebarBlock.openingEmotionalDiamond();
        emotionalDiamondPage.selectAdvancedInsightsApp();
        CustomFramework.uploadFile(CLINTON_MP4);
        emotionalDiamondPage.analyzingFile();
        emotionalDiamondPage.checkingLoaderPage();
        emotionalDiamondPage.checkingResultsOfAnalysis();
        emotionalDiamondPage.checkPlayerAnalyzeResults();
        profilesMethods.checkStressProfileHrm();
        profilesMethods.checkMoodProfileHrm();
        profilesMethods.checkBehavioralProfileHrm();
        profilesMethods.checkEmotionProfileHrm();
        profilesMethods.checkLogicalProfileHrm();
        profilesMethods.checkAtmosphereProfileHrm();
        emotionalDiamondPage.startingNewAnalysis();
    }

    @Description("")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkThatActivitiesAppearWithDescription() {
        sidebarBlock.openingEmotionalDiamond();
        emotionalDiamondPage.checkingEmotionalDiamondActivities();
    }

    @Description("")
    @Severity(SeverityLevel.BLOCKER)
    @Disabled
    @Test
    public void employeeInterviewAppAnalyseVideo() {
        loginPage.logout();
        loginPage.login(USER_WITHOUT_PREMIUM_SERVICES_2, DEFAULT_USER_PASS);
        sidebarBlock.openingEmotionalDiamond();
        emotionalDiamondPage.checkPremiumPopup();
        sidebarBlock.openingAccount();
        sidebarBlock.openingBilling();
        sidebarBlock.openingPayment();
        paymentPage.addCreditCard();
        sidebarBlock.openingEmotionalDiamond();
        emotionalDiamondPage.selectEmployeeInterviewApp();
        emotionalDiamondPage.uploadingVideoFileToAnalyze();
        emotionalDiamondPage.analyzingFile();
        Configuration.timeout = 60000;
        emotionalDiamondPage.checkingResultsOfAnalysis();
        emotionalDiamondPage.checkPlayerAnalyzeResults();
        Configuration.timeout = 12000;
        profilesMethods.checkStressProfileHrm();
        profilesMethods.checkMoodProfileHrm();
        profilesMethods.checkBehavioralProfileHrm();
        profilesMethods.checkEmotionProfileHrm();
        profilesMethods.checkLogicalProfileHrm();
        profilesMethods.checkAtmosphereProfileHrm();
        emotionalDiamondPage.startingNewAnalysis();
        sidebarBlock.openingAccount();
        sidebarBlock.openingBilling();
        sidebarBlock.openingPayment();
        paymentPage.deleteCreatedCards(APPROVE_ACTION);
    }

    @Description("")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkingAccountTierDiscount() {
        loginPage.logout();
        loginPage.login(PLATINUM_ACCOUNT_LOGIN, PASSWORD);
        sidebarBlock.openingEmotionalDiamond();
        emotionalDiamondPage.selectAdvancedInsightsApp();
        emotionalDiamondPage.checkingAccountTierDiscount();
    }

    @Description("")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void analyzeWithoutSpeechToText() {
        sidebarBlock.openingEmotionalDiamond();
        emotionalDiamondPage.selectAdvancedInsightsApp();
        emotionalDiamondPage.onSpeechToTextButton();
        emotionalDiamondPage.offSpeechToTextButton();
        emotionalDiamondPage.fillBackgroundNoiseInput(BACKGROUND_NOISE);
        emotionalDiamondPage.uploadingVideoFileToAnalyze();
        emotionalDiamondPage.analyzingFile();
        emotionalDiamondPage.checkingLoaderPage();
        Configuration.timeout = 60000;
        emotionalDiamondPage.checkingSpeechToTextIsNotVisible();
    }

    @Description("")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkingAnalyzeSttSettings() {
        sidebarBlock.openingEmotionalDiamond();
        emotionalDiamondPage.selectAdvancedInsightsApp();
        emotionalDiamondPage.onSpeechToTextButton();
        emotionalDiamondPage.activateSelectionModeCheckbox();
        emotionalDiamondPage.selectingSttProviderDeepgram();
        emotionalDiamondPage.checkingSensitivity();
        emotionalDiamondPage.uploadingVideoFileToAnalyze();
        emotionalDiamondPage.analyzingFile();
        Configuration.timeout = 60000;
        emotionalDiamondPage.checkingSpeechToTextIsVisible();
    }

    @Description("")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkingRecognizedTextBlock() {
        sidebarBlock.openingEmotionalDiamond();
        emotionalDiamondPage.selectAdvancedInsightsApp();
        emotionalDiamondPage.onSpeechToTextButton();
        emotionalDiamondPage.uploadingVideoFileToAnalyze();
        emotionalDiamondPage.analyzingFile();
        Configuration.timeout = 60000;
        emotionalDiamondPage.checkAnalysisSummaryReportIsVisible();
        Configuration.timeout = 12000;
        emotionalDiamondPage.checkingSpeechToTextIsVisible();
    }

    @Description("")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkingAudioLanguageDropdownIsVisible() {
        sidebarBlock.openingEmotionalDiamond();
        emotionalDiamondPage.selectTestActivityApp();
        emotionalDiamondPage.onSpeechToTextButton();
        emotionalDiamondPage.activateSelectionModeCheckbox();
        emotionalDiamondPage.selectingSttProviderDeepgram();
        emotionalDiamondPage.selectingAudioLanguageDutch();
    }

    @Description("")
    @Severity(SeverityLevel.NORMAL)
    @Disabled
    @Test
    public void checkingSelectionByPermission() {
        loginPage.logout();
        loginPage.login(LOGIN_WITHOUT_JSON_MODIFY_PERMISSION, DEFAULT_USER_PASS);
        sidebarBlock.openingAccount();
        sidebarBlock.openingBilling();
        sidebarBlock.openingPayment();
        paymentPage.addCreditCard();
        sidebarBlock.openingEmotionalDiamond();
        emotionalDiamondPage.selectTestActivityApp();
        emotionalDiamondPage.checkBasicAnalysisSettings();
        sidebarBlock.openingEmotionalDiamond();
        emotionalDiamondPage.selectEmployeeInterviewApp();
        emotionalDiamondPage.checkAdvancedAnalysisSettings();
        sidebarBlock.openingAccount();
        sidebarBlock.openingBilling();
        sidebarBlock.openingPayment();
        paymentPage.deleteCreatedCards(APPROVE_ACTION);
    }

    @Description("")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkingDownloadVideoIcon() {
        sidebarBlock.openingEmotionalDiamond();
        emotionalDiamondPage.selectAdvancedInsightsApp();
        emotionalDiamondPage.uploadingVideoFileToAnalyze();
        emotionalDiamondPage.analyzingFile();
        Configuration.timeout = 70000;
        emotionalDiamondPage.checkDownloadButtonPopup();
    }

    @Description("Creating new diamond activity and deleting created activity")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void creatingNewActivity() {
        sidebarBlock.openingEmotionalDiamond();
        emotionalDiamondPage.selectAdvancedInsightsApp();
        emotionalDiamondPage.moveByBreadcrumbs();
        sidebarBlock.openingEmotionalDiamond();
        emotionalDiamondPage.createNewActivity(
                ACTIVITY_NAME,
                TEMPERATURE,
                LONG_DESCRIPTION_FRAME_TEXT,
                SHORT_DESCRIPTION_FRAME_TEXT,
                GUIDELINES_FRAME_TEXT,
                GENERAL_SETTINGS_TEXT,
                REPORT_INSTRUCTIONS_TEXT);
        emotionalDiamondPage.deleteAutomatedTestTemplate();
        emotionalDiamondPage.checkPluginIsDisplayed();
    }

    @Description("ND-1717; Check discount badge is not displayed for users without any discount")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkingNoDiscountIsNotDisplayed() {
        loginPage.logout();
        loginPage.login(LOGIN_USER_WITHOUT_BILLING, PASS_USER_WITHOUT_BILLING);
        sidebarBlock.openingEmotionalDiamond();
        emotionalDiamondPage.selectAdvancedInsightsApp();
        emotionalDiamondPage.checkPricingDiscountIsNotVisible();
    }

    @Description("ND-1762")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkingThatNotifyErrorMessageIsAppearAfterImageIsUploaded() {
        sidebarBlock.openingEmotionalDiamond();
        emotionalDiamondPage.selectAdvancedInsightsApp();
        customFramework.checkUploadError(TEST_IMAGE, UPLOAD_ERROR, INVALID_FORMAT_ERROR);
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1811")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkingThatUploadedFileDisappearAfterLeavingDiscoveryReportPage() {
        sidebarBlock.openingEmotionalDiamond();
        emotionalDiamondPage.selectAdvancedInsightsApp();
        customFramework.uploadFile(MONO_AUDIO);
        sidebarBlock.openingDiscoveryReport();
        discoveryReportPage.selectCallCenterStandard();
        customFramework.checkUploadedFileIsNotVisible();
        sidebarBlock.openingEmotionalDiamond();
        emotionalDiamondPage.selectAdvancedInsightsApp();
        customFramework.checkUploadedFileIsNotVisible();
        sidebarBlock.openingFeelGptAi();
        feelGptAiPage.selectFraudDetectionApp();
        customFramework.checkUploadedFileIsNotVisible();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1816")
    @Severity(SeverityLevel.NORMAL)
    @Test
    @Disabled
    public void checkingThatBackButtonReturnUserToPrevPage() {
        sidebarBlock.openingEmotionalDiamond();
        customFramework.checkingThatBackButtonIsWork(ADD_SERVISCE_BUTTON);
        sidebarBlock.openingEmotionalDiamond();
        emotionalDiamondPage.selectTestActivityApp();
        customFramework.checkingThatBackButtonIsWork(PIN_BUTTON);
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1817")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkingWorkOfWarningWindowOnTheReportPageEmotionalDiamond() {
        sidebarBlock.openingEmotionalDiamond();
        emotionalDiamondPage.selectAdvancedInsightsApp();
        customFramework.uploadFile(MONO_AUDIO);
        emotionalDiamondPage.analyzingFile();
        emotionalDiamondPage.checkingLoaderPage();
        Configuration.timeout = 120000;
        customFramework.checkingThatWarningWindowIsAppearAndWork(BACK_TO_RESULTS_BUTTON_DISCOVERY_ED);
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1826")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkingWorkOfCancelAnalyzingOfFile() {
        sidebarBlock.openingEmotionalDiamond();
        emotionalDiamondPage.selectAdvancedInsightsApp();
        customFramework.uploadFile(MONO_AUDIO);
        emotionalDiamondPage.analyzingFile();
        customFramework.checkingWorkOfCancelModalWindowOfAnalyzingFile("leave", BACK_BUTTON_LOADER_PAGE_ED);
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1826")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkingWorkOfStayAnalyzingOfFile() {
        sidebarBlock.openingEmotionalDiamond();
        emotionalDiamondPage.selectAdvancedInsightsApp();
        customFramework.uploadFile(MONO_AUDIO);
        emotionalDiamondPage.analyzingFile();
        customFramework.checkingWorkOfCancelModalWindowOfAnalyzingFile("stay", BACK_BUTTON_LOADER_PAGE_ED);
        emotionalDiamondPage.checkingLoaderPage();
        Configuration.timeout = 120000;
        emotionalDiamondPage.checkAnalysisSummaryReportIsVisible();
    }

    @Description("Check that will error if length of the file lesser than min value in the settings of the activity  ")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkValidationForMinLengthOfTheFile() {
        sidebarBlock.openingEmotionalDiamond();
        emotionalDiamondPage.editActivity(TEST_ACTIVITY_ED);
        customFramework.editMinMaxLengthFields(MIN_VALUE, MAX_VALUE, MIN_FILE_LENGTH_FIELD_ED, MAX_FILE_LENGTH_FIELD_ED);
        emotionalDiamondPage.selectTestActivityApp();
        customFramework.checkUploadErrorForFileLength(CLINTON_MP4, UPLOAD_FILE_LENGTH_ERROR, UPLOAD_ERROR_ED);
    }

    @Description("Check that will error if length of the file lesser than min value in the settings of the activity  ")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkValidationForMaxLengthOfTheFile() {
        sidebarBlock.openingEmotionalDiamond();
        emotionalDiamondPage.editActivity(TEST_ACTIVITY_ED);
        customFramework.editMinMaxLengthFields(MIN_VALUE, MAX_VALUE, MIN_FILE_LENGTH_FIELD_ED, MAX_FILE_LENGTH_FIELD_ED);
        emotionalDiamondPage.selectTestActivityApp();
        customFramework.checkUploadErrorForFileLength(JAPAN_AUDIO, UPLOAD_FILE_LENGTH_ERROR, UPLOAD_ERROR_ED);
    }
}
