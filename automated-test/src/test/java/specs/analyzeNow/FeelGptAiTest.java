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
import static specs.BaseConstant.FeelGptAi.*;
import static specs.BaseConstant.FilesForAnalysis.*;
import static specs.BaseConstant.LoginInformation.*;
import static specs.BaseConstant.ProjectInformation.APPROVE_ACTION;
import static specs.BaseConstant.SelenideElements.*;

public class FeelGptAiTest extends BaseTest {

    /**
     * Test running fraud detection advisor with LVA plugin and checking whole results page
     */
    @Description("Checking analyse of FraudDetectionApp and report page")
    @Severity(SeverityLevel.BLOCKER)
    @Test
    public void fraudDetectionAnalyzeAudio() {
        sidebarBlock.openingFeelGptAi();
        feelGptAiPage.openTemplatesTab();
        feelGptAiPage.findAndClickGeneralFraudAdvisor();
        feelGptAiPage.uploadFileFeelGPT(JAPAN_AUDIO);
        feelGptAiPage.analyzingFile();
        customFramework.checkingLoaderPage();
        Configuration.timeout = 60000;
        feelGptAiPage.checkingSummaryReportOfAnalysis();
        Configuration.timeout = 10000;
        feelGptAiPage.checkDiamondChannels();
        feelGptAiPage.checkExportButtons();
        feelGptAiPage.checkingRiskLine();
        feelGptAiPage.checkingEmotionsLine();
        feelGptAiPage.checkingStressLine();
        feelGptAiPage.checkingEnergyLine();
        feelGptAiPage.checkingChannelsAndCopyIcon();
        profilesMethods.expandProfileChannelZero();
        profilesMethods.checkStressProfileChannelZero();
        profilesMethods.checkMoodProfileChannelZero();
        profilesMethods.checkBehavioralProfileChannelZero();
        profilesMethods.checkEmotionProfileChannelZero();
        profilesMethods.checkLogicalProfileChannelZero();
        profilesMethods.checkAtmosphereProfileChannelZero();
        profilesMethods.expandProfileChannelOne();
        profilesMethods.checkStressProfileChannelOne();
        profilesMethods.checkMoodProfileChannelOne();
        profilesMethods.checkBehavioralProfileChannelOne();
        profilesMethods.checkEmotionProfileChannelOne();
        profilesMethods.checkLogicalProfileChannelOne();
        profilesMethods.checkAtmosphereProfileChannelOne();
        feelGptAiPage.checkingGptLogs();
        feelGptAiPage.startingNewAnalysis();
    }

    @Description("Checking the functionality of creating a new advisor")
    @Severity(SeverityLevel.BLOCKER)
    @Test
    public void checkingCreatingAddNewAdvisor() {
        sidebarBlock.openingFeelGptAi();
        feelGptAiPage.refreshPageIfAutotestDisappear();
        feelGptAiPage.addingNewActivityTemplate(
                ACTIVITY_NAME,
                SHORT_DESCRIPTION_FRAME_TEXT,
                LONG_DESCRIPTION_FRAME_TEXT,
                GUIDELINES_FRAME_TEXT,
                ANALYSIS_CONTEXT_FRAME_TEXT,
                GENERAL_SETTINGS_TEXT,
                REPORT_INSTRUCTIONS_TEXT,
                LOG_SUMMARY_INSTRUCTIONS);
        feelGptAiPage.openingFeelGptAi();
        feelGptAiPage.refreshPageIfAutotestDisappear();
        feelGptAiPage.checkedAutomatedTestAdvisorIsCreated();
    }

