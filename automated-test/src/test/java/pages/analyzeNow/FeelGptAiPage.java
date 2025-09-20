package pages.analyzeNow;

import com.codeborne.selenide.*;
import lombok.Getter;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import utils.CustomFramework;
import java.io.File;
import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.*;
import static com.codeborne.selenide.Selenide.*;
import static org.openqa.selenium.Keys.PAGE_DOWN;
import static specs.BaseConstant.FilesForAnalysis.*;
import static specs.BaseConstant.SelenideElements.*;

public class FeelGptAiPage extends CustomFramework {

    private final SelenideElement loading = $("#loader");
    private final SelenideElement templatesTab = $x("//div[contains(text(),'Templates')]");
    private final SelenideElement feelGptAdvisorsPopup = $x("//div[@class='modal-content feelgpt-advisors-modal']");
    private final SelenideElement gotItButton = $x("//div[text()='Got it']");
    private final SelenideElement pageTitle = $x("//div[@class='breadcrumbs__title']");
    private final SelenideElement uploadFileInput = $x("//input[@type='file']");
    private final SelenideElement selectedFileToUpload = $x("//div[@class='fake-uploader']");
    private final SelenideElement uploadingPercent = $x("//div[@class='percent']");
    private final SelenideElement deleteUploadedFileIcon = $x("(//*[name()='svg'][@class='base-fu-uploaded__close'])");
    private final SelenideElement analyseButton = $x("//div[@class='base-btn mt-4 btn-process align-self-center'][text()='Analyse']");
    private final SelenideElement automatedTest = $x("//div[text()='Automated test']");
    private final SelenideElement premiumAutoApp = $x("//div[@class='swiper-slide swiper-slide-active']");
    private final SelenideElement automatedAppStartButton = $x("//div[contains(text(),'Automated test')]/../../../..//*[name()='svg']/..//div[@class='an__body__button']");
    private final SelenideElement automatedTestApp = $x("//div[text()='Automated test']/../../../../..//div[@class='an']");
    private final SelenideElement editAutomatedTestApp = $x("//div[@class='popup__header']/a");
    private final SelenideElement settingsIcon = $x("//div[@class='col-header'][text()='Settings']");
    private final SelenideElement saveButton = $x("//div[text()='Save']");
    private final SelenideElement addNewButton = $x("//div[@class='base-btn base-btn-add text-nowrap']");
    private final SelenideElement removeButton = $x("//div[@class='base-btn base-btn-icon-square delete-btn']");
    private final SelenideElement closeButton = $x("//div[text()='Close']");
    private final SelenideElement letsStartButton = $x("//div[@class='base-btn base-btn-outline']");
    private final SelenideElement applyButton = $x("//div[text()='Apply']");
    private final SelenideElement attentionModalWindow = $x("//div[@class='modal-content form']");
    private final SelenideElement nameOfServiceInput = $x("//div[@class='base-input position-relative']//label");
    private final SelenideElement premiumActivityTest = $x("//div[text()='PremiumAuto']/../../../../..//div[@class='an']");
    private final SelenideElement premiumActivityTestStartButton = $x("//div[text()='PremiumAuto']/../../../../..//div[@class='an__body__button']");
    private final SelenideElement modalPremium = $x("//div[@class='modal-content form unlock-premium-modal']");
    private final SelenideElement submitPaymentMethodButton = $x("//div[@class='base-btn w-100'][text()='Submit Payment Method']");
    private final SelenideElement analysisModelDropDown = $x("//div[text()='Analysis Model ']/../..//div[@class='multiselect']");
    private final SelenideElement aiModelDropDown = $x("//div[text()='AI Model ']/../..//div[@class='multiselect']");
    private final SelenideElement machineHumanInterfaceBasicPlugin = $x("//div[contains(text(),'Machin-human interface (basic)')]");
    private final SelenideElement callCenterStandartPlugin = $x("//div[contains(text(),'Call Center - Standard')]");
    private final SelenideElement academicResearchPlugin = $x("//div[contains(text(),'Academic research (test)')]");
    private final SelenideElement temperatureInput = $x("//div[text()='Temperature ']/../..//input[@class='base-input-control']");
    private final SelenideElement startNewAnalysisButton = $x("//div[@class='base-btn'][text()='Start a New Analysis']");
    private final SelenideElement showChatGptLogs = $x("//div[@class='base-btn'][text()='Show Chat GPT Logs']");
    private final SelenideElement chatGptLogsModalWindow = $x("//div[@class='modal-content feelgpt-result logs']");
    private final SelenideElement modifyInstructionsButton = $x("//div[@class='base-btn base-btn-outline'][text()='Modify Instructions']");
    private final SelenideElement analyzeAgainButton = $x("//div[@class='base-btn'][text()='Analyze Again']");
    private final SelenideElement importantNoticeModalWindow = $x("//div[@class='modal-content form gpt-leave-form']");
    private final SelenideElement backToResultsButton = $x("//div[@class='base-btn base-btn-outline'][text()='Back to Results']");
    private final SelenideElement modalStartANewAnalysisButton = $x("//div[@class='base-btn ml-2'][text()='Start a New Analysis']");
    private final SelenideElement audioPlayerRow = $(shadowDeepCss(".audio-player-row"));
    private final SelenideElement nmsEmotionPlayer = $(By.cssSelector("nms-dr-emotion-player"));
    private final SelenideElement riskLine = $(shadowDeepCss("nms-dr-emotion-player > div:nth-child(2) > div:nth-child(1) > div:nth-child(2) > div:nth-child(1) > div:nth-child(1) > canvas:nth-child(1)"));
    private final SelenideElement riskLineContent = $(shadowDeepCss("nms-dr-emotion-player > div:nth-child(2) > div:nth-child(1) > div:nth-child(2) > div:nth-child(1) > div:nth-child(1) > div:nth-child(2)"));
    private final SelenideElement emotionsLine = $(shadowDeepCss("nms-dr-emotion-player > div:nth-child(2) > div:nth-child(2) > div:nth-child(2) > div:nth-child(1) > div:nth-child(1) > canvas:nth-child(1)"));
    private final SelenideElement emotionsLineContent = $(shadowDeepCss("nms-dr-emotion-player > div:nth-child(2) > div:nth-child(2) > div:nth-child(2) > div:nth-child(1) > div:nth-child(1) > div:nth-child(2)"));
    private final SelenideElement stressLine = $(shadowDeepCss("nms-dr-emotion-player > div:nth-child(2) > div:nth-child(3) > div:nth-child(2) > div:nth-child(1) > div:nth-child(1) > canvas:nth-child(1)"));
    private final SelenideElement stressLineContent = $(shadowDeepCss("nms-dr-emotion-player > div:nth-child(2) > div:nth-child(3) > div:nth-child(2) > div:nth-child(1) > div:nth-child(1) > div:nth-child(2)"));
    private final SelenideElement energyLine = $(shadowDeepCss("nms-dr-emotion-player > div:nth-child(2) > div:nth-child(4) > div:nth-child(2) > div:nth-child(1) > div:nth-child(1) > canvas:nth-child(1)"));
    private final SelenideElement energyLineContent = $(shadowDeepCss("nms-dr-emotion-player > div:nth-child(2) > div:nth-child(4) > div:nth-child(2) > div:nth-child(1) > div:nth-child(1) > div:nth-child(2)"));
    private final SelenideElement summaryReportBlock = $x("//div[@class='col']");
    private final SelenideElement feelGptAnalysisTitle = $x("//div[@class='title-report']");
    private final SelenideElement fullDescriptionBlock = $x("//div[text()='Full Description']/..//div[@class='classification-text']");
    private final SelenideElement conclusionBlock = $x("//div[text()='Conclusions']/..//div[@class='classification-text']");
    private final SelenideElement callToActionTitle = $x("(//div[@class='col-title'])[3]");
    private final SelenideElement recognizedInfoIcon = $x("(//*[name()='svg'][@data-name='icon-info.svg'])[1]");
    private final SelenideElement feelGptAnalysisInfoIcon = $x("(//*[name()='svg'][@data-name='icon-info.svg'])[2]");
    private final SelenideElement callToActionInfoIcon = $x("(//*[name()='svg'][@data-name='icon-info.svg'])[3]");
    private final SelenideElement emotionsAnalysisInfoIcon = $x("(//*[name()='svg'][@data-name='icon-info.svg'])[4]");
    private final SelenideElement recognizedInfoPopup = $x("(//div[@class='popper'])[1]");
    private final SelenideElement feelGptAnalysisInfoPopup = $x("(//div[@class='popper'])[2]");
    private final SelenideElement callToActionInfoPopup = $x("(//div[@class='popper'])[3]");
    private final SelenideElement emotionsAnalysisInfoPopup = $x("(//div[@class='popper'])[4]");
    private final SelenideElement channelsDropdown = $x("//div[@class='base-dropdown-container scroll-transparent p-icon-0']");
    private final SelenideElement channelZero = $x("//li[@id='multiselect-option-1']");
    private final SelenideElement channelOne = $x("//li[@id='multiselect-option-2']");
    private final SelenideElement firstChannelNumber = $(shadowDeepCss(".rbt-f-r-c"));
    private final SelenideElement summaryReportCopyIcon = $x("//div[@class='col']//div[@class='col-title']//div//a[@href='#']");
    private final SelenideElement transcriptionCopyIcon = $x("//div[@class='d-flex fw-normal']//*[name()='svg']");
    private final SelenideElement audioLanguageDropDown = $x("//div/div[text()='Audio Language ']/../..//div[@class='multiselect']");
    private final SelenideElement reportLanguageDropDown = $x("//div/div[text()='Report Language ']/../..//div[@class='multiselect']");
    private final SelenideElement selectReportLanguageEnglish = $x("//div/div[text()='Report Language ']/../..//div[@class='multiselect']//li[@id='multiselect-option-en']");
    private final SelenideElement selectAudioLanguageEnglish = $x("//div/div[text()='Audio Language ']/../..//div[@class='multiselect']//li[@id='multiselect-option-en']");
    private final SelenideElement selectAudioLanguageHebrew = $x("//div/div[text()='Audio Language ']/../..//div[@class='multiselect']//li[@aria-label='Hebrew']");
    private final SelenideElement audioLanguageRussian = $x("//div[@class='multiselect-dropdown']//li[@id='multiselect-option-ru']");
    private final SelenideElement instructionTextAreaIFrame = $x("//div[@class='rule-list-item']//div[@class='tox-edit-area']//iframe[@class='tox-edit-area__iframe']");
    private final SelenideElement instructionTextArea = $x("//div[@class='base-rich-text']//textarea"); //div[@class='base-rich-text']//textarea //div[@class='rule-list-item']//div[@class='tox-sidebar-wrap'] //iframe[@class='tox-edit-area__iframe']
    private final SelenideElement frameTextArea = $x("//body[@id='tinymce']");
    private final SelenideElement uploadImageInputForAdvisorPreview = $x("//input[@type='file'][1]");
    private final SelenideElement uploadImageInputPersonImage = $x("(//input[@type='file'])[2]");
    private final SelenideElement checkboxPublic = $x("//span[text()='Public']/..//span[@class='base-checkbox-checkmark base-checkbox-checkmark-mr']");
    private final SelenideElement paymentModal = $x("//div[@class='modal-content form']");
    private final SelenideElement cardContent = $x("//div[@class='card-content default']");
    private final SelenideElement modalCloseIcon = $x("//div[@class='modal-close']");
    private final SelenideElement exportToPdfButton = $("svg[data-name='pdf.svg']");
    private final SelenideElement exportToJsonButton = $("svg[data-name='json-file.svg']");
    private final SelenideElement uploadedFileName = $x("//div[@class='base-fu-uploaded__name']");
    private final SelenideElement detectSpeakersResultsCheckbox = $x("//label[@class='base-checkbox disabled undefined']");
    private final SelenideElement diamondChannelZero = $x("(//div[@class='diamond-container'])[1]");
    private final SelenideElement diamondChannelOne = $x("(//div[@class='diamond-container'])[2]");
    private final SelenideElement diamondChartChannelZero = $(shadowDeepCss("nms-analysis-channel-report[channel=\"0\"] .analysis-channel-diamond"));
    private final SelenideElement diamondChartResultsChannelZero = $(shadowDeepCss("nms-analysis-channel-report[channel=\"0\"] .analysis-channel"));
    private final SelenideElement diamondChartRiskLineChannelZero = $(shadowDeepCss("nms-analysis-channel-report[channel=\"0\"] .analysis-risk"));
    private final SelenideElement diamondChartTagsChannelZero = $(shadowDeepCss("nms-analysis-channel-report[channel=\"0\"] .analysis-tags"));
    private final SelenideElement diamondChartChannelOne = $(shadowDeepCss("nms-analysis-channel-report[channel=\"1\"] .analysis-channel-diamond"));
    private final SelenideElement diamondChartResultsChannelOne = $(shadowDeepCss("nms-analysis-channel-report[channel=\"1\"] .analysis-channel"));
    private final SelenideElement diamondChartTagsChannelOne = $(shadowDeepCss("nms-analysis-channel-report[channel=\"1\"] .analysis-channel"));
    private final SelenideElement diamondChartRiskLineChannelOne = $(shadowDeepCss("nms-analysis-channel-report[channel=\"1\"] .analysis-risk"));
    private final SelenideElement expandTranscriptionIcon = $x("//div[text()='FeelGPT Transcription']/../..//*[name()='svg'][@class='arrow']");
    private final SelenideElement expandTranscriptionIconArrowDown = $x("//div[text()='FeelGPT Transcription']/../..//*[name()='svg'][@class='arrow down']");
    private final SelenideElement feelGptClassification = $x("//div[@class='classification']");
    private final SelenideElement useNoiseCleanCheckBoxDisabled = $x("//span[@class='base-checkbox-checkmark base-checkbox-checkmark-mr']");
    private final SelenideElement useNoiseCleanCheckBoxEnabled = $x("//span[@class='base-checkbox-checkmark base-checkbox-checkmark-mr base-checkbox-checkmark-checked']");
    private final SelenideElement feelGptTermsOfUseCheckbox = $x("//div[text()='I agree to the General ']/..//span[@class='base-checkbox-checkmark']");
    private final SelenideElement baseCheckbox = $x("//label[@class='base-checkbox']");
    private final SelenideElement detectSpeakersCheckbox = $x("//span[text()='Detect Speakers (Mono files only)']/..//span[@class='base-checkbox-checkmark base-checkbox-checkmark-mr']");
    private final SelenideElement classificationText = $x("//div[@class='classification-text']");
    private final SelenideElement emotionalPlayer = $x("//div[@class='emo-player-panel']");
    private final SelenideElement sensitivityDropdown = $x("//div[text()='Sensitivity ']/../..//div[@class='multiselect']");
    private final SelenideElement lowSensitivity = $x("//li[@id='multiselect-option-low']");
    private final SelenideElement generalSettingsEditIcon = $x("//div[text()='General Settings']/..//a[@href='#']");
    private final SelenideElement reportInstructionsEditIcon = $x("//div[text()='Report Instructions']/..//a[@href='#']");
    private final SelenideElement notifyPopup = $x("//div[@class='badge-notify badge-notify-visible']");
    private final SelenideElement premiumMark = $x("//div[text()='PremiumAuto']/../../../../..//div[@class='an']//div//div[@class='an__header__badge'][normalize-space()='Premium']");
    private final SelenideElement premiumEditButton = $x("//div[contains(text(),'PremiumAuto')]//*[name()='svg']");
    private final SelenideElement maybeLaterButton = $x("//div[@class='base-btn base-btn-outline mr-2 w-100'][text()='Maybe Later']");
    @Getter
    private final SelenideElement fraudDetectionApp = $x("//div[text()='General Fraud Detector']/../../../../..//div[@class='an__header__title_inner']");
    private final SelenideElement fraudDetectionAppEditIcon = $x("//div[contains(text(),'General Fraud Detector')]//*[name()='svg']");
    @Getter
    private final SelenideElement fraudDetectionAppStartButton = $x("//div[text()='General Fraud Detector']/../../../../..//div[@class='an__body__button']");
    private final SelenideElement pricingBlock = $x("//div[@class='pricing-block mt-4']");
    private final SelenideElement editSaveButton = $x("/html//div[@id='page_data']/div//div[@class='base-btn']");
    private final SelenideElement breadCrumbFeelGpt =$x("//div[@id='page_data']//div[@class='d-flex flex-row']//div[2]");
    private final SelenideElement checkBoxNoiseCleanEditPageDisabled = $x("//span[@class='base-checkbox-checkmark base-checkbox-checkmark-mr']");
    private final SelenideElement checkBoxNoiseCleanBodyPage = $x("//*[@id=\"page_data\"]/div/div[2]/div[1]/div[2]/div[3]/div/label/span[2]");
    private final SelenideElement leavePageButton = $x("//div[@class='base-btn w-50 ml-2']");
    private final SelenideElement checkBoxNoiseCleanEditPageEnabled = $x("//span[@class='base-checkbox-checkmark base-checkbox-checkmark-mr base-checkbox-checkmark-checked']");
    private final SelenideElement sttProviderDropDown = $x("//div[text()='STT Provider ']/../..//div[@class='multiselect']");
    private final SelenideElement speechmaticsSttProvider = $x("//span[normalize-space()='Speechmatics']");
    private final SelenideElement expandFeelGptTranscription = $x("//div[text()='FeelGPT Transcription']/../..//*[@data-name='arrow-up-2.svg']");
    private final SelenideElement transcriptionTable = $(shadowDeepCss(".sttsal-container"));
    private final SelenideElement transcriptionRiskLine = $(shadowDeepCss(".sttsal-risk-line"));
    private final SelenideElement transcriptionLva = $(shadowDeepCss(".sttsal-lva"));
    private final SelenideElement transcriptionEmotionsTags = $(shadowDeepCss(".s-fgpt-list"));
    private final SelenideElement  archiveToggle = $x("//span[@class='toggle-label']");
    private final SelenideElement inputTextIntoCategory  = $x("//div[@class='w-25']//input[@class='multiselect-tags-search']");
    private final SelenideElement selectTextIntoCategory  = $x("//div[@class='multiselect-tags-search-wrapper']");
    private final SelenideElement selectAutoTestIntoCategory  = $x("//div[text()='Auto test']");
    private final SelenideElement categoryDropDown  = $x("//div[text()='Category ']/../..//div[@class='multiselect']");
    private final SelenideElement selectGpt4IntoAnalysisModelDropDown  = $x("//li[@id='multiselect-option-gpt-4o']");
    private final SelenideElement maxFileLengthInput  = $x("//div[text()='Max File length ']/../..//input[@class='base-input-control']");
    private final SelenideElement swiperNextButton  = $x("//div[@id='btnSwiperNext']");
    private final SelenideElement feelGptResult = $x("//div[@class='feelgpt-result-page']");
    private final SelenideElement arrowOpenFeelGptTranscription = $x("//div[@class='collapse-header']//div[text()='FeelGPT Transcription']/../../*[name()='svg']"); // not ideal but stable xpath
    private final SelenideElement arrowOpenProfilesTranscription = $x("//div[@class='collapse-header']//div[text()='Profiles ']/../../*[name()='svg']"); // not ideal but stable xpath
    private final SelenideElement analysisInnerContainer = $x("//div[@class='analysis-inner-container']");
    private final SelenideElement exitWithoutSaving = $x("//div[text()='Exit Without Saving']");
    private final SelenideElement body = $x("//body");
    private final SelenideElement yesArchiveItButton = $x("//div[text()='Yes, archive it']/.");
    private final SelenideElement yesDeleteAdvisorButton = $x("//div[normalize-space()='Yes']");
    private final SelenideElement testAdvisorPluginLva = $x("//div[text()='Test Advisor (plugin: LVA).']");
    private final SelenideElement keepEditedVersionButton = $x("//div[@class='base-btn'][text()='Keep Edited Version']");
    private final SelenideElement myAdvisorButton = $x("//div[contains(text(),'My Advisors')]");
    private final SelenideElement textWrapper = $x("//div[@class='text-wrapper']");
    private final SelenideElement addCreditsAndAnalyzeButton = $x("//div[@class='base-btn text-nowrap']");
    private final SelenideElement generalFraudDetectorHiddenArea = $x("//div[text()='General Fraud Detector']/../../../..//div[@class='an__footer__hidden']");
    private final SelenideElement randomTitle = $x("//div[@class='breadcrumbs__title']");
    private final SelenideElement loadingStageTranscribing = $x("//div[@class='anim marker--2']");
    private final SelenideElement loadingStageGenerating = $x("//div[@class='anim marker--3']");
    private final SelenideElement notificationPopupWindow = $x("//div[@class='badge-notify-text']");
    private final SelenideElement approveActionInput = $x("//div[@class='modal-content form project-form__modal']//input");
    private final SelenideElement paginator = $x("//div[@class='bt-pagination']");
    private final SelenideElement windowWithDownloadedFiles = $x("//div[@class='base-fu-files']");
//    private static final SelenideElement deleteUploadedFileIcon= $x("//div[@class='base-fu-uploaded align-items-center']//*[name()='svg'][@name='trash-red']");
    private final SelenideElement playUploadedFileIcon = $x("//div[@class='base-fu-uploaded align-items-center']//*[name()='svg'][@data-name='play2.svg']");
    private final SelenideElement successfullyUploadedFileIcon = $x("//div[@class='base-fu-uploaded align-items-center']//*[name()='svg'][@class='ico-success']");
    private final SelenideElement speakerModeDropDown = $x("//div[text()='Speaker Mode ']/../..//div[@class='multiselect']");
    private final SelenideElement languageDropDown = $x("//div[text()='Language ']/../..//div[@class='multiselect']");
    private final SelenideElement selectMultiSpeakers = $x("//li[@id='multiselect-option-multiple']");
    private final SelenideElement selectEnglishLanguage = $x("//li[@id='multiselect-option-en']");
    private final SelenideElement priceField = $x("//div[@class='base-input w-price']");
    private final SelenideElement allowFileUploadToggle = $x("//div[@class='base-toggle justify-content-start']//div[contains(text(),'Allow File Upload')]");
    private final SelenideElement allowVideoUploadCheckbox = $x("//span[contains(text(),'Video Upload')]");
    private final SelenideElement allowBatchUProcessingCheckbox = $x("//span[contains(text(),'Batch Processing')]");
    private final SelenideElement enableMicrophoneAccess = $x("//div[@class='base-toggle justify-content-start']//div[contains(text(),'Enable Microphone Access')]");
    private final SelenideElement enableSpeechToText = $x("//div[@class='base-toggle justify-content-start']//div[contains(text(),'Enable Speech to Text')]");
    private final SelenideElement enableAiReportAndInstructions = $x("//div[@class='base-toggle justify-content-start']//div[contains(text(),'Enable AI Report & Instructions')]");
    private final SelenideElement minimalMinutesLengthOfFile = $x("//div[@class='d-flex flex-row align-items-center gap-6-px']/div[1]//input[@class='base-input-control minutes']");
    private final SelenideElement minimalSecondsLengthOfFile = $x("//div[@class='d-flex flex-row align-items-center gap-6-px']/div[1]//input[@class='base-input-control seconds']");
    private final SelenideElement maximumMinutesLengthOfFile = $x("//div[@class='d-flex flex-row align-items-center gap-6-px']/div[3]//input[@class='base-input-control minutes']");
    private final SelenideElement maximumSecondsLengthOfFile = $x("//div[@class='d-flex flex-row align-items-center gap-6-px']/div[3]//input[@class='base-input-control seconds']");
    private final SelenideElement advancedSettingsHideButton = $x("//div[@class='btn-link cursor-pointer']");
    private final SelenideElement showFeelGptEmotionsToggle = $x("//div[@class='base-toggle justify-content-start']//div[contains(text(),'Show FeelGPT emotions')]");
    private final SelenideElement statisticalAnalysisSummary = $x("//div[@class='base-toggle justify-content-start']//div[contains(text(),'Use Statistical Analysis Summary from the Entire Test')]");
    private final SelenideElement uploadImageInputForLogoForReport = $x("//input[@type='file'][1]");
    private final SelenideElement showAiSummaryReportCheckbox = $x("//span[contains(text(),'Show AI Summary Report')]");
    private final SelenideElement showEmotionalDiamondCheckbox = $x("//span[contains(text(),'Show Emotional Diamond')]");
    private final SelenideElement showEmotionalPlayerCheckbox = $x("//span[contains(text(),'Show Emotional Player')]");
    private final SelenideElement showTranscriptionCheckbox = $x("//span[contains(text(),'Show Transcription')]");
    private final SelenideElement showProfilesCheckbox = $x("//span[contains(text(),'Show Profiles')]");
    private final SelenideElement aiSummaryPreview = $x("//div[@class='styled-border col-full_desc']");
    private final SelenideElement emotionalDiamondPreview = $x("//div[@class='round-border p-3 mb-3']");
    private final SelenideElement emotionalPlayerPreview = $x("//div[@class='emo-player mb-3 mt-3']");
    private final SelenideElement transcriptionPreview = $x("//div[@class='collapse-container mt-3'][1]");
    private final SelenideElement showProfilesPreview = $x("//div[@class='collapse-container mt-3'][2]");
    private final SelenideElement settingUpAiCreativity = $x("//div[text()='AI Creativity Level']/../..//div[@class='knob']");
    private final SelenideElement analysisContext = $x("//div[@class='gpt-menu']//div[contains(text(),'Analysis Context')]");
    private final SelenideElement generalSettings = $x("//div[@class='gpt-menu']//div[contains(text(),'General Settings')]");
    private final SelenideElement reportInstructions  = $x("//div[@class='gpt-menu']//div[contains(text(),'Report Instructions')]");
    private final SelenideElement logSummaryInstructions   = $x("//div[@class='gpt-menu']//div[contains(text(),'Log Summary Instructions')]");
    private final SelenideElement textArea   = $x("//textarea[@class='base-input-control']");
    private final SelenideElement feelGptAi = $x("//span[normalize-space()='FeelGPT.AI']");
    private final SelenideElement analyzeNowSidebar = $x("//div[contains(text(),'Analyze Now')]");
    private final SelenideElement noGoBackButton = $x("//div[@class='base-btn w-50 base-btn-outline']");
    private final SelenideElement yesLeaveThePageButton = $x("//div[@class='base-btn w-50 ml-2']");
    private final SelenideElement automatedTestHiddenArea = $x("//div[text()='Automated test']/../../../..//div[@class='an__footer__hidden']");
    private final SelenideElement threeDotsButtonToManageAdvisor = $x("//div[@class='menu align-self-center']");
    private final SelenideElement archivedButton = $x("//div[@class='base-btn base-btn-outline w-auto archive-btn']");


