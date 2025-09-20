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
import static specs.BaseConstant.FeelGptAi.UPLOAD_ERROR;
import static specs.BaseConstant.LoginInformation.*;
import static specs.BaseConstant.LoginInformation.PASSWORD;
import static specs.BaseConstant.ProjectInformation.APPROVE_ACTION;
import static specs.BaseConstant.SelenideElements.*;
import static specs.BaseConstant.FilesForAnalysis.*;

public class DiscoveryReportTest extends BaseTest {

    @Description("")
    @Severity(SeverityLevel.BLOCKER)
    @Test
    public void discoveryReportAnalyze() {
        sidebarBlock.openingDiscoveryReport();
        discoveryReportPage.selectCallCenterStandard();
        discoveryReportPage.checkCallCenterStandardReportIsOpened();
        customFramework.uploadFile(JAPAN_AUDIO);
        discoveryReportPage.analyzingFile();
        Configuration.timeout = 180000;
        customFramework.checkingLoaderPage();
        discoveryReportPage.checkReportDownloadButton();
        Configuration.timeout = 10000;
        discoveryReportPage.checkingReportTitleBlock();
        discoveryReportPage.checkingGeneralSummaryBlock();
        discoveryReportPage.checkingTechnicalInformationBlock();
        discoveryReportPage.checkingSummaryBadges();
        discoveryReportPage.checkingEmotionalPlayerBlock();
        discoveryReportPage.checkingEmotionalPlayerQuestionMark();
        discoveryReportPage.checkingEmotionsLine();
        discoveryReportPage.checkingStressLine();
        discoveryReportPage.checkingEnergyLine();
        discoveryReportPage.checkingFullReportBlock();
        discoveryReportPage.checkingSummaryContainerChannelZero();
        discoveryReportPage.checkingSummaryContainerChannelOne();
        discoveryReportPage.checkingStressProfilesChannelZero();
        discoveryReportPage.checkingStressProfilesChannelOne();
        discoveryReportPage.checkingMoodProfileChannelZero();
        discoveryReportPage.checkingMoodProfileChannelOne();
        discoveryReportPage.checkingBehaviorProfileChannelZero();
        discoveryReportPage.checkingBehaviorProfileChannelOne();
        discoveryReportPage.checkingEmotionProfileChannelZero();
        discoveryReportPage.checkingEmotionProfileChannelOne();
        discoveryReportPage.checkingLogicalProfileChannelZero();
        discoveryReportPage.checkingLogicalProfileChannelOne();
        discoveryReportPage.checkingAtmosphereChannelZero();
        discoveryReportPage.checkingAtmosphereChannelOne();
        discoveryReportPage.checkingCallTags();
        customFramework.checkingThatBackButtonIsWork(MODAL_IMPORTANT_NOTICE);
    }

    @Description("")
    @Severity(SeverityLevel.BLOCKER)
    @Test
    public void discoveryAnalyzeHrmPlugin() {
        sidebarBlock.openingDiscoveryReport();
        discoveryReportPage.selectCallCenterRiskAssessment();
        discoveryReportPage.checkRiskAssessmentIsOpened();
        customFramework.uploadFile(JAPAN_AUDIO);
        discoveryReportPage.analyzingFile();
        customFramework.checkingLoaderPage();
        Configuration.timeout = 180000;
        discoveryReportPage.checkReportDownloadButton();
        Configuration.timeout = 10000;
        discoveryReportPage.checkInterviewTopics();
    }
    @Description("")
    @Severity(SeverityLevel.BLOCKER)
    @Test
    public void checkingEmployeeInterview() {
        loginPage.logout();
        loginPage.login(DEFAULT_DR_USER, DEFAULT_USER_PASS);
        sidebarBlock.openingAccount();
        sidebarBlock.openingBilling();
        sidebarBlock.openingPayment();
        paymentPage.deleteCreatedCards(APPROVE_ACTION);
        sidebarBlock.openingDiscoveryReport();
        discoveryReportPage.selectEmployeeInterview();
        discoveryReportPage.checkPremiumModalWindow();
        sidebarBlock.openingAccount();
        sidebarBlock.openingBilling();
        sidebarBlock.openingPayment();
        paymentPage.addCreditCard();
        sidebarBlock.openingDiscoveryReport();
        discoveryReportPage.selectEmployeeInterview();
        discoveryReportPage.checkEmployeeInterviewIsOpened();
        discoveryReportPage.addTopic();
        discoveryReportPage.editTopicName(TOPIC_TITLE);
        discoveryReportPage.addFileToTopic();
        discoveryReportPage.editQuestionName(QUESTION_TEXT);
        discoveryReportPage.analyseTopics();
        Configuration.timeout = 80000;
        discoveryReportPage.checkEmployeeInterviewRiskHeader();
        Configuration.timeout = 10000;
        discoveryReportPage.checkingTechnicalInformationBlock();
        discoveryReportPage.checkQuestionnaireTopics();
        discoveryReportPage.expandProfilesContainer();
        discoveryReportPage.checkRaStressProfile();
        discoveryReportPage.checkRaMoodProfile();
        discoveryReportPage.checkRaBehavioralProfile();
        discoveryReportPage.checkingEmotionalPlayerBlock();
        sidebarBlock.openingAccount();
        sidebarBlock.openingBilling();
        sidebarBlock.openingPayment();
        paymentPage.deleteCreatedCards(APPROVE_ACTION);
    }