    @Description("Checking the functionality and result of My advisor")
    @Severity(SeverityLevel.BLOCKER)
    @Test
    public void checkingFunctionalityAndResultOfMyAdvisor() {
        sidebarBlock.openingFeelGptAi();
        feelGptAiPage.refreshPageIfAutotestDisappear();
        feelGptAiPage.startAutomatedTestApp();
//        feelGptAiPage.selectAudioLanguageEnglish();
//        feelGptAiPage.selectReportLanguageEnglish();
        feelGptAiPage.uploadFileFeelGPT(JOKER_FOR_AUTO_TEST);
        feelGptAiPage.analyzingFile();
        Configuration.timeout = 35000;
        feelGptAiPage.checkNewActivitySummaryReport();
        feelGptAiPage.checkingGptLogs();
    }

    @Description("Checking modify instructions")
    @Severity(SeverityLevel.BLOCKER)
    @Test
    public void checkingModifyInstructions() {
        sidebarBlock.openingFeelGptAi();
        feelGptAiPage.refreshPageIfAutotestDisappear();
        feelGptAiPage.startAutomatedTestApp();
//        feelGptAiPage.selectAudioLanguageEnglish();
//        feelGptAiPage.selectReportLanguageEnglish();
        feelGptAiPage.uploadFileFeelGPT(JOKER_FOR_AUTO_TEST);
        feelGptAiPage.analyzingFile();
//        Configuration.timeout = 35000;
        feelGptAiPage.editInstructionsInResults(MODIFY_INSTRUCTIONS, MODIFY_INSTRUCTIONS_EDIT);
    }

    @Description("Checking analyse again function")
    @Severity(SeverityLevel.BLOCKER)
    @Test
    public void checkingAnalyseAgainFunction() {
        sidebarBlock.openingFeelGptAi();
        feelGptAiPage.refreshPageIfAutotestDisappear();
        feelGptAiPage.startAutomatedTestApp();
//        feelGptAiPage.selectAudioLanguageEnglish();
//        feelGptAiPage.selectReportLanguageEnglish();
        feelGptAiPage.uploadFileFeelGPT(JOKER_FOR_AUTO_TEST);
        feelGptAiPage.analyzingFile();
        Configuration.timeout = 25000;
        feelGptAiPage.runningAnalyseAgain();
        Configuration.timeout = 10000;
        analyzeNowPage.openAnalyzeNowMainPage();
        analyzeNowPage.selectFeelGptAiApp();
    }

    @Description("Checking archiving advisor again function")
    @Severity(SeverityLevel.BLOCKER)
    @Test
    public void checkingArchivingAdvisorFunction() {
        sidebarBlock.openingFeelGptAi();
        feelGptAiPage.refreshPageIfAutotestDisappear();
        feelGptAiPage.editAutomatedTestApp();
        feelGptAiPage.archivingAutomatedTestAdvisor();
        feelGptAiPage.openingFeelGptAi();
        feelGptAiPage.checkAutomatedTestAdvisorIsDisappear();
    }

    @Description("Checking deleting advisor again function")
    @Severity(SeverityLevel.BLOCKER)
    @Test
    public void checkingDeletingAdvisorFunction() {
        sidebarBlock.openingFeelGptAi();
        feelGptAiPage.refreshPageIfAutotestDisappear();
        feelGptAiPage.editAutomatedTestApp();
        feelGptAiPage.deletingAutomatedTestAdvisor();
        feelGptAiPage.openingFeelGptAi();
        feelGptAiPage.checkAutomatedTestAdvisorIsDisappear();
    }

    @Description("Checking popup without card")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    public void testingPopupWithoutCard() {
        loginPage.logout();
        loginPage.login(EMPTY_ACCOUNT, DEFAULT_USER_PASS);
        checkingCreatingAddNewAdvisor();
        analyzeNowPage.openAnalyzeNowMainPage();
        analyzeNowPage.selectFeelGptAiApp();
        feelGptAiPage.startAutomatedTestApp();
        feelGptAiPage.checkingPopupWithoutCard();
        checkingDeletingAdvisorFunction();
    }