    public void selectNoiseCleanCheckbox() {
        useNoiseCleanCheckBoxDisabled.click();
        useNoiseCleanCheckBoxEnabled.shouldBe(visible);
    }

    public void openTemplatesTab(){
        templatesTab.shouldBe(visible);
        templatesTab.click();
        archiveToggle.shouldNotBe(visible);
    }

    public void selectDetectSpeakersCheckbox() {
        uploadingPercent.shouldNotBe(visible);
        if (detectSpeakersCheckbox.is(disappear)) {
            if (uploadedFileName.is(text("test1 m4a test.m4a"))) {
                deleteUploadedFileIcon.click();
                uploadFile(MONO_M4A);
                deleteUploadedFileIcon.shouldBe(visible);
            } else if (uploadedFileName.is(text("mono.wav"))) {
                deleteUploadedFileIcon.click();
                uploadFile(MONO_AUDIO);
                deleteUploadedFileIcon.shouldBe(visible);
            }
        } else {
            detectSpeakersCheckbox.shouldBe(visible);
            detectSpeakersCheckbox.click();
        }
    }

    public void checkDetectSpeakersIsNotDisplayed() {
        uploadedFileName.shouldHave(text("Esenin_Audio.mp3"));
        detectSpeakersCheckbox.shouldNotBe(visible);
    }