    @Description("ND-1762")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkThatNotifyErrorMessageIsAppearAfterImageIsUploaded() {
        sidebarBlock.openingDiscoveryReport();
        discoveryReportPage.selectCallCenterStandard();
        customFramework.checkUploadError(TEST_IMAGE, UPLOAD_ERROR, INVALID_FORMAT_ERROR);
    }


    //Noise clean hidden for now, because of this test is disabled
    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1758")
    @Severity(SeverityLevel.NORMAL)
    @Test
    @Disabled
    public void checkingCheckBoxNoiseCleanIsAppear() {
        sidebarBlock.openingAnalyzeNow();
        sidebarBlock.openingDiscoveryReport();
        discoveryReportPage.checkingNoiseCleanCheckbox();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1811")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkingThatUploadedFileDisappearAfterLeavingDiscoveryReportPage() {
        sidebarBlock.openingDiscoveryReport();
        discoveryReportPage.selectCallCenterStandard();
        customFramework.uploadFile(CLINTON_MP4);
        sidebarBlock.openingEmotionalDiamond();
        emotionalDiamondPage.selectAdvancedInsightsApp();
        customFramework.checkUploadedFileIsNotVisible();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1770")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkingThatBackButtonReturnUserToPrevPage() {
        sidebarBlock.openingDiscoveryReport();
        customFramework.checkingThatBackButtonIsWork(ADD_SERVISCE_BUTTON);
        sidebarBlock.openingDiscoveryReport();
        discoveryReportPage.selectCallCenterStandard();
        customFramework.checkingThatBackButtonIsWork(PIN_BUTTON);
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1817")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkingWorkOfWarningWindowOnTheReportPageEmotionalDiamond() {
        sidebarBlock.openingDiscoveryReport();
        discoveryReportPage.selectCallCenterStandard();
        customFramework.uploadFile(JAPAN_AUDIO);
        discoveryReportPage.analyzingFile();
        customFramework.checkingLoaderPage();
        Configuration.timeout = 180000;
        discoveryReportPage.checkingChurnRiskPriority();
        customFramework.checkingThatWarningWindowIsAppearAndWork(BACK_TO_RESULTS_BUTTON_DISCOVERY_ED);
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1783")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkingPriorityOfTheChurnRisk() {
        sidebarBlock.openingDiscoveryReport();
        discoveryReportPage.selectCallCenterStandard();
        customFramework.uploadFile(CustomFramework.getRandomAudioFile());
        discoveryReportPage.analyzingFile();
        customFramework.checkingLoaderPage();
        Configuration.timeout = 180000;
        discoveryReportPage.checkingChurnRiskPriority();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1826")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkingWorkOfCancelAnalyzingOfFile() {
        sidebarBlock.openingDiscoveryReport();
        discoveryReportPage.selectCallCenterStandard();
        customFramework.uploadFile(MONO_AUDIO);
        discoveryReportPage.analyzingFile();
        customFramework.checkingWorkOfCancelModalWindowOfAnalyzingFile("leave", BACK_BUTTON_LOADER_PAGE_DISCOVERY);
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1826")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkingWorkOfStayAnalyzingOfFile() {
        sidebarBlock.openingDiscoveryReport();
        discoveryReportPage.selectCallCenterStandard();
        customFramework.uploadFile(JAPAN_AUDIO);
        discoveryReportPage.analyzingFile();
        customFramework.checkingWorkOfCancelModalWindowOfAnalyzingFile("stay", BACK_BUTTON_LOADER_PAGE_DISCOVERY);
        customFramework.checkingLoaderPage();
        Configuration.timeout = 180000;
        discoveryReportPage.checkingReportTitleBlock();
        discoveryReportPage.checkingGeneralSummaryBlock();
    }

    @Description("Check that will error if length of the file lesser than min value in the settings of the activity  ")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkValidationForMinLengthOfTheFile() {
        sidebarBlock.openingDiscoveryReport();
        discoveryReportPage.editTestActivity();
        customFramework.editMinMaxLengthFields(MIN_VALUE, MAX_VALUE, MIN_FILE_LENGTH_FIELD_ED, MAX_FILE_LENGTH_FIELD_ED);
        discoveryReportPage.selectTestActivity();
        customFramework.checkUploadErrorForFileLength(CLINTON_MP4, UPLOAD_FILE_LENGTH_ERROR, UPLOAD_ERROR_FEEL_GPT);
        sidebarBlock.openingDiscoveryReport();
        discoveryReportPage.editTestActivity();
        customFramework.editMinMaxLengthFields(DEFAULT_MIN_VALUE, DEFAULT_MAX_VALUE, MIN_FILE_LENGTH_FIELD_ED, MAX_FILE_LENGTH_FIELD_ED);
    }

    @Description("Check that will error if length of the file lesser than min value in the settings of the activity  ")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkValidationForMaxLengthOfTheFile() {
        sidebarBlock.openingDiscoveryReport();
        discoveryReportPage.editTestActivity();
        customFramework.editMinMaxLengthFields(MIN_VALUE, MAX_VALUE, MIN_FILE_LENGTH_FIELD_ED, MAX_FILE_LENGTH_FIELD_ED);
        discoveryReportPage.selectTestActivity();
        customFramework.checkUploadErrorForFileLength(JAPAN_AUDIO, UPLOAD_FILE_LENGTH_ERROR, UPLOAD_ERROR_FEEL_GPT);
        sidebarBlock.openingDiscoveryReport();
        discoveryReportPage.editTestActivity();
        customFramework.editMinMaxLengthFields(DEFAULT_MIN_VALUE, DEFAULT_MAX_VALUE, MIN_FILE_LENGTH_FIELD_ED, MAX_FILE_LENGTH_FIELD_ED);
    }
}