    @Description("Checking adding and deleting credit card")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    public void testingAddAndDeleteCreditCard() {
        loginPage.logout();
        loginPage.login(EMPTY_ACCOUNT, DEFAULT_USER_PASS);
        sidebarBlock.openingAccount();
        sidebarBlock.openingBilling();
        sidebarBlock.openingPayment();
        //Sometimes modal window of card adding changes, need to improve this and us another methods
        paymentPage.addCreditCard();
        paymentPage.deleteCreatedCards(APPROVE_ACTION);
    }

    @Description("Checking popup with card")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    public void testingPopupWithCard() {
        loginPage.logout();
        loginPage.login(EMPTY_ACCOUNT, DEFAULT_USER_PASS);
        sidebarBlock.openingAccount();
        sidebarBlock.openingBilling();
        sidebarBlock.openingPayment();
        //Sometimes modal window of card adding changes, need to improve this and use another methods
        paymentPage.addCreditCard();
        sidebarBlock.openingFeelGptAi();
        feelGptAiPage.startAutomatedTestApp();
        feelGptAiPage.uploadFileFeelGPT(JOKER_FOR_AUTO_TEST);
        feelGptAiPage.analyzingFile();
        feelGptAiPage.checkingPopupWithCard();
        sidebarBlock.openingAccount();
        sidebarBlock.openingBilling();
        sidebarBlock.openingPayment();
        paymentPage.deleteCreatedCards(APPROVE_ACTION);
    }