    public void selectAudioLanguageRussian() {
        audioLanguageDropDown.click();
        audioLanguageRussian.shouldBe(interactable).shouldBe(enabled).click();
    }

    public void selectAudioLanguageEnglish() {
        audioLanguageDropDown.shouldBe(visible).click();
        selectAudioLanguageEnglish.shouldBe(exist);
//        selectAudioLanguageHebrew.shouldBe(interactable).shouldBe(enabled).click();
//        selectAudioLanguageEnglish.shouldBe(not(interactable))
//        selectAudioLanguageEnglish.shouldBe(interactable).shouldBe(enabled);
        selectAudioLanguageEnglish.click();
    }

    public void selectReportLanguageEnglish() {
        reportLanguageDropDown.shouldBe(visible).click();
        selectReportLanguageEnglish.shouldBe(interactable).shouldBe(enabled);
        selectReportLanguageEnglish.click();
    }

    public void uploadClintonFileToAnalyze() {
        uploadFileInput.uploadFile(new File("src/main/resources/Clinton_denial.mp4"));
        selectedFileToUpload.shouldBe(visible);
        deleteUploadedFileIcon.shouldBe(visible);
    }

    public void uploadRussianVideoFileToAnalyze() {
        uploadFileInput.uploadFile(new File(ESENIN_VIDEO));
        selectedFileToUpload.shouldBe(visible);
        deleteUploadedFileIcon.shouldBe(visible);
    }

    public void uploadRussianAudioFileToAnalyze() {
        uploadFileInput.uploadFile(new File(ESENIN_AUDIO));
        selectedFileToUpload.shouldBe(visible);
        deleteUploadedFileIcon.shouldBe(visible);
    }

    public void uploadJapanAudioFileToAnalyze() {
        uploadFileInput.uploadFile(new File(JAPAN_AUDIO));
        selectedFileToUpload.shouldBe(visible);
        deleteUploadedFileIcon.shouldBe(visible);
    }

    public void uploadMonoAudioFileToAnalyze() {
        uploadFileInput.uploadFile(new File(MONO_AUDIO));
        selectedFileToUpload.shouldBe(visible);
        deleteUploadedFileIcon.shouldBe(visible);
    }

    public void uploadThreeHoursAudioFileToAnalyze() {
        uploadFileInput.uploadFile(new File(THREE_HOURS_AUDIO));
        selectedFileToUpload.shouldBe(visible);
        deleteUploadedFileIcon.shouldBe(visible);
    }

    public void checkDetectSpeakersResults() {
        detectSpeakersResultsCheckbox.shouldBe(visible);
        detectSpeakersResultsCheckbox.shouldHave(text("Detect Speakers"));
    }
    public void deleteUploadedFile() {
        uploadedFileName.shouldBe(visible);
        deleteUploadedFileIcon.click();
    }