    @Description("")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    public void checkingPremiumActivity() {
        loginPage.logout();
        loginPage.login(USER_WITHOUT_PREMIUM_SERVICES, PASSWORD);
        sidebarBlock.openingFeelGptAi();
        feelGptAiPage.selectPremiumActivity();
        feelGptAiPage.checkPremiumModalIsDisplayed();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1643")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    public void checkingRussianAudioLanguage() {
        sidebarBlock.openingFeelGptAi();
        feelGptAiPage.selectFraudDetectionApp();
        feelGptAiPage.selectAudioLanguageRussian();
        feelGptAiPage.uploadRussianAudioFileToAnalyze();
        feelGptAiPage.analyzingFile();
        customFramework.checkingLoaderPage();
        Configuration.timeout = 180000;
        feelGptAiPage.checkingSummaryReportOfAnalysis();
        Configuration.timeout = 12000;
        feelGptAiPage.checkExportButtons();
        feelGptAiPage.checkingChannelsAndCopyIcon();
        feelGptAiPage.checkingGptLogs();
        feelGptAiPage.startingNewAnalysis();
        feelGptAiPage.selectAudioLanguageEnglish();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1665")
    @Severity(SeverityLevel.CRITICAL)
    @Disabled
    @Test
    public void checkingAnalysisWithNoiseClean() {
        sidebarBlock.openingFeelGptAi();
        feelGptAiPage.selectFraudDetectionApp();
        feelGptAiPage.selectNoiseCleanCheckbox();
        feelGptAiPage.uploadJapanAudioFileToAnalyze();
        feelGptAiPage.analyzingFile();
        customFramework.checkingLoaderPage();
        Configuration.timeout = 200000;
        feelGptAiPage.checkingSummaryReportOfAnalysis();
        Configuration.timeout = 12000;
        feelGptAiPage.checkDiamondChannels();
        feelGptAiPage.checkExportButtons();
        feelGptAiPage.checkingRiskLine();
        feelGptAiPage.checkingEmotionsLine();
        feelGptAiPage.checkingStressLine();
        feelGptAiPage.checkingEnergyLine();
        feelGptAiPage.checkingChannelsAndCopyIcon();
        profilesMethods.expandProfileChannelZero();
        profilesMethods.checkStressProfileChannelZero();
        profilesMethods.checkMoodProfileChannelZero();
        profilesMethods.checkBehavioralProfileChannelZero();
        profilesMethods.checkEmotionProfileChannelZero();
        profilesMethods.checkLogicalProfileChannelZero();
        profilesMethods.checkAtmosphereProfileChannelZero();
        feelGptAiPage.checkingGptLogs();
        feelGptAiPage.startingNewAnalysis();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1695 ; https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1662")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    public void checkingAnalysisWithDetectSpeakers() {
        sidebarBlock.openingFeelGptAi();
        feelGptAiPage.selectFraudDetectionApp();
        feelGptAiPage.uploadRussianAudioFileToAnalyze();
        feelGptAiPage.checkDetectSpeakersIsNotDisplayed();
        feelGptAiPage.deleteUploadedFile();
        feelGptAiPage.uploadMonoAudioFileToAnalyze();
        feelGptAiPage.selectDetectSpeakersCheckbox();
        feelGptAiPage.analyzingFile();
        customFramework.checkingLoaderPage();
        Configuration.timeout = 50000;
        feelGptAiPage.checkDetectSpeakersResults();
        feelGptAiPage.checkingGptLogs();
        feelGptAiPage.startingNewAnalysis();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1659")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    public void checkingPlayerIsNotDisplayedWithoutDiamondData() {
        sidebarBlock.openingFeelGptAi();
        feelGptAiPage.selectPremiumActivity();
        feelGptAiPage.uploadJapanAudioFileToAnalyze();
        feelGptAiPage.analyzingFile();
        customFramework.checkingLoaderPage();
        Configuration.timeout = 180000;
        feelGptAiPage.checkPlayerIsVisible();
    }

    @Description("ND-1706; ND-1746; ND-1561 Checking app type price is displayed correctly in pricing block")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    public void checkingAnalysisTotalPrice() {
        sidebarBlock.openingFeelGptAi();
        feelGptAiPage.selectFraudDetectionApp();
        feelGptAiPage.uploadMonoAudioFileToAnalyze();
        feelGptAiPage.checkDefaultPricingBlock();
        sidebarBlock.openAdminTools();
        sidebarBlock.openingAdminSettings();
        sidebarBlock.openApplicationsTypes();
//        applicationTypePage.changeSttPriceOfLvaAnalyzeNow(LVA_STT_PRICE, LVA_CHAT_GPT_PRICE);
        sidebarBlock.openingFeelGptAi();
        feelGptAiPage.selectFraudDetectionApp();
        feelGptAiPage.uploadClintonFileToAnalyze();
        feelGptAiPage.checkChangedPricingBlock();
        feelGptAiPage.analyzingFile();
        Configuration.timeout = 180000;
        feelGptAiPage.checkingSummaryReportOfAnalysis();
        Configuration.timeout = 15000;
        reportsPage.openReports();
        reportsPage.openCloudRequests();
        reportsPage.checkAnalysisCoast();
        sidebarBlock.openAdminTools();
        sidebarBlock.openApplicationsTypes();
//        applicationTypePage.setSttPriceOfLvaAnalyzeNowDefault(STT_PRICE, CHAT_GPT_PRICE);
    }

    @Description("ND-1755")
    @Severity(SeverityLevel.BLOCKER)
    @Test
    public void analysingThirtyMinFile() {
        sidebarBlock.openingFeelGptAi();
        feelGptAiPage.selectFraudDetectionApp();
        CustomFramework.uploadFile(THIRTY_MINUTES_VIDEO);
        feelGptAiPage.analyzingFile();
        customFramework.checkingLoaderPage();
        Configuration.timeout = 150000;
        feelGptAiPage.checkingSummaryReportOfAnalysis();
        Configuration.timeout = 15000;
        feelGptAiPage.checkDiamondChannels();
        feelGptAiPage.checkExportButtons();
        feelGptAiPage.checkingChannelsAndCopyIcon();
        feelGptAiPage.checkingGptLogs();
        feelGptAiPage.startingNewAnalysis();
    }

    @Description("ND-1760; Three hours audio analysis")
    @Severity(SeverityLevel.BLOCKER)
    @Disabled
    @Test
    public void analysingThreeHoursFile() {
        sidebarBlock.openingFeelGptAi();
        feelGptAiPage.selectFraudDetectionApp();
        CustomFramework.uploadFile(THREE_HOURS_AUDIO);
//        feelGptAiPage.checkThreeHoursPricingBlock(); price not visible
        feelGptAiPage.analyzingFile();
        customFramework.checkingLoaderPage();
        Configuration.timeout = 150000;
        feelGptAiPage.checkingSummaryReportOfAnalysis();
        Configuration.timeout = 15000;
        feelGptAiPage.checkDiamondChannels();
        feelGptAiPage.checkExportButtons();
        feelGptAiPage.checkingChannelsAndCopyIcon();
        feelGptAiPage.checkingGptLogs();
        feelGptAiPage.startingNewAnalysis();
    }

    @Description("ND-1754")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkingThatUploadedFileDisappearAfterLeavingFeelGptPage() {
        sidebarBlock.openingFeelGptAi();
        feelGptAiPage.selectFraudDetectionApp();
        CustomFramework.uploadFile(MONO_AUDIO);
        sidebarBlock.openingEmotionalDiamond();
        emotionalDiamondPage.selectAdvancedInsightsApp();
        customFramework.checkUploadedFileIsNotVisible();
        sidebarBlock.openingFeelGptAi();
        feelGptAiPage.selectFraudDetectionApp();
        customFramework.checkUploadedFileIsNotVisible();
        sidebarBlock.openingDiscoveryReport();
        discoveryReportPage.selectCallCenterStandard();
        customFramework.checkUploadedFileIsNotVisible();
    }

    @Description("ND-1762")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkingThatErrorMessageIsAppearAfterImageIsUploaded() {
        sidebarBlock.openingFeelGptAi();
        feelGptAiPage.selectFraudDetectionApp();
        customFramework.checkUploadError(TEST_IMAGE, UPLOAD_ERROR, INVALID_FORMAT_ERROR);
    }

    @Description("ND-2285")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkingThatErrorMessageIsAppearAfterNotSupportedFormatByBrowserIsUploaded() {
        sidebarBlock.openingFeelGptAi();
        feelGptAiPage.selectFraudDetectionApp();
        customFramework.checkUploadError(NOT_SUPPORTED_BY_BROWSER, ERROR_FOR_NOT_SUPPORTED_FORMAT_BY_BROWSER, NOT_SUPPORTED_FILE);
    }

    @Description("ND-1762")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkingThatErrorMessageIsAppearAfterVideoIsUploaded() {
        sidebarBlock.openingFeelGptAi();
        feelGptAiPage.selectFraudDetectionApp();
        customFramework.checkUploadError(CLINTON_MP4, UPLOAD_ERROR, INVALID_FORMAT_ERROR);
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1758")// check later
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkingCheckBoxNoiseCleanIsAppear() {
        Configuration.timeout = 30000;
        sidebarBlock.openingAnalyzeNow();
        sidebarBlock.openingFeelGptAi();
        feelGptAiPage.checkingNoiseCleanCheckbox();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1815")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkingThatBackButtonReturnUserToPrevPage() {
        sidebarBlock.openingFeelGptAi();
        customFramework.checkingThatBackButtonIsWork(ADD_SERVISCE_BUTTON);
        sidebarBlock.openingFeelGptAi();
        feelGptAiPage.selectFraudDetectionApp();
        customFramework.checkingThatBackButtonIsWork(PIN_BUTTON);
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1817") // later
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkingWorkOfWarningWindowOnTheReportPageFeelGPT() {
        sidebarBlock.openingFeelGptAi();
        feelGptAiPage.selectFraudDetectionApp();
        CustomFramework.uploadFile(MONO_AUDIO);
        feelGptAiPage.analyzingFile();
        customFramework.checkingLoaderPage();
        Configuration.timeout = 120000;
        customFramework.checkingThatWarningWindowIsAppearAndWork(BACK_TO_RESULTS_BUTTON_FEEL_GPT);
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1826")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkingWorkOfCancelAnalyzingOfFile() {
        sidebarBlock.openingFeelGptAi();
        feelGptAiPage.selectFraudDetectionApp();
        CustomFramework.uploadFile(MONO_AUDIO);
        feelGptAiPage.analyzingFile();
        customFramework.checkingWorkOfCancelModalWindowOfAnalyzingFile("leave", BACK_BUTTON_LOADER_PAGE_FEEL_GPT);
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1826")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkingWorkOfStayAnalyzingOfFile() {
        sidebarBlock.openingFeelGptAi();
        feelGptAiPage.selectFraudDetectionApp();
        CustomFramework.uploadFile(MONO_AUDIO);
        feelGptAiPage.analyzingFile();
        customFramework.checkingWorkOfCancelModalWindowOfAnalyzingFile("stay", BACK_BUTTON_LOADER_PAGE_FEEL_GPT);
        customFramework.checkingLoaderPage();
        Configuration.timeout = 120000;
        feelGptAiPage.checkExportButtons();
    }

    @Description("")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    public void checkingAnalysisWithDetectSpeakersM4AFile() {
        sidebarBlock.openingFeelGptAi();
        feelGptAiPage.selectFraudDetectionApp();
        CustomFramework.uploadFile(MONO_M4A);
        feelGptAiPage.selectDetectSpeakersCheckbox();
        feelGptAiPage.analyzingFile();
        customFramework.checkingLoaderPage();
        Configuration.timeout = 40000;
        feelGptAiPage.checkPlayerIsVisible();
    }

    @Description("Selecting speechmatics stt provider and checking analysis transcription")
    @Severity(SeverityLevel.BLOCKER)
    @Test
    public void analysisSpeechamticsSttProvider() {
        sidebarBlock.openingFeelGptAi();
        feelGptAiPage.selectFraudDetectionApp();
        feelGptAiPage.selectSpeechmaticsSttProvider();
        CustomFramework.uploadFile(CLINTON_SEVEN_SEC_MP3);
        feelGptAiPage.analyzingFile();
        customFramework.checkingLoaderPage();
        Configuration.timeout = 150000;
        feelGptAiPage.checkFeelGptTranscription();
    }

    @Description("Check that will error if length of the file lesser than min value in the settings of the activity  ")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkValidationForMinLengthOfTheFile() {
        sidebarBlock.openingFeelGptAi();
        feelGptAiPage.editPremiumActivity();
        customFramework.editMinMaxLengthFields(MIN_VALUE, MAX_VALUE, MIN_FILE_LENGTH_FIELD_FEEL_GPT, MAX_FILE_LENGTH_FIELD_FEEL_GPT);
        feelGptAiPage.selectPremiumActivity();
        customFramework.checkUploadErrorForFileLength(CLINTON_MP4, UPLOAD_FILE_LENGTH_ERROR, UPLOAD_ERROR_FEEL_GPT);
    }

    @Description("Check that will error if length of the file lesser than min value in the settings of the activity  ")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkValidationForMaxLengthOfTheFile() {
        sidebarBlock.openingFeelGptAi();
        feelGptAiPage.editPremiumActivity();
        customFramework.editMinMaxLengthFields(MIN_VALUE, MAX_VALUE, MIN_FILE_LENGTH_FIELD_FEEL_GPT, MAX_FILE_LENGTH_FIELD_FEEL_GPT);
        feelGptAiPage.selectPremiumActivity();
        customFramework.checkUploadErrorForFileLength(JAPAN_AUDIO, UPLOAD_FILE_LENGTH_ERROR, UPLOAD_ERROR_FEEL_GPT);
    }
}