    public void analyzingFile() {
        uploadingPercent.shouldNotBe(visible);
        actions().moveToElement(feelGptTermsOfUseCheckbox).perform();
        feelGptTermsOfUseCheckbox.shouldBe(visible);
        feelGptTermsOfUseCheckbox.click();
        actions().moveToElement(analyseButton).perform();
        analyseButton.shouldBe(visible);
        analyseButton.click();
    }

    public void checkingSummaryReportOfAnalysis() {
        if (pageTitle.is(text("FeelGPT.AI Advisors Fraud Detection Clinton_denial.mp4"))) {
            pageTitle.shouldBe(visible);
        } else if (pageTitle.is(text("FeelGPT.AI Advisors Fraud Detection japan.wav"))) {
            pageTitle.shouldBe(visible);
        }
        if (feelGptAnalysisTitle.is(text("Analysis Summary Report - Clinton_denial.mp4"))) {
            feelGptAnalysisTitle.shouldBe(visible);
        } else if (feelGptAnalysisTitle.is(text("Analysis Summary Report - japan.wav"))) {
            feelGptAnalysisTitle.shouldBe(visible);
        }
        summaryReportBlock.shouldBe(visible);
        if (pageTitle.is(text("FeelGPT.AI Advisors Fraud Detection japan.wav"))) {
            feelGptClassification.shouldBe(visible);
        }
        audioPlayerRow.shouldBe(visible);
    }

    public void checkNewActivitySummaryReport() {
        pageTitle.shouldHave(text("FeelGPT.AI Advisors Automated test JokerForAutoTest.mp3"));
        feelGptResult.shouldBe(visible);
        feelGptAnalysisTitle.shouldHave(text("Analysis Summary Report - JokerForAutoTest.mp3"));
        textWrapper.shouldBe(visible);
//        classificationText.shouldBe(visible);
// Need to scroll to arrowOpenProfilesTranscription because lower report window block click
        arrowOpenFeelGptTranscription.shouldBe(visible);
        actions().moveToElement(arrowOpenProfilesTranscription).perform();
        arrowOpenFeelGptTranscription.click();
        analysisInnerContainer.shouldBe(visible);
        arrowOpenFeelGptTranscription.click();
        arrowOpenProfilesTranscription.shouldBe(visible);
        actions().moveToElement(arrowOpenProfilesTranscription).perform();
        arrowOpenProfilesTranscription.click();
        //Need to check all elements in shadow dom
        arrowOpenProfilesTranscription.click();
    }

    public void checkPlayerIsNotVisible() {
        summaryReportBlock.shouldBe(visible);
        emotionalPlayer.shouldNotBe(visible);
        riskLine.shouldNotBe(visible);
        emotionsLine.shouldNotBe(visible);
        energyLine.shouldNotBe(visible);
        stressLine.shouldNotBe(visible);
    }

    public void checkPlayerIsVisible() {
            checkingRiskLine();
            checkingEmotionsLine();
            checkingStressLine();
            checkingEnergyLine();
    }

    public void checkDiamondChannels() {
        diamondChannelZero
                .shouldBe(visible)
                .shouldHave(text("Channel 0 "))
                .shouldHave(text("Emotional"))
                .shouldHave(text("Uneasy"))
                .shouldHave(text("Stressful"))
                .shouldHave(text("Thoughtful"))
                .shouldHave(text("Confident"))
                .shouldHave(text("Concentrated"))
                .shouldHave(text("Energetic"))
                .shouldHave(text("Passionate"))
                .shouldHave(text("High Risk"))
                .shouldHave(text("Medium Risk"))
                .shouldHave(text("Suspected"))
                .shouldHave(text("Energy"))
                .shouldHave(text("Stress"))
                .shouldHave(text("Mental Effort"))
                .shouldHave(text("Confidence"))
                .shouldHave(text("Excitement"))
                .shouldHave(text("Distress"));
        diamondChannelOne
                .shouldBe(visible)
                .shouldHave(text("Channel 1"))
                .shouldHave(text("Emotional"))
                .shouldHave(text("Uneasy"))
                .shouldHave(text("Stressful"))
                .shouldHave(text("Thoughtful"))
                .shouldHave(text("Confident"))
                .shouldHave(text("Concentrated"))
                .shouldHave(text("Energetic"))
                .shouldHave(text("Passionate"))
                .shouldHave(text("High Risk"))
                .shouldHave(text("Medium Risk"))
                .shouldHave(text("Suspected"))
                .shouldHave(text("Energy"))
                .shouldHave(text("Stress"))
                .shouldHave(text("Mental Effort"))
                .shouldHave(text("Confidence"))
                .shouldHave(text("Excitement"))
                .shouldHave(text("Distress"))
                .shouldHave(text("Tags:"));
    }

    public void checkExportButtons() {
        exportToPdfButton.shouldBe(visible);
        exportToJsonButton.shouldBe(visible);
    }

        public void checkingRiskLine() {
        actions().sendKeys(PAGE_DOWN).perform();
        nmsEmotionPlayer.shouldBe(visible);
        riskLine.shouldBe(visible);
        riskLine.hover();
        actions().moveToElement(riskLine).perform();
        riskLineContent.shouldBe(visible);
    }

    public void checkingEmotionsLine() {
        emotionsLine.shouldBe(visible);
        emotionsLine.hover();
//        actions().moveToElement(emotionsLine).perform();
        emotionsLineContent
                .shouldBe(visible)
                .shouldHave(text("Sadness:"))
                .shouldHave(text("Joy:"))
                .shouldHave(text("Aggression:"));
    }

    public void checkingStressLine() {
//        actions().moveToElement(stressLine).perform();
        stressLine.shouldBe(visible);
        stressLine.hover();
        stressLineContent.shouldBe(visible);
        stressLineContent.shouldHave(text("Stress:"));
    }

    public void checkingEnergyLine() {
//        actions().moveToElement(energyLine).perform();
//        actions().sendKeys(PAGE_DOWN).perform();
        energyLine.shouldBe(visible);
        energyLine.hover();
        energyLineContent.shouldBe(visible).shouldHave(text("Energy:"));
    }

    public void checkingInfoIcons() {
        actions().moveToElement(recognizedInfoIcon).perform();
        recognizedInfoPopup.shouldBe(visible);
        recognizedInfoPopup.shouldHave(text("Recognized Text"));
        actions().moveToElement(feelGptAnalysisInfoIcon).perform();
        feelGptAnalysisInfoPopup.shouldBe(visible);
        feelGptAnalysisInfoPopup.shouldHave(text("FeelGPT Analysis"));
        actions().moveToElement(callToActionInfoIcon).perform();
        callToActionInfoPopup.shouldBe(visible);
        callToActionInfoPopup.shouldHave(text("Call to actions"));
        emotionsAnalysisInfoIcon.scrollIntoView(true);
        sleep(1000);
        actions().moveToElement(emotionsAnalysisInfoIcon).perform();
        emotionsAnalysisInfoPopup.shouldBe(visible);
        emotionsAnalysisInfoPopup.shouldHave(text("Playable, color-coded visualization, or an emotional \"map\" of the complete recording"));
    }

    public void checkingGptLogs() {
        showChatGptLogs.click();
        chatGptLogsModalWindow.shouldBe(visible);
        chatGptLogsModalWindow.shouldHave(text("Chat GPT Logs"));
        closeButton.click();
    }

    public void startingNewAnalysis() {
        startNewAnalysisButton.click();
        if (feelGptAdvisorsPopup.is(visible)) {
            gotItButton.click();
        }
    }

    ElementsCollection activityCheckboxes = $$("span.base-checkbox-checkmark.base-checkbox-checkmark-mr");


    public void addingNewActivityTemplate(String nameOfService, String shortDescription, String longDescription,
                                          String guidelinesText, String analysisContextText, String generalSettingsText,
                                          String reportInstructionsText, String logSummaryInstructionsText) {
        addNewButton.shouldBe(visible);
        addNewButton.click();
        loading.shouldBe(disappear);
        sleep(1000);
        BACK_BUTTON_LOADER_PAGE_FEEL_GPT.shouldBe(visible);
        CREATE_BUTTON_FOR_FEEL_GPT.shouldBe(visible);
        GENERAL_TAB.shouldBe(visible);
        SETTINGS_TAB.shouldBe(visible);
        AI_Instructions_TAB.shouldBe(visible);
        PREMIUM_SERVICE_CHECKBOX.shouldBe(visible);
        CARD_GLOW_CHECKBOX.shouldBe(visible).click();
        PUBLIC_CHECKBOX.shouldBe(visible).click();
        NEW_SERVICE_CHECKBOX.shouldBe(visible).click();
        nameOfServiceInput.shouldBe(visible);
        nameOfServiceInput.sendKeys(nameOfService);
        speakerModeDropDown.shouldBe(visible).click();
        selectMultiSpeakers.shouldBe(interactable).shouldBe(enabled);
        selectMultiSpeakers.click();
        languageDropDown.shouldBe(visible).click();
        selectEnglishLanguage.shouldBe(interactable).shouldBe(enabled);
        selectEnglishLanguage.click();
        categoryDropDown.shouldBe(visible);
        categoryDropDown.click();
        selectAutoTestIntoCategory.shouldBe(interactable).shouldBe(enabled);
        selectAutoTestIntoCategory.click();
        uploadImageInputForAdvisorPreview.uploadFile(new File("src/main/resources/testImage.jpg"));
        switchTo().frame(0);
        frameTextArea.sendKeys(shortDescription);
        switchTo().parentFrame();
        switchTo().frame(1);
        frameTextArea.sendKeys(longDescription);
        switchTo().parentFrame();
        switchTo().frame(2);
        frameTextArea.sendKeys(guidelinesText);
        switchTo().parentFrame();
        SETTINGS_TAB.shouldBe(visible).click();
        analysisModelDropDown.shouldBe(visible);
        analysisModelDropDown.click();
        callCenterStandartPlugin.shouldBe(interactable).shouldBe(enabled);
        callCenterStandartPlugin.click();
        priceField.shouldBe(visible);
        sensitivityDropdown.shouldBe(visible).click();
        lowSensitivity.shouldBe(visible).click();
        allowFileUploadToggle.shouldBe(interactable).shouldBe(enabled);
        allowVideoUploadCheckbox.shouldBe(visible).click();
        allowBatchUProcessingCheckbox.shouldBe(visible).click();
        enableMicrophoneAccess.shouldBe(interactable).shouldBe(enabled);
        enableSpeechToText.shouldBe(interactable).shouldBe(enabled);
        enableAiReportAndInstructions.shouldBe(interactable).shouldBe(enabled);
        minimalMinutesLengthOfFile.shouldBe(visible).sendKeys(Keys.CONTROL + "a", Keys.DELETE);
        minimalMinutesLengthOfFile.shouldBe(visible).sendKeys("00");
        minimalSecondsLengthOfFile.shouldBe(visible).sendKeys(Keys.CONTROL + "a", Keys.DELETE);
        minimalSecondsLengthOfFile.shouldBe(visible).sendKeys("05");
        maximumMinutesLengthOfFile.shouldBe(visible).sendKeys(Keys.CONTROL + "a", Keys.DELETE);
        maximumMinutesLengthOfFile.shouldBe(visible).sendKeys("120");
        maximumSecondsLengthOfFile.shouldBe(visible).sendKeys(Keys.CONTROL + "a", Keys.DELETE);
        maximumSecondsLengthOfFile.shouldBe(visible).sendKeys("05");
        advancedSettingsHideButton.shouldBe(visible).click();
        showFeelGptEmotionsToggle.shouldBe(hidden);
        statisticalAnalysisSummary.shouldBe(hidden);
        advancedSettingsHideButton.shouldBe(visible).click();
        showFeelGptEmotionsToggle.shouldBe(visible);
        statisticalAnalysisSummary.shouldBe(visible);
        uploadImageInputForLogoForReport.uploadFile(new File("src/main/resources/Wartortle.png"));
        uploadImageInputPersonImage.uploadFile(new File("src/main/resources/Cheryzar.png"));
        showProfilesCheckbox.scrollIntoView(true);
        showAiSummaryReportCheckbox.shouldBe(visible).click();
        aiSummaryPreview.shouldBe(hidden);
        showAiSummaryReportCheckbox.shouldBe(visible).click();
        aiSummaryPreview.shouldBe(visible);
        showEmotionalDiamondCheckbox.shouldBe(visible).click();
        emotionalDiamondPreview.shouldBe(hidden);
        showEmotionalDiamondCheckbox.shouldBe(visible).click();
        emotionalDiamondPreview.shouldBe(visible);
        showEmotionalPlayerCheckbox.shouldBe(visible).click();
        emotionalPlayerPreview.shouldBe(hidden);
        showEmotionalPlayerCheckbox.shouldBe(visible).click();
        emotionalPlayerPreview.shouldBe(visible);
        showTranscriptionCheckbox.shouldBe(visible).click();
        showProfilesCheckbox.shouldBe(visible).click();
        transcriptionPreview.shouldBe(hidden);
        showProfilesPreview.shouldBe(hidden);
        showTranscriptionCheckbox.shouldBe(visible).click();
        showProfilesCheckbox.shouldBe(visible).click();
        transcriptionPreview.shouldBe(visible);
        showProfilesPreview.shouldBe(visible);
        AI_Instructions_TAB.shouldBe(visible).click();
        aiModelDropDown.shouldBe(visible);
        aiModelDropDown.click();
        selectGpt4IntoAnalysisModelDropDown.shouldBe(interactable).shouldBe(enabled);
        selectGpt4IntoAnalysisModelDropDown.click();
        actions().clickAndHold(settingUpAiCreativity).moveByOffset(20, 0).release().perform();
        analysisContext.shouldBe(visible);
        textArea.shouldBe(visible).sendKeys(analysisContextText);
        generalSettings.shouldBe(visible).click();
        textArea.shouldBe(visible).sendKeys(generalSettingsText);
        reportInstructions.shouldBe(visible).click();
        textArea.shouldBe(visible).sendKeys(reportInstructionsText);
        logSummaryInstructions.shouldBe(visible).click();
        textArea.shouldBe(visible).sendKeys(logSummaryInstructionsText);
        CANCEL_BUTTON.shouldBe(visible);
        CREATE_BUTTON.shouldBe(visible).click();

    }

    public void openingFeelGptAi() {
        if (feelGptAi.is(disappear)) {
            analyzeNowSidebar.click();
        }
        sleep(200);
        if (attentionModalWindow.is(visible)) {
            noGoBackButton.click();
        }
        feelGptAi.shouldBe(visible).click();
        if (attentionModalWindow.is(visible)) {
            yesLeaveThePageButton.click();
        }
    }

    public void refreshPageIfAutotestDisappear() {
        if (automatedTest.is(disappear)) {
            refresh();
            gotItButton.click();
        }
    }

    public void checkedAutomatedTestAdvisorIsCreated() {
        actions().moveToElement(automatedTest).perform();
        automatedTest.shouldBe(visible);
        automatedTestHiddenArea.hover();
        editAutomatedTestApp.shouldBe(visible);
        letsStartButton.shouldBe(visible);
    }

    public void checkAutomatedTestAdvisorIsDisappear() {
        if (automatedTest.is(visible)) {
            refresh();
            gotItButton.click();
        }
        automatedTest.shouldNotBe(visible);
    }

    public void checkingAutomatedTestAnalysisResults() {
        pageTitle.shouldHave(text("FeelGPT.AI Advisors Automated test Clinton_denial.mp4"));
        summaryReportBlock.shouldBe(visible);
        feelGptAnalysisTitle.shouldBe(visible);
        fullDescriptionBlock.shouldBe(visible);
        conclusionBlock.shouldBe(visible);
        callToActionTitle.shouldBe(visible);
        audioPlayerRow.shouldBe(visible);
    }

    public void editInstructionsInResults(String modifyText, String modifyEdit) {
        modifyInstructionsButton.shouldBe(visible, Duration.ofSeconds(35)).click();
        loading.shouldBe(disappear);
        sleep(1000);
        BACK_BUTTON_LOADER_PAGE_FEEL_GPT.shouldBe(visible);
        GENERAL_TAB.shouldBe(visible);
        AI_Instructions_TAB.shouldBe(visible);
        PREMIUM_SERVICE_CHECKBOX.shouldBe(visible);
        SETTINGS_TAB.shouldBe(visible).click();


        analysisModelDropDown.click();
        machineHumanInterfaceBasicPlugin.shouldBe(interactable).shouldBe(enabled);
        machineHumanInterfaceBasicPlugin.click();
        keepEditedVersionButton.shouldBe(visible);
        keepEditedVersionButton.click();
        uploadImageInputForAdvisorPreview.uploadFile(new File("src/main/resources/top2v.jpg"));
        uploadImageInputPersonImage.uploadFile(new File("src/main/resources/testImage.jpg"));
        generalSettingsEditIcon.shouldBe(visible);
        generalSettingsEditIcon.click();
        switchTo().frame(instructionTextAreaIFrame);
        body.setValue(modifyText);
        switchTo().parentFrame();
        pageTitle.click();
        reportInstructionsEditIcon.shouldBe(visible);
        reportInstructionsEditIcon.click();
        switchTo().frame(instructionTextAreaIFrame);
        body.setValue(modifyEdit);
        switchTo().parentFrame();
        pageTitle.click();
        switchTo().frame(0);
        frameTextArea.sendKeys(modifyEdit);
        switchTo().parentFrame();
        switchTo().frame(1);
        frameTextArea.sendKeys(modifyEdit);
        switchTo().parentFrame();
        switchTo().frame(2);
        frameTextArea.sendKeys(modifyEdit);
        switchTo().parentFrame();
        actions().moveToElement(saveButton).perform();
        saveButton.click();
        closeButton.click();
        if (gotItButton.is(visible)) {
            gotItButton.click();
        }
    }

    public void runningAnalyseAgain() {
        classificationText.shouldBe(visible);
        analyzeAgainButton.click();
//      Add checks
    }

    public void archivingAutomatedTestAdvisor() {
        if (feelGptAdvisorsPopup.is(visible)) {
            feelGptTermsOfUseCheckbox.click();
            gotItButton.click();
        }
        pageTitle.shouldBe(visible);
        pageTitle.shouldHave(text("Automated test"));
        archivedButton.shouldBe(visible).click();
        attentionModalWindow.shouldBe(visible);
        attentionModalWindow.shouldHave(text("Advisor Archiving\n" +
                "Are you sure you want to archive Advisor Automated test?\n" +
                "No, cancel action\n" +
                "Yes, archive it"));
        yesArchiveItButton.shouldBe(visible);
        yesArchiveItButton.click();
        if (gotItButton.is(visible)) {
            gotItButton.click();
        }
    }

    public void deletingAutomatedTestAdvisor() {
        if (feelGptAdvisorsPopup.is(visible)) {
            feelGptTermsOfUseCheckbox.click();
            gotItButton.click();
        }
        pageTitle.shouldBe(visible);
        pageTitle.shouldHave(text("Automated test"));
        removeButton.shouldBe(visible).click();
        attentionModalWindow.shouldBe(visible);
        attentionModalWindow.shouldHave(text("Attention\n" +
                "Are you sure you want to delete this Advisor?\n" +
                "Cancel\n" +
                "Yes"));
        yesDeleteAdvisorButton.shouldBe(visible);
        yesDeleteAdvisorButton.click();
        if (gotItButton.is(visible)) {
            gotItButton.click();
        }
    }

    public void checkingChannelsAndCopyIcon() {
        expandTranscriptionIcon.shouldBe(visible);
        expandTranscriptionIcon.click();
        channelsDropdown.shouldBe(visible);
        channelsDropdown.click();
        channelZero.click();
        firstChannelNumber.shouldHave(text("Ch0"));
        channelsDropdown.click();
        channelOne.click();
        if (pageTitle.is(text("FeelGPT.AI Advisors Fraud Detection Clinton_denial.mp4"))) {
            firstChannelNumber.shouldNotBe(visible);
        } else if (pageTitle.is(text("FeelGPT.AI Advisors Fraud Detection japan.wav"))) {
            firstChannelNumber.shouldHave(text("Ch1"));
        }
        summaryReportCopyIcon.shouldBe(visible);
        transcriptionCopyIcon.shouldBe(visible);
        expandTranscriptionIconArrowDown.click();
    }

    public void checkingPopupWithoutCard() {
        uploadFileInput.uploadFile(new File(JOKER_FOR_AUTO_TEST)); // MONO
        actions().moveToElement(feelGptTermsOfUseCheckbox).perform();
        feelGptTermsOfUseCheckbox.shouldBe(visible).click();
        uploadingPercent.shouldNotBe(visible);
        actions().moveToElement(analyseButton).perform();
        analyseButton.shouldBe(visible).click();
        cardContent.shouldNotBe(visible);
        modalCloseIcon.shouldBe(visible).click();
    }

    public void checkingPopupWithCard() {
        paymentModal
                .shouldBe(visible)
                .shouldHave(text("Additional Credits Needed"));
        addCreditsAndAnalyzeButton
                .shouldBe(visible)
                .shouldHave(text("Add Credits & Analyze"));
        modalCloseIcon.click();
    }

    public void selectPremiumActivity() {
        premiumActivityTest.shouldBe(visible);
        premiumMark.shouldBe(visible);
        premiumActivityTestStartButton.click();
    }

    public void editPremiumActivity(){
        premiumActivityTest.shouldBe(visible);
        premiumEditButton.shouldBe(visible).click();
    }

    public void checkPremiumModalIsDisplayed() {
        modalPremium
                .shouldBe(visible)
                .shouldHave(text("Premium Service"))
                .shouldHave(text("Unlock Premium"))
                .shouldHave(text("Access premium services by adding a payment method. Your free credits will still be applicable, and you'll enjoy an extra 10% discount once you add your payment details."))
                .shouldHave(text("Note: To ensure security and validate your payment method, a small charge of 20 cents will be applied during the verification process"));
        maybeLaterButton.shouldBe(visible);
        submitPaymentMethodButton.shouldBe(visible);
    }

    public void selectFraudDetectionApp() {
        if (leavePageButton.is(visible)) {
            leavePageButton.click();
        }
        fraudDetectionApp.shouldBe(visible);
        fraudDetectionAppStartButton.shouldBe(visible);
        fraudDetectionAppStartButton.click();
//        appDescriptionBlock.shouldHave(text("Fraud Detection Description"));
    }

    public void findAndClickGeneralFraudAdvisor() {
        loading.shouldBe(disappear);
        generalFraudDetectorHiddenArea.hover();
        letsStartButton.shouldBe(visible).click();
    }

    public void findAndClickStartButtonAtAdvisor(SelenideElement advisor, SelenideElement startButton) {
        loading.shouldBe(disappear);
        sleep(500);
        advisor.shouldBe(visible);
        actions().moveToElement(advisor).perform();
        for (int i = 0; i < 5; i++) {
            if (startButton.is(not(visible))) {
                swiperNextButton.click();
            } else if (startButton.is(visible)) {
                break;
            }
        }
        startButton.shouldBe(visible);
        startButton.click();
    }

    public void startAutomatedTestApp() {
        automatedTest.shouldBe(visible);
        automatedTestHiddenArea.hover();
        editAutomatedTestApp.shouldBe(visible);
        letsStartButton.shouldBe(visible).click();
    }

    public void editAutomatedTestApp() {
        automatedTest.shouldBe(visible);
        automatedTestHiddenArea.hover();
        letsStartButton.shouldBe(visible);
        threeDotsButtonToManageAdvisor.shouldBe(visible).click();

        editAutomatedTestApp.shouldBe(visible).click();
    }

    public void checkDefaultPricingBlock() {
        uploadingPercent.shouldNotBe(visible);
        if (pricingBlock.is(text("$0"))) {
            refresh();
            uploadMonoAudioFileToAnalyze();
        }
        pricingBlock
                .shouldBe(visible)
                .shouldHave(text("Media Length"))
                .shouldHave(text("00:10"))
                .shouldHave(text("Your Price"))
                .shouldHave(text("$1"))
                .shouldHave(text(" /min"))
                .shouldHave(text("Total"))
                .shouldHave(text("$0.17"));
    }

    public void checkChangedPricingBlock() {
        uploadingPercent.shouldNotBe(visible);
        if (pricingBlock.is(text("$1.07"))) {
            refresh();
            uploadClintonFileToAnalyze();
        }
        pricingBlock
                .shouldBe(visible)
                .shouldHave(text("FeelGPT.AI Analysis Price"))
                .shouldHave(text("List Pricing"))
                .shouldHave(text("$6"))
                .shouldHave(text("Your Pricing"))
                .shouldHave(text("$3"))
                .shouldHave(text(" /test"))
                .shouldHave(text("Total"))
                .shouldHave(text("$2.53"));
    }

    public void checkThreeHoursPricingBlock() {
        uploadingPercent.shouldNotBe(visible);
        if (pricingBlock.is(text("00:00"))) {
            refresh();
            uploadThreeHoursAudioFileToAnalyze();
        }
        pricingBlock
                .shouldHave(text("02:59:48"))
                .shouldHave(text("$359.6"));
    }

    public void checkingNoiseCleanCheckbox() {
        fraudDetectionAppEditIcon.shouldBe(visible);
        fraudDetectionAppEditIcon.click();
        if (checkBoxNoiseCleanEditPageEnabled.is(visible)) {
            breadCrumbFeelGpt.shouldBe(visible);
        }
        else {
            checkBoxNoiseCleanEditPageDisabled.click();
            editSaveButton.click();
        }
        breadCrumbFeelGpt.click();
        fraudDetectionAppStartButton.shouldBe(visible);
        fraudDetectionAppStartButton.click();
        checkBoxNoiseCleanBodyPage.shouldBe(visible);
        checkBoxNoiseCleanBodyPage.shouldHave(text("Use noise clean"));
    }

    public void selectSpeechmaticsSttProvider() {
        sttProviderDropDown.click();
        speechmaticsSttProvider.click();
    }

    public void checkFeelGptTranscription() {
        expandFeelGptTranscription.click();
        transcriptionTable.shouldBe(visible);
        transcriptionRiskLine.shouldBe(visible);
        transcriptionLva.shouldBe(visible);
        transcriptionEmotionsTags.shouldBe(visible);
    }

    public void uploadFileFeelGPT(String path) {
        uploadFileInput.uploadFile(new File(path));
        uploadingPercent.shouldNotBe(visible);
        windowWithDownloadedFiles.shouldBe(visible);
        successfullyUploadedFileIcon.shouldBe(visible);
        playUploadedFileIcon.shouldBe(visible);
        deleteUploadedFileIcon.shouldBe(visible);
    }
}
