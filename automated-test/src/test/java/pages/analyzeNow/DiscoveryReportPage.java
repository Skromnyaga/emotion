package pages.analyzeNow;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import java.io.File;
import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.shadowDeepCss;
import static com.codeborne.selenide.Selenide.*;
import static specs.BaseConstant.FilesForAnalysis.CLINTON_MP4;
import static utils.CustomFramework.clickAndClear;

public class DiscoveryReportPage {

    private final SelenideElement pageTitle = $x("//div[@class='breadcrumbs__title']");
    private final SelenideElement analyzeButton = $x("//div[@class='base-btn'][text()='Analyse']");
    private final SelenideElement uploadFileInput = $x("//input[@type='file']");
    private final SelenideElement reportTitleBlock = $(shadowDeepCss(".gsh-container"));
    private final SelenideElement generalSummaryBlock = $(shadowDeepCss(".gs-info-container"));
    private final SelenideElement technicalInformationBlock = $(shadowDeepCss(".ti-container"));
    private final SelenideElement summaryBadges = $x("//div[@class='summary-badges']");
    private final SelenideElement emotionalPlayerBlock = $x("//div[@class='emotion-player-block']");
    private final SelenideElement emotionalPlayerQuestionMark = $x("//div[@class='title-1']//*[name()='svg']");
    private final SelenideElement emotionalPlayerModalWindow = $x("//div[@class='modal-content form']");
    private final SelenideElement closeButton = $x("//div[@class='base-btn base-btn-outline w-100'][text()='Close']");
    private final SelenideElement audioPlayerRow = $(shadowDeepCss(".emotion-player-block .audio-player-row"));
    private final SelenideElement emotionsLine = $(shadowDeepCss("div:nth-child(2) > div:nth-child(1) > div:nth-child(2) > div:nth-child(2) > div:nth-child(1) > canvas:nth-child(1)"));
    private final SelenideElement emotionsTooltipPopup = $(shadowDeepCss("div:nth-child(2) > div:nth-child(1) > div:nth-child(2) > div:nth-child(2) > div:nth-child(1) > div:nth-child(2)"));
    private final SelenideElement stressLine = $(shadowDeepCss("div:nth-child(2) > div:nth-child(2) > div:nth-child(2) > div:nth-child(2) > div:nth-child(1) > canvas:nth-child(1)"));
    private final SelenideElement stressTooltipPopup = $(shadowDeepCss("div > div:nth-child(2) > div.ep-emotion-value-container > div:nth-child(2) > div > div.emotion-line-tooltip"));
    private final SelenideElement energyLine = $(shadowDeepCss("div:nth-child(2) > div:nth-child(3) > div:nth-child(2) > div:nth-child(2) > div:nth-child(1) > canvas:nth-child(1)"));
    private final SelenideElement energyTooltipPopup = $(shadowDeepCss("div:nth-child(2) > div:nth-child(3) > div:nth-child(2) > div:nth-child(2) > div:nth-child(1) > div:nth-child(2)"));
    private final SelenideElement channelZeroSummary = $x("(//nms-dr-channel-summary)[1]");
    private final SelenideElement energyProfileChannelZero = $(shadowDeepCss(".ep-container.nms-dr-energy-profile-0"));
    private final SelenideElement energyProfileStatusChannelZero = $(shadowDeepCss(".profile-text-container.success"));
    private final SelenideElement energyLevelsChannelZero = $(shadowDeepCss(".ep-container.nms-dr-energy-profile-0 .ep-line-container:nth-child(2)"));
    private final SelenideElement extremeEmotionsChannelZero = $(shadowDeepCss(".ep-container.nms-dr-energy-profile-0 .ep-line-container:nth-child(4)"));
    private final SelenideElement fullReportContainer = $x("//div[@class='collapse-container visible']");
    private final SelenideElement channelsRow = $x("//div[@class='collapse-row channel-headers']");
    private final SelenideElement summaryContainer = $x("(//div[@class='collapse-container visible'])[2]");
    private final SelenideElement callPriorityBlockChannelZero = $(shadowDeepCss(".ch-cp-container.nms-dr-channel-call-priority-0"));
    private final SelenideElement callPriorityContentChannelZero = $(shadowDeepCss(".ch-cp-container.nms-dr-channel-call-priority-0 .ch-cp-content:nth-child(2)"));
    private final SelenideElement totalPriorityContainerChannelZero = $(shadowDeepCss(".ch-cp-container.nms-dr-channel-call-priority-0 .ch-cp-content:nth-child(2) .priority-pie-container:nth-child(1)"));
    private final SelenideElement maxPriorityContainerChannelZero = $(shadowDeepCss(".ch-cp-container.nms-dr-channel-call-priority-0 .ch-cp-content:nth-child(2) .priority-pie-container:nth-child(2)"));
    private final SelenideElement finalPriorityContainerChannelZero = $(shadowDeepCss(".ch-cp-container.nms-dr-channel-call-priority-0 .ch-cp-content:nth-child(2) .priority-pie-container:nth-child(3)"));
    private final SelenideElement channelOneSummary = $x("(//nms-dr-channel-summary)[2]");
    private final SelenideElement callPriorityBlockChannelOne = $(shadowDeepCss(".ch-cp-container.nms-dr-channel-call-priority-1"));
    private final SelenideElement callPriorityContentChannelOne = $(shadowDeepCss(".ch-cp-container.nms-dr-channel-call-priority-1 .ch-cp-content:nth-child(2)"));
    private final SelenideElement totalPriorityContainerChannelOne = $(shadowDeepCss(".ch-cp-container.nms-dr-channel-call-priority-1 .ch-cp-content:nth-child(2) .priority-pie-container:nth-child(1)"));
    private final SelenideElement maxPriorityContainerChannelOne = $(shadowDeepCss(".ch-cp-container.nms-dr-channel-call-priority-1 .ch-cp-content:nth-child(2) .priority-pie-container:nth-child(2)"));
    private final SelenideElement finalPriorityContainerChannelOne = $(shadowDeepCss(".ch-cp-container.nms-dr-channel-call-priority-1 .ch-cp-content:nth-child(2) .priority-pie-container:nth-child(3)"));
    private final SelenideElement energyProfileChannelOne = $(shadowDeepCss(".ep-container.nms-dr-energy-profile-1"));
    private final SelenideElement energyProfileStatusChannelOne = $(shadowDeepCss(".profile-text-container.warning"));
    private final SelenideElement energyLevelsChannelOne = $(shadowDeepCss(".ep-container.nms-dr-energy-profile-1 .ep-line-container:nth-child(2)"));
    private final SelenideElement extremeEmotionsChannelOne = $(shadowDeepCss(".ep-container.nms-dr-energy-profile-1 .ep-line-container:nth-child(4)"));
    private final SelenideElement extremeEmotionsValueChannelOne = $(shadowDeepCss(".ep-container.nms-dr-energy-profile-1 .vie-value-container:nth-child(2)"));
    private final SelenideElement stressProfileChannelZero = $(shadowDeepCss(".sp-container.nms-dr-stress-profile-0"));
    private final SelenideElement avgLevelGridChannelZero = $(shadowDeepCss(".sp-container.nms-dr-stress-profile-0 .css-grid"));
    private final SelenideElement extremeStressCounterChannelZero = $(shadowDeepCss(".sp-container.nms-dr-stress-profile-0 .sp-info-item-container.extreme"));
    private final SelenideElement stressProfileChannelOne = $(shadowDeepCss(".sp-container.nms-dr-stress-profile-1"));
    private final SelenideElement avgLevelGridChannelOne = $(shadowDeepCss(".sp-container.nms-dr-stress-profile-1 .css-grid"));
    private final SelenideElement extremeStressCounterChannelOne = $(shadowDeepCss(".sp-container.nms-dr-stress-profile-1 .sp-info-item-container.extreme"));
    private final SelenideElement moodProfileChannelZero = $(shadowDeepCss(".mp-container.nms-dr-mood-profile-0"));
    private final SelenideElement moodChartJoyChannelZero = $(shadowDeepCss(".mp-container.nms-dr-mood-profile-0 .mp-pie-item"));
    private final SelenideElement moodChartSadnessChannelZero = $(shadowDeepCss(".mp-container.nms-dr-mood-profile-0 div:nth-child(2) > div:nth-child(1) > div:nth-child(1) > div:nth-child(2) > div:nth-child(1)"));
    private final SelenideElement moodChartAggressionChannelZero = $(shadowDeepCss("div:nth-child(2) > div:nth-child(2) > div:nth-child(1) > div:nth-child(1) > div:nth-child(3) > div:nth-child(1) > div:nth-child(2) > div:nth-child(2) > div:nth-child(1)"));
    private final SelenideElement moodChartsDescriptionChannelZero = $(shadowDeepCss(".mp-container.nms-dr-mood-profile-0 .mp-pie-item-description"));
    private final SelenideElement moodEmotionPercentageChannelZero = $(shadowDeepCss(".mp-container.nms-dr-mood-profile-0 .ld-container"));
    private final SelenideElement moodProfileChannelOne = $(shadowDeepCss(".mp-container.nms-dr-mood-profile-1"));
    private final SelenideElement moodChartsJoyChannelOne = $(shadowDeepCss(".mp-container.nms-dr-mood-profile-1 .mp-pie-item"));
    private final SelenideElement moodChartSadnessChannelOne = $(shadowDeepCss(".mp-container.nms-dr-mood-profile-1 div:nth-child(2) > div:nth-child(1) > div:nth-child(1) > div:nth-child(2) > div:nth-child(1)"));
    private final SelenideElement moodChartAggressionChannelOne = $(shadowDeepCss("div:nth-child(2) > div:nth-child(2) > div:nth-child(1) > div:nth-child(1) > div:nth-child(3) > div:nth-child(1) > div:nth-child(2) > div:nth-child(2) > div:nth-child(1)"));
    private final SelenideElement moodChartsDescriptionChannelOne = $(shadowDeepCss(".mp-container.nms-dr-mood-profile-1 .mp-pie-item-description"));
    private final SelenideElement moodEmotionPercentageChannelOne = $(shadowDeepCss(".mp-container.nms-dr-mood-profile-1 .ld-container"));
    private final SelenideElement behaviorProfileChannelZero = $(shadowDeepCss(".bp-container.nms-dr-behavioral-profile-0"));
    private final SelenideElement behaviorProfileStatus = $(shadowDeepCss(".bp-container.nms-dr-behavioral-profile-0 .profile-text-container.success"));
    private final SelenideElement hesitationChartChannelZero = $(shadowDeepCss(".bp-container.nms-dr-behavioral-profile-0 .bp-content > div:nth-child(1)"));
    private final SelenideElement concentrationChartChannelZero = $(shadowDeepCss(".bp-container.nms-dr-behavioral-profile-0 .bp-content > div:nth-child(2)"));
    private final SelenideElement anticipationChartChannelZero = $(shadowDeepCss(".bp-container.nms-dr-behavioral-profile-0 .bp-content > div:nth-child(3)"));
    private final SelenideElement behaviorProfilePercentageChannelZero = $(shadowDeepCss(".bp-container.nms-dr-behavioral-profile-0 .ld-container"));
    private final SelenideElement behaviorProfileChannelOne = $(shadowDeepCss(".bp-container.nms-dr-behavioral-profile-1"));
    private final SelenideElement hesitationChartChannelOne = $(shadowDeepCss(".bp-container.nms-dr-behavioral-profile-1 .bp-content > div:nth-child(1)"));
    private final SelenideElement concentrationChartChannelOne = $(shadowDeepCss(".bp-container.nms-dr-behavioral-profile-1 .bp-content > div:nth-child(2)"));
    private final SelenideElement anticipationChartChannelOne = $(shadowDeepCss(".bp-container.nms-dr-behavioral-profile-1 .bp-content > div:nth-child(3)"));
    private final SelenideElement behaviorProfilePercentageChannelOne = $(shadowDeepCss(".bp-container.nms-dr-behavioral-profile-1 .ld-container"));
    private final SelenideElement emotionProfileChannelZero = $(shadowDeepCss(".emp-container.nms-dr-emotional-profile-0"));
    private final SelenideElement emotionProfileStatusChannelZero = $(shadowDeepCss(".emp-container.nms-dr-emotional-profile-0 .profile-text-container.success"));
    private final SelenideElement excitementLineChannelZero = $(shadowDeepCss("div > div.emp-inner-container > div.emp-ratio-container > div.emp-ratios > div:nth-child(1)"));
    private final SelenideElement arousalLineChannelZero = $(shadowDeepCss("div > div.emp-inner-container > div.emp-ratio-container > div.emp-ratios > div:nth-child(2)"));
    private final SelenideElement uneasinessLineChannelZero = $(shadowDeepCss("div > div.emp-inner-container > div.emp-ratio-container > div.emp-ratios > div:nth-child(3)"));
    private final SelenideElement emotionProfilePercentageChannelZero = $(shadowDeepCss(".emp-container.nms-dr-emotional-profile-0 .ld-container"));
    private final SelenideElement emotionProfileChannelOne = $(shadowDeepCss(".emp-container.nms-dr-emotional-profile-1"));
    private final SelenideElement emotionProfileStatusChannelOne = $(shadowDeepCss(".emp-container.nms-dr-emotional-profile-1 .profile-text-container.success"));
    private final SelenideElement excitementLineChannelOne = $(shadowDeepCss("div > div.emp-inner-container > div.emp-ratio-container > div.emp-ratios > div:nth-child(1)"));
    private final SelenideElement arousalLineChannelOne = $(shadowDeepCss("div > div.emp-inner-container > div.emp-ratio-container > div.emp-ratios > div:nth-child(2)"));
    private final SelenideElement uneasinessLineChannelOne = $(shadowDeepCss("div > div.emp-inner-container > div.emp-ratio-container > div.emp-ratios > div:nth-child(3)"));
    private final SelenideElement emotionProfilePercentageChannelOne = $(shadowDeepCss(".emp-container.nms-dr-emotional-profile-1 .ld-container"));
    private final SelenideElement logicalProfileChannelZero = $(shadowDeepCss(".lp-container.nms-dr-logical-profile-0"));
    private final SelenideElement logicalProfileStatusChannelZero = $(shadowDeepCss(".lp-container.nms-dr-logical-profile-0 .profile-text-container.success"));
    private final SelenideElement uncertaintyGraphChannelZero = $(shadowDeepCss(".lp-container.nms-dr-logical-profile-0 .lp-pie-item:nth-child(1)"));
    private final SelenideElement imaginationGraphChannelZero = $(shadowDeepCss(".lp-container.nms-dr-logical-profile-0 .lp-pie-item:nth-child(2)"));
    private final SelenideElement mentalEffortGraphChannelZero = $(shadowDeepCss(".lp-container.nms-dr-logical-profile-0 .lp-pie-item:nth-child(3)"));
    private final SelenideElement mentalEffortEfficiencyChannelZero = $(shadowDeepCss(".lp-container.nms-dr-logical-profile-0 .lp-mee-container"));
    private final SelenideElement mentalEffortEfficiencyChartChannelZero = $(shadowDeepCss(".lp-container.nms-dr-logical-profile-0 .mee-pie-container"));
    private final SelenideElement mentalEffortEfficiencySummaryChannelZero = $(shadowDeepCss(".lp-container.nms-dr-logical-profile-0 .lp-mee-summary-container"));
    private final SelenideElement logicalProfilePercentageChannelZero = $(shadowDeepCss(".lp-container.nms-dr-logical-profile-0 .ld-container"));
    private final SelenideElement logicalProfileChannelOne = $(shadowDeepCss(".lp-container.nms-dr-logical-profile-1"));
    private final SelenideElement logicalProfileStatusChannelOne = $(shadowDeepCss(".lp-container.nms-dr-logical-profile-1 .profile-text-container.success"));
    private final SelenideElement uncertaintyGraphChannelOne = $(shadowDeepCss(".lp-container.nms-dr-logical-profile-1 .lp-pie-item:nth-child(1)"));
    private final SelenideElement imaginationGraphChannelOne = $(shadowDeepCss(".lp-container.nms-dr-logical-profile-1 .lp-pie-item:nth-child(2)"));
    private final SelenideElement mentalEffortGraphChannelOne = $(shadowDeepCss(".lp-container.nms-dr-logical-profile-1 .lp-pie-item:nth-child(3)"));
    private final SelenideElement mentalEffortEfficiencyChannelOne = $(shadowDeepCss(".lp-container.nms-dr-logical-profile-1 .lp-mee-container"));
    private final SelenideElement mentalEffortEfficiencyChartChannelOne = $(shadowDeepCss(".lp-container.nms-dr-logical-profile-1 .mee-pie-container"));
    private final SelenideElement mentalEffortEfficiencySummaryChannelOne = $(shadowDeepCss(".lp-container.nms-dr-logical-profile-1 .lp-mee-summary-container"));
    private final SelenideElement logicalProfilePercentageChannelOne = $(shadowDeepCss(".lp-container.nms-dr-logical-profile-1 .ld-container"));
    private final SelenideElement atmosphereChannelZero = $(shadowDeepCss(".ap-container.nms-dr-atmosphere-profile-0"));
    private final SelenideElement atmosphereChartChannelZero = $(shadowDeepCss(".ap-container.nms-dr-atmosphere-profile-0 .ap-item:nth-child(1)"));
    private final SelenideElement atmosphereLowPercentageChannelZero = $(shadowDeepCss(".ap-pie-label.ap-pie-low"));
    private final SelenideElement atmosphereNormalPercentageChannelZero = $(shadowDeepCss(".ap-pie-label.ap-pie-normal"));
    private final SelenideElement atmosphereHighPercentageChannelZero = $(shadowDeepCss(".ap-pie-label.ap-pie-high"));
    private final SelenideElement atmosphereGraphicChannelZero = $(shadowDeepCss(".ap-container.nms-dr-atmosphere-profile-0 .chart:nth-child(2)"));
    private final SelenideElement discomfortGraphicChartChannelZero = $(shadowDeepCss(".ap-container.nms-dr-atmosphere-profile-0 .ap-item:nth-child(3)"));
    private final SelenideElement atmospherePercentageChannelZero = $(shadowDeepCss(".ap-container.nms-dr-atmosphere-profile-0 .ld-container"));
    private final SelenideElement atmosphereChannelOne = $(shadowDeepCss(".ap-container.nms-dr-atmosphere-profile-1"));
    private final SelenideElement atmosphereChartChannelOne = $(shadowDeepCss(".ap-container.nms-dr-atmosphere-profile-1 .ap-item:nth-child(1)"));
    private final SelenideElement atmosphereLowPercentageChannelOne = $(shadowDeepCss(".ap-container.nms-dr-atmosphere-profile-1 .ap-pie-label.ap-pie-low"));
    private final SelenideElement atmosphereNormalPercentageChannelOne = $(shadowDeepCss(".ap-container.nms-dr-atmosphere-profile-1 .ap-pie-label.ap-pie-normal"));
    private final SelenideElement atmosphereHighPercentageChannelOne = $(shadowDeepCss(".ap-container.nms-dr-atmosphere-profile-1 .ap-pie-label.ap-pie-high"));
    private final SelenideElement atmosphereGraphicChannelOne = $(shadowDeepCss(".ap-container.nms-dr-atmosphere-profile-1 .chart:nth-child(2)"));
    private final SelenideElement discomfortGraphicChartChannelOne = $(shadowDeepCss(".ap-container.nms-dr-atmosphere-profile-1 .ap-item:nth-child(3)"));
    private final SelenideElement atmospherePercentageChannelOne = $(shadowDeepCss(".ap-container.nms-dr-atmosphere-profile-1 .ld-container"));
    private final SelenideElement callTagsContainer = $x("//div[text()='CallTags']/../../..//div[@class='emotion-player-block']");
    private final SelenideElement callCenterActivity = $x("//div[@data-test-id='a1984a60-8db8-4ff5-8a15-1268c375ca2d']");
    private final SelenideElement callCenterStandardLetsGoButton = $x("//div[@data-test-id='a1984a60-8db8-4ff5-8a15-1268c375ca2d']//div[@class='base-btn base-btn-outline']");
    private final SelenideElement backButton = $x("//div[@class='base-btn base-btn-outline']");

    private final SelenideElement reportDescription = $x("//div[@class='an__description__text']");
    private final SelenideElement reportGuidelines = $x("//div[@class='an__guidelines']");
    private final SelenideElement pdfReportDownloadButton = $("svg[data-name='pdf.svg']");
    private final SelenideElement jsonReportDownloadButton = $("svg[data-name='json-file.svg']");
    private final SelenideElement testActivityChooseButton = $x("//div[@data-test-id='d4ad6716-b4c7-458f-ad4f-c535715d0e83']//div[@class='base-btn base-btn-outline']");
    private final SelenideElement testActivity = $x("//div[@data-test-id='d4ad6716-b4c7-458f-ad4f-c535715d0e83']");
    private final SelenideElement callCenterRiskAssessment = $x("//div[@data-test-id='3012c81d-d70e-48b1-aaef-d3b1e04b92d6']");
    private final SelenideElement callCenterRiskAssessmentChooseButton = $x("//div[@data-test-id='3012c81d-d70e-48b1-aaef-d3b1e04b92d6']//div[@class='base-btn base-btn-outline']");
    private final SelenideElement addTopicButton = $x("//div[@class='add-topic']//*[name()='svg']");
    private final SelenideElement topicNameInput = $x("//input[@type='text']");
    private final SelenideElement editIconQuestion = $x("//div[@class='report-question__line1__icon']//*[name()='svg']");
    private final SelenideElement questionNameInput = $x("//div[@class='report-question__line1__name']//input[@type='text']");
    private final SelenideElement topicFileName = $x("//div[@class='report-question__line2__name']");
    private final SelenideElement fileUploadPercentage = $x("//div[@class='percent']");
    private final SelenideElement interviewTopicsTitle = $x("//div[text()='Interview Topics']");
    private final SelenideElement interviewTopicsExpandArrow = $x("//div[text()='Interview Topics']//*[name()='svg']");
    private final SelenideElement emotionsStateAndRiskContainer = $(shadowDeepCss(".th-body"));
    private final SelenideElement topicCollapseContainer = $(shadowDeepCss("nms-dr-topic-list[main-risk-field='riskObjective']"));
    private final SelenideElement expandInterviewTopic = $(shadowDeepCss("div[class='collapse-container'] .collapse-arrow")); //collapse-container.expanded .collapse-container .collapse-arrow
    private final SelenideElement interviewTopicBlock = $(shadowDeepCss(".ttl-container .collapse-container .expanded"));
    private final SelenideElement topicPlayerIcon = $(shadowDeepCss(".qh-player"));
    private final SelenideElement riskAnalysisBlock = $(shadowDeepCss(".qr-container"));
    private final SelenideElement riskScoreSegmentsChart = $(shadowDeepCss(".line-question:nth-child(2)"));
    private final SelenideElement strengthChallengesBlock = $(shadowDeepCss(".qsw-container"));
    private final SelenideElement emotionsCharts = $(shadowDeepCss(".qq-body-row"));
    private final SelenideElement raTranscriptionBlock = $(shadowDeepCss(".qt-container"));
    private final SelenideElement raRiskHeaderBlock = $x("//div[@class='risk-header']");
    private final SelenideElement profilesBlock = $x("//div[text()='Profiles']/..");
    private final SelenideElement expandProfilesIcon = $x("//div[@class='collapse-header'][normalize-space()='Profiles']//*[name()='svg']");
    private final SelenideElement raStressProfile = $(shadowDeepCss(".sp-container"));
    private final SelenideElement raStressStatus = $(shadowDeepCss(".sp-container .profile-header-text"));
    private final SelenideElement raClStressScoreBlock = $(shadowDeepCss(".sp-info-item-container:nth-child(1)"));
    private final SelenideElement raStressAvgLevelBlock = $(shadowDeepCss(".sp-info-item-container:nth-child(2)"));
    private final SelenideElement raStressAvgLevelChart = $(shadowDeepCss(".css-separation"));
    private final SelenideElement raStressGrid = $(shadowDeepCss(".css-grid"));
    private final SelenideElement raExtremeStressCountersBlock = $(shadowDeepCss(".sp-info-item-container.extreme"));
    private final SelenideElement raMoodProfile = $(shadowDeepCss(".mp-container"));
    private final SelenideElement raMoodProfileStatus = $(shadowDeepCss(".mp-container .profile-header-text"));
    private final SelenideElement raMoodProfileChartContainer = $(shadowDeepCss(".mp-pie-display-container"));
    private final SelenideElement raJoyMoodChart = $(shadowDeepCss(".mp-pie-item:nth-child(1)"));
    private final SelenideElement raSadnessMoodChart = $(shadowDeepCss("div:nth-child(2) > div:nth-child(2) > div:nth-child(1) > div:nth-child(1) > div:nth-child(2) > div:nth-child(1) > div:nth-child(1)"));
    private final SelenideElement raAggressionMoodChart = $(shadowDeepCss("div:nth-child(2) > div:nth-child(2) > div:nth-child(1) > div:nth-child(1) > div:nth-child(2) > div:nth-child(2) > div:nth-child(1)"));
    private final SelenideElement raBehaviorProfile = $(shadowDeepCss(".bp-container"));
    private final SelenideElement raBehaviorProfileStatus = $(shadowDeepCss(".bp-container .profile-header-text"));
    private final SelenideElement raHesitationChart = $(shadowDeepCss(".bp-content > div:nth-child(1)"));
    private final SelenideElement raConcentrationChart = $(shadowDeepCss(".bp-content > div:nth-child(2)"));
    private final SelenideElement raAnticipationChart = $(shadowDeepCss(".bp-content > div:nth-child(3)"));
    private final SelenideElement discoveryReportTermsOfUseCheckbox = $x("//span[contains(text(),'I agree to the General')]");
    private final SelenideElement editCallCenter = $x("//div[@data-test-id='a1984a60-8db8-4ff5-8a15-1268c375ca2d']//*[name()='svg']");
    private final SelenideElement checkBoxNoiseCleanBodyPage = $x("//span[text()='Use Noise Clean']/../..//label");
    private final SelenideElement editSaveButton = $x("/html//div[@id='page_data']/div//div[@class='base-btn']");
    private final SelenideElement breadCrumbDiscoveryReport = $x("(//div[@class='breadcrumbs__item'])[2]");
    private final SelenideElement checkBoxNoiseCleanEditPageDisabled = $x("//span[text()='Use NoiseClean']//..//span[@class='base-checkbox-checkmark base-checkbox-checkmark-mr']");
    private final SelenideElement checkBoxNoiseCleanEditPageEnabled = $x("//span[text()='Use NoiseClean']//..//span[@class='base-checkbox-checkmark base-checkbox-checkmark-mr base-checkbox-checkmark-checked']");
    private final SelenideElement premiumModalWindow = $x("//div[@class='modal-content form unlock-premium-modal']");
    private final SelenideElement maybeLaterButton = $x("//div[@class='base-btn base-btn-outline mr-2 w-100']");
    private final SelenideElement submitPaymentMethodButton = $x("//div[@class='base-btn w-100']");
    private final SelenideElement footerOfCallCenterCard = $x("//div[@data-test-id='a1984a60-8db8-4ff5-8a15-1268c375ca2d']//div[@class='an__footer__hidden']");
private final SelenideElement footerOfRiskAssessmentCard = $x("//div[@data-test-id='3012c81d-d70e-48b1-aaef-d3b1e04b92d6']//div[@class='an__footer__hidden']");

    ElementsCollection summaryBadgesIcons = $$(shadowDeepCss(".gsb-icon"));
    ElementsCollection summaryBadgesIconsVisible = summaryBadgesIcons.filter(visible);


    public void checkingNoiseCleanCheckbox() {
        editCallCenter.shouldBe(visible);
        editCallCenter.click();
        if (checkBoxNoiseCleanEditPageEnabled.is(visible)) {
            breadCrumbDiscoveryReport.shouldBe(visible);
        } else {
            checkBoxNoiseCleanEditPageDisabled.click();
            editSaveButton.click();
        }
        breadCrumbDiscoveryReport.click();
        callCenterStandardLetsGoButton.shouldBe(visible);
        callCenterStandardLetsGoButton.click();
        checkBoxNoiseCleanBodyPage.shouldBe(visible);
        checkBoxNoiseCleanBodyPage.shouldHave(text("Use Noise Clean"));
        breadCrumbDiscoveryReport.click();
        editCallCenter.shouldBe(visible);
        editCallCenter.click();
        checkBoxNoiseCleanEditPageEnabled.click();
        editSaveButton.click();
    }

    public void selectCallCenterStandard() {
        callCenterActivity
                .shouldBe(visible)
                .shouldHave(text("Call Center Standard"));
        callCenterStandardLetsGoButton.shouldBe(visible).click();
    }

    public void checkCallCenterStandardReportIsOpened() {
        pageTitle
                .shouldBe(visible)
                .shouldHave(text("Call Center Standard"));
        reportDescription
                .shouldBe(visible)
                .shouldHave(text("This report offers a graphical representation of the basic call center application output data. The data including call summaries, per channel insights and basic emotional profiles."))
                .shouldHave(text("Typical use-cases include support & services call centers, call center quality assurance, and agent well-being and performance insights"))
                .shouldHave(text("Use this report to inspire your own data visualization concepts"));
        reportGuidelines
                .shouldBe(visible)
                .shouldHave(text("Ensure that the files you upload are in one of the following formats: MP3, MP4, AVI, or WAV"))
                .shouldHave(text("Keep in mind that the maximum file size for analysis is 100MB"))
                .shouldHave(text("To obtain the most accurate analysis results, it's important to minimize background noise as much as possible."))
                .shouldHave(text("Excessive background noise can affect the accuracy of the results"))
                .shouldHave(text("To ensure an accurate analysis of both speakers in the call, please ensure that the audio file is a stereo file, with the voice of each speaker captured on their own channel."))
                .shouldHave(text("If you do not have this resource, please enable 'Speech-to-Text'."));
    }

    public void analyzingFile() {
        discoveryReportTermsOfUseCheckbox.click();
        analyzeButton.shouldBe(visible);
        analyzeButton.click();
    }

    public void checkingReportTitleBlock() {
        reportTitleBlock.shouldBe(visible);
        if (reportTitleBlock.is(text("Call Center Standard Report (CAL)"))) {
            reportTitleBlock.shouldBe(visible);
        } else if (reportTitleBlock.is(text("Call Center Risk Assessment (CCC)"))) {
            reportTitleBlock.shouldBe(visible);
        }
        reportTitleBlock
                .shouldHave(text("japan.wav"))
                .shouldHave(text("Recording Duration"))
                .shouldHave(text("05:20"));
    }

    public void checkingGeneralSummaryBlock() {
        generalSummaryBlock
                .shouldBe(visible)
                .shouldHave(text("General Summary"))
                .shouldHave(text("Call Type"))
                .shouldHave(text("Priority"))
                .shouldHave(text("Recommendation"));
    }

    public void checkingTechnicalInformationBlock() {
        technicalInformationBlock
                .shouldBe(visible)
                .shouldHave(text("Technical Information:"))
                .shouldHave(text("SDK Version:"))
                .shouldHave(text("Background Channel 0:"))
                .shouldHave(text("Background Channel 1:"))
                .shouldHave(text("Background Level Param:"))
                .shouldHave(text("Segment Count:"));
    }

    public void checkingSummaryBadges() {
        summaryBadges.shouldBe(visible);
        summaryBadgesIconsVisible.shouldHave(CollectionCondition.size(summaryBadgesIcons.size()));
    }

    public void checkingEmotionalPlayerBlock() {
        emotionalPlayerBlock.scrollIntoView(true);
        emotionalPlayerBlock
                .shouldBe(visible)
                .shouldHave(text("Emotion Player "))
                .shouldHave(text("Emotions"))
                .shouldHave(text("Stress"))
                .shouldHave(text("Energy"));
        audioPlayerRow.shouldBe(visible);
    }

    public void checkingEmotionalPlayerQuestionMark() {
        emotionalPlayerQuestionMark.shouldBe(visible);
        emotionalPlayerQuestionMark.click();
        emotionalPlayerModalWindow
                .shouldBe(visible)
                .shouldHave(text("Emotion Player Information"))
                .shouldHave(text("Emotion Player Information"));
        closeButton.click();
    }

    public void checkingEmotionsLine() {
        actions().moveToElement(emotionsLine).perform();
        emotionsTooltipPopup
                .shouldBe(visible)
                .shouldHave(text("Channel 1:"))
                .shouldHave(text("Sadness:"))
                .shouldHave(text("Joy:"))
                .shouldHave(text("Aggression:"));
    }

    public void checkingStressLine() {
        actions().moveToElement(stressLine).perform();
        stressTooltipPopup
                .shouldBe(visible)
                .shouldHave(text("Channel 1:"))
                .shouldHave(text("Stress:"));
    }

    public void checkingEnergyLine() {
        actions().moveToElement(energyLine).perform();
        energyTooltipPopup
                .shouldBe(visible)
                .shouldHave(text("Channel 1:"))
                .shouldHave(text("Energy:"));
    }

    public void checkingFullReportBlock() {
        fullReportContainer
                .shouldBe(visible)
                .shouldHave(text("Full Report "));
        channelsRow
                .shouldBe(visible)
                .shouldHave(text("Channel 0"))
                .shouldHave(text("Channel 1"));
    }

    public void checkingSummaryContainerChannelZero() {
        summaryContainer
                .shouldBe(visible)
                .shouldHave(text("Summary "));
        channelZeroSummary
                .shouldBe(visible)
                .shouldHave(text("Channel Classification"));
        if (channelZeroSummary.is(text(" Tone Priority High "))) {
            channelZeroSummary.shouldBe(visible);
        } else if (channelZeroSummary.is(text(" Energy Irregularity call "))) {
            channelZeroSummary.shouldBe(visible);
        }
        channelZeroSummary
                .shouldHave(text("Satisfaction Score"))
                .shouldHave(text("Priority Reduction Score"))
                .shouldHave(text("Final 10 Segments Analysis"))
                .shouldBe(visible)
                .shouldHave(text("Segment Count:"))
                .shouldHave(text("Volume Average:"));
        callPriorityBlockChannelZero
                .shouldBe(visible)
                .shouldHave(text("Call Priority"));
        callPriorityContentChannelZero.shouldBe(visible);
        totalPriorityContainerChannelZero
                .shouldBe(visible)
                .shouldHave(text("Tone Priority"));
        maxPriorityContainerChannelZero
                .shouldBe(visible)
                .shouldHave(text("Max Priority"));
        finalPriorityContainerChannelZero
                .shouldBe(visible)
                .shouldHave(text("Final Priority"));
        energyProfileChannelZero
                .shouldBe(visible)
                .shouldHave(text("Energy Profile"));
        energyProfileStatusChannelZero
                .shouldBe(visible)
                .shouldHave(text("Normal"));
        energyLevelsChannelZero
                .shouldBe(visible)
                .shouldHave(text("High"))
                .shouldHave(text("Medium"))
                .shouldHave(text("Low"))
                .shouldHave(text("No Reaction"))
                .shouldHave(text("Indicates energy levels. Higher percentages indicate higher engagement and emotional energy, with exceptionally high levels suggesting joy or aggression."));
        extremeEmotionsChannelZero
                .shouldBe(visible)
                .shouldHave(text("Extreme Emotions"));
    }

    public void checkingSummaryContainerChannelOne() {
        summaryContainer
                .shouldBe(visible)
                .shouldHave(text("Summary "));
        channelOneSummary
                .shouldBe(visible)
                .shouldHave(text("Channel Classification"));
        if (channelOneSummary.is(text(" Tone Priority High "))) {
            channelOneSummary.shouldBe(visible);
        } else if (channelOneSummary.is(text(" Energy Irregularity call "))) {
            channelOneSummary.shouldBe(visible);
        }
        channelOneSummary
                .shouldHave(text("Satisfaction Score"))
                .shouldHave(text("Priority Reduction Score"))
                .shouldHave(text("Final 10 Segments Analysis"));
        if (channelOneSummary.is(text(" Call ended with a negative sentiment "))) {
            channelOneSummary.shouldBe(visible);
        } else if (channelOneSummary.is(text(" Aggressive call "))) {
            channelOneSummary.shouldBe(visible);
        }
        channelOneSummary
                .shouldBe(visible)
                .shouldHave(text("Segment Count:"))
                .shouldHave(text("Volume Average:"));
        callPriorityBlockChannelOne
                .shouldBe(visible)
                .shouldHave(text("Call Priority"));
        callPriorityContentChannelOne.shouldBe(visible);
        totalPriorityContainerChannelOne
                .shouldBe(visible)
                .shouldHave(text("Tone Priority"));
        maxPriorityContainerChannelOne
                .shouldBe(visible)
                .shouldHave(text("Max Priority"));
        finalPriorityContainerChannelOne
                .shouldBe(visible)
                .shouldHave(text("Final Priority"));
        energyProfileChannelOne
                .shouldBe(visible)
                .shouldHave(text("Energy Profile"));
        energyProfileStatusChannelOne
                .shouldBe(visible)
                .shouldHave(text("Above normal"));
        energyLevelsChannelOne
                .shouldBe(visible)
                .shouldHave(text("High"))
                .shouldHave(text("Medium"))
                .shouldHave(text("Low"))
                .shouldHave(text("No Reaction"))
                .shouldHave(text("Indicates energy levels. Higher percentages indicate higher engagement and emotional energy, with exceptionally high levels suggesting joy or aggression."));
        extremeEmotionsChannelOne
                .shouldBe(visible)
                .shouldHave(text("Extreme Emotions"))
                .shouldHave(text("The percentage and segment counter of extreme emotional reactions. Higher values indicate an acute emotional distress."));
        extremeEmotionsValueChannelOne
                .shouldBe(visible);
    }

    public void checkingStressProfilesChannelZero() {
        stressProfileChannelZero
                .shouldBe(visible)
                .shouldHave(text("Stress Profile"))
                .shouldHave(text("Normal stress levels"))
                .shouldHave(text("CLStress Score"))
                .shouldHave(text(" Low "))
                .shouldHave(text("Summarizes general stress level behaviour and indicates the recovery ability from acute stress spikes."))
                .shouldHave(text("Stress"))
                .shouldHave(text(" Avg. level "))
                .shouldHave(text("High"))
                .shouldHave(text("Medium"))
                .shouldHave(text("Low"))
                .shouldHave(text("No Reaction"))
                .shouldHave(text("Indicates how nervous or concerned the speaker is. Note that spikes of stress are common."))
                .shouldHave(text("Extreme Stress Counters"))
                .shouldHave(text("Total Segments 0"))
                .shouldHave(text("Conversation Portions"))
                .shouldHave(text("Extreme stress counters track the number of extreme stress segments and consecutive stress portions detected in the call."));
        avgLevelGridChannelZero.shouldBe(visible);
        extremeStressCounterChannelZero.shouldBe(visible);
    }

    public void checkingStressProfilesChannelOne() {
        stressProfileChannelOne
                .shouldBe(visible)
                .shouldHave(text("Stress Profile"))
                .shouldHave(text("Normal stress levels"))
                .shouldHave(text("CLStress Score"))
                .shouldHave(text(" Low "))
                .shouldHave(text("Summarizes general stress level behaviour and indicates the recovery ability from acute stress spikes."))
                .shouldHave(text("Stress"))
                .shouldHave(text(" Avg. level "))
                .shouldHave(text("High"))
                .shouldHave(text("Medium"))
                .shouldHave(text("Low"))
                .shouldHave(text("No Reaction"))
                .shouldHave(text("Indicates how nervous or concerned the speaker is. Note that spikes of stress are common."))
                .shouldHave(text("Extreme Stress Counters"))
                .shouldHave(text("Total Segments 0")).shouldHave(text("0%"))
                .shouldHave(text("Conversation Portions")).shouldHave(text("0"))
                .shouldHave(text("Extreme stress counters track the number of extreme stress segments and consecutive stress portions detected in the call."));
        avgLevelGridChannelOne.shouldBe(visible);
        extremeStressCounterChannelOne.shouldBe(visible);
    }

    public void checkingMoodProfileChannelZero() {
        moodProfileChannelZero
                .shouldBe(visible)
                .shouldHave(text("Mood Profile"));
        moodChartJoyChannelZero
                .shouldBe(visible)
                .shouldHave(text("Joy"));
        moodChartSadnessChannelZero
                .shouldBe(visible)
                .shouldHave(text("Sadness"));
        moodChartAggressionChannelZero
                .shouldBe(visible)
                .shouldHave(text("Aggression"));
        moodEmotionPercentageChannelZero
                .shouldBe(visible)
                .shouldHave(text("High"))
                .shouldHave(text("Medium"))
                .shouldHave(text("Low"))
                .shouldHave(text("No Reaction"));
        moodChartsDescriptionChannelZero
                .shouldBe(visible)
                .shouldHave(text("Low/Normal"));
    }

    public void checkingMoodProfileChannelOne() {
        moodProfileChannelOne
                .shouldBe(visible)
                .shouldHave(text("Mood Profile"));
        moodChartsJoyChannelOne
                .shouldBe(visible)
                .shouldHave(text("Joy"));
        moodChartSadnessChannelOne
                .shouldBe(visible)
                .shouldHave(text("Sadness"));
        moodChartAggressionChannelOne
                .shouldBe(visible)
                .shouldHave(text("Aggression"));
        moodEmotionPercentageChannelOne
                .shouldBe(visible)
                .shouldHave(text("High"))
                .shouldHave(text("Medium"))
                .shouldHave(text("Low"))
                .shouldHave(text("No Reaction"));
        moodChartsDescriptionChannelOne
                .shouldBe(visible)
                .shouldHave(text("Low/Normal"));
    }

    public void checkingBehaviorProfileChannelZero() {
        behaviorProfileChannelZero
                .shouldBe(visible)
                .shouldHave(text("Behavioral Profile"));
        behaviorProfileStatus
                .shouldBe(visible)
                .shouldHave(text("Highly engaged"));
        hesitationChartChannelZero
                .shouldBe(visible)
                .shouldHave(text("Hesitation"))
                .shouldHave(text("Avg."))
                .shouldHave(text("of 30"))
                .shouldHave(text("Normal"))
                .shouldHave(text("Indicates the speaker's self-control during the conversation. Higher values suggest significant care and hesitation in speech, while low values indicate careless speaking."));
        concentrationChartChannelZero
                .shouldBe(visible)
                .shouldHave(text("Concentration"))
                .shouldHave(text("Avg."))
                .shouldHave(text("of 30"))
                .shouldHave(text("Normal"))
                .shouldHave(text("Indicates how focused and/or emotionally invested in the topic the speaker is."));
        anticipationChartChannelZero
                .shouldBe(visible)
                .shouldHave(text("Anticipation"))
                .shouldHave(text("Avg."))
                .shouldHave(text("of 30"))
                .shouldHave(text("Highly engaged"))
                .shouldHave(text("Indicates the speaker's expectation for the listener's response. It may indicate interest, engagement, or an attempt to elicit a desired response through conscious manipulation."));
        behaviorProfilePercentageChannelZero
                .shouldBe(visible)
                .shouldHave(text("High"))
                .shouldHave(text("Medium"))
                .shouldHave(text("Low"))
                .shouldHave(text("No Reaction"));
    }

    public void checkingBehaviorProfileChannelOne() {
        behaviorProfileChannelOne
                .shouldBe(visible)
                .shouldHave(text("Behavioral Profile"));
        behaviorProfileStatus
                .shouldBe(visible)
                .shouldHave(text("Highly engaged"));
        hesitationChartChannelOne
                .shouldBe(visible)
                .shouldHave(text("Hesitation"))
                .shouldHave(text("Avg."))
                .shouldHave(text("of 30"))
                .shouldHave(text("Normal"))
                .shouldHave(text("Indicates the speaker's self-control during the conversation. Higher values suggest significant care and hesitation in speech, while low values indicate careless speaking."));
        concentrationChartChannelOne
                .shouldBe(visible)
                .shouldHave(text("Concentration"))
                .shouldHave(text("Avg."))
                .shouldHave(text("of 30"))
                .shouldHave(text("Normal"))
                .shouldHave(text("Indicates how focused and/or emotionally invested in the topic the speaker is."));
        anticipationChartChannelOne
                .shouldBe(visible)
                .shouldHave(text("Anticipation"))
                .shouldHave(text("Avg."))
                .shouldHave(text("of 30"))
                .shouldHave(text("Highly engaged"))
                .shouldHave(text("Indicates the speaker's expectation for the listener's response. It may indicate interest, engagement, or an attempt to elicit a desired response through conscious manipulation."));
        behaviorProfilePercentageChannelOne
                .shouldBe(visible)
                .shouldHave(text("High"))
                .shouldHave(text("Medium"))
                .shouldHave(text("Low"))
                .shouldHave(text("No Reaction"));
    }

    public void checkingEmotionProfileChannelZero() {
        emotionProfileChannelZero
                .shouldBe(visible)
                .shouldHave(text("Emotional Profile"));
        emotionProfileStatusChannelZero
                .shouldBe(visible)
                .shouldHave(text("Normal"));
        excitementLineChannelZero
                .shouldBe(visible)
                .shouldNotHave(text("NaN"))
                .shouldHave(text("Indicates percentages of excitement levels detected throughout the recording."));
        arousalLineChannelZero
                .shouldBe(visible)
                .shouldHave(text("Arousal"))
                .shouldHave(text("Indicates percentages of a profound interest in the topic of conversation (positive or negative), or arousal towards the conversation partner."));
        uneasinessLineChannelZero
                .shouldBe(visible)
                .shouldHave(text("Uneasiness"))
                .shouldHave(text("Indicates percentages of uneasiness or embarrassment levels detected in the recording."));
        emotionProfilePercentageChannelZero
                .shouldBe(visible)
                .shouldHave(text("High"))
                .shouldHave(text("Medium"))
                .shouldHave(text("Low"))
                .shouldHave(text("No Reaction"));
    }

    public void checkingEmotionProfileChannelOne() {
        emotionProfileChannelOne
                .shouldBe(visible)
                .shouldHave(text("Emotional Profile"));
        emotionProfileStatusChannelOne
                .shouldBe(visible)
                .shouldHave(text("Highly excited"));
        excitementLineChannelOne
                .shouldBe(visible)
                .shouldHave(text("Excitement"))
                .shouldHave(text("Indicates percentages of excitement levels detected throughout the recording."));
        arousalLineChannelOne
                .shouldBe(visible)
                .shouldHave(text("Arousal"))
                .shouldHave(text("Indicates percentages of a profound interest in the topic of conversation (positive or negative), or arousal towards the conversation partner."));
        uneasinessLineChannelOne
                .shouldBe(visible)
                .shouldHave(text("Uneasiness"))
                .shouldHave(text("Indicates percentages of uneasiness or embarrassment levels detected in the recording."));
        emotionProfilePercentageChannelOne
                .shouldBe(visible)
                .shouldHave(text("High"))
                .shouldHave(text("Medium"))
                .shouldHave(text("Low"))
                .shouldHave(text("No Reaction"));
    }

    public void selectCallCenterRiskAssessment() {
        callCenterRiskAssessment
                .shouldBe(visible)
                .shouldHave(text("Risk Assessment"))
                .shouldHave(text("This report visualizes data from questionnaire-based risk assessments, providing focused risk indications per topic and per question, along with high-resolution emotional profiles."));
        callCenterRiskAssessmentChooseButton.shouldBe(visible).click();
    }

    public void checkRiskAssessmentIsOpened() {
        backButton.shouldBe(visible);
        pageTitle
                .shouldBe(visible)
                .shouldHave(text("Risk Assessment"));
        reportDescription
                .shouldBe(visible)
                .shouldHave(text(" Temp GPTexts Explore the potential of your data with our Discovery Reports. These reports turn JSON responses into clear visualizations, graphs and summaries. Choose your report based on your needs and use-cases. They serve two roles: simplifying data for developers and providing insights foe analysis. "));
        reportGuidelines
                .shouldBe(visible)
                .shouldHave(text("Guidelines"))
                .shouldHave(text("All remaining dockers will cease to perform analysis at midnight tonight"))
                .shouldHave(text("You will not be able to call the Cloud API, or analyze file on the Hub"))
                .shouldHave(text("Your unused credits will be refunded within 14 business days"));
    }



    public void checkingLogicalProfileChannelZero() {
        logicalProfileChannelZero
                .shouldBe(visible)
                .shouldHave(text("Logical Profile"));
        logicalProfileStatusChannelZero
                .shouldBe(visible)
                .shouldNotHave(text("NaN"));
        uncertaintyGraphChannelZero
                .shouldBe(visible)
                .shouldHave(text("Uncertainty"))
                .shouldHave(text("Avg."))
                .shouldHave(text("Indicates the speaker's certainty level. Lower values mean higher confidence, while high values suggest internal conflict and uncertainty."));
        imaginationGraphChannelZero
                .shouldBe(visible)
                .shouldHave(text("Imagination"))
                .shouldHave(text("Avg."))
                .shouldHave(text("Indicates percentages of profound cognitive efforts and potential mental 'visualization' employed by the speaker."));
        mentalEffortGraphChannelZero
                .shouldBe(visible)
                .shouldHave(text("Mental Effort"))
                .shouldHave(text("Avg."))
                .shouldHave(text("The detected percentages of mental effort intensities reflecting the level of intellectual challenge."));
        mentalEffortEfficiencyChannelZero
                .shouldBe(visible)
                .shouldHave(text("Mental Effort Efficiency"))
                .shouldHave(text("Efficiency"))
                .shouldHave(text("Mental Effort"))
                .shouldHave(text("Measures two aspects of the thinking process: the level of mental effort and how efficient the process is. Low mental effort and high efficiency are optimal."));
        mentalEffortEfficiencyChartChannelZero
                .shouldBe(visible);
        mentalEffortEfficiencySummaryChannelZero
                .shouldBe(visible)
                .shouldHave(text("Normal mental effort"))
                .shouldHave(text("Normal efficiency"));
        logicalProfilePercentageChannelZero
                .shouldBe(visible)
                .shouldHave(text("High"))
                .shouldHave(text("Medium"))
                .shouldHave(text("Low"))
                .shouldHave(text("No Reaction"));
    }

    public void checkingLogicalProfileChannelOne() {
        logicalProfileChannelOne
                .shouldBe(visible)
                .shouldHave(text("Logical Profile"));
        logicalProfileStatusChannelOne
                .shouldBe(visible)
                .shouldNotHave(text("NaN"));
        uncertaintyGraphChannelOne
                .shouldBe(visible)
                .shouldHave(text("Uncertainty"))
                .shouldHave(text("Avg."))
                .shouldHave(text("Indicates the speaker's certainty level. Lower values mean higher confidence, while high values suggest internal conflict and uncertainty."));
        imaginationGraphChannelOne
                .shouldBe(visible)
                .shouldHave(text("Imagination"))
                .shouldHave(text("Avg."))
                .shouldHave(text("Indicates percentages of profound cognitive efforts and potential mental 'visualization' employed by the speaker."));
        mentalEffortGraphChannelOne
                .shouldBe(visible)
                .shouldHave(text("Mental Effort"))
                .shouldHave(text("Avg."))
                .shouldHave(text("The detected percentages of mental effort intensities reflecting the level of intellectual challenge."));
        mentalEffortEfficiencyChannelOne
                .shouldBe(visible)
                .shouldHave(text("Mental Effort Efficiency"))
                .shouldHave(text("Efficiency"))
                .shouldHave(text("Mental Effort"))
                .shouldHave(text("Measures two aspects of the thinking process: the level of mental effort and how efficient the process is. Low mental effort and high efficiency are optimal."));
        mentalEffortEfficiencyChartChannelOne
                .shouldBe(visible);
        mentalEffortEfficiencySummaryChannelOne
                .shouldBe(visible)
                .shouldHave(text("Normal mental effort"))
                .shouldHave(text("Low efficiency"));
        logicalProfilePercentageChannelOne
                .shouldBe(visible)
                .shouldHave(text("High"))
                .shouldHave(text("Medium"))
                .shouldHave(text("Low"))
                .shouldHave(text("No Reaction"));
    }

    public void checkingAtmosphereChannelZero() {
        atmosphereChannelZero.shouldBe(visible);
        atmosphereChartChannelZero
                .shouldBe(visible)
                .shouldHave(text("Atmosphere"))
                .shouldHave(text("Indicates the overall positive/negative mood tendency. A high percentage of low atmosphere suggests potential problems."));
        atmosphereLowPercentageChannelZero
                .shouldBe(visible)
                .shouldHave(text("Low"));
        atmosphereNormalPercentageChannelZero
                .shouldBe(visible)
                .shouldHave(text("Normal"));
        atmosphereHighPercentageChannelZero
                .shouldBe(visible)
                .shouldHave(text("High"));
        atmosphereGraphicChannelZero
                .shouldBe(visible);
        discomfortGraphicChartChannelZero
                .shouldBe(visible)
                .shouldHave(text("Indicates the speaker's level of discomfort and potential disappointment at the beginning of the call compared to the end."));
        atmospherePercentageChannelZero
                .shouldBe(visible)
                .shouldHave(text("High"))
                .shouldHave(text("Normal"))
                .shouldHave(text("Low"));
    }

    public void checkingAtmosphereChannelOne() {
        atmosphereChannelOne.shouldBe(visible);
        atmosphereChartChannelOne
                .shouldBe(visible)
                .shouldHave(text("Atmosphere"))
                .shouldHave(text("Indicates the overall positive/negative mood tendency. A high percentage of low atmosphere suggests potential problems."));
        atmosphereLowPercentageChannelOne
                .shouldBe(visible)
                .shouldHave(text("Low"));
        atmosphereNormalPercentageChannelOne
                .shouldBe(visible)
                .shouldHave(text("Normal"));
        atmosphereHighPercentageChannelOne
                .shouldBe(visible)
                .shouldHave(text("High"));
        atmosphereGraphicChannelOne
                .shouldBe(visible);
        discomfortGraphicChartChannelOne
                .shouldBe(visible)
                .shouldHave(text("Indicates the speaker's level of discomfort and potential disappointment at the beginning of the call compared to the end."));
        atmospherePercentageChannelOne
                .shouldBe(visible)
                .shouldHave(text("High"))
                .shouldHave(text("Normal"))
                .shouldHave(text("Low"));
    }

    ElementsCollection callTags = $$(shadowDeepCss(".call-tags-container:nth-child(2) .call-tag"));
    ElementsCollection callTagsIsVisible = callTags.filter(visible);

    public void checkingCallTags() {
        callTagsContainer
                .shouldBe(visible)
                .shouldHave(text("CallTags "));
        callTagsIsVisible.shouldHave(CollectionCondition.size(callTags.size()));
    }

    public void checkReportDownloadButton() {
        pdfReportDownloadButton.shouldBe(visible);
        jsonReportDownloadButton.shouldBe(visible);
    }

    public void selectTestActivity() {
        testActivity
                .shouldBe(visible)
                .shouldHave(text("Test_Activity"))
                .shouldHave(text("Test"));
        testActivityChooseButton.shouldBe(visible).click();
    }
    private final SelenideElement speechToTextSwitchButton = $x("//div[text()='Use Speech to text ']/..//div[@class='toggle-container']");
    public void addTopic() {
        addTopicButton.shouldBe(visible);
        addTopicButton.click();
    }

    public void editTopicName(String topicTitle) {
        clickAndClear(topicNameInput);
        topicNameInput.sendKeys(topicTitle);
    }

    public void addFileToTopic() {
        uploadFileInput.uploadFile(new File(CLINTON_MP4));
        topicFileName
                .shouldBe(visible)
                .shouldHave(text("Clinton_denial.mp4"));
        fileUploadPercentage.shouldNotBe(visible);
    }

    public void editQuestionName(String questionText) {
        editIconQuestion.shouldBe(visible);
        editIconQuestion.click();
        clickAndClear(questionNameInput);
        questionNameInput.sendKeys(questionText);
    }

    public void analyseTopics() {
        discoveryReportTermsOfUseCheckbox.click();
        speechToTextSwitchButton.click();
        analyzeButton.shouldBe(visible);
        analyzeButton.click();
    }

    public void checkQuestionnaireTopics() {
        interviewTopicsTitle
                .shouldBe(visible)
                .shouldHave(text("Interview Topics"));
        interviewTopicsExpandArrow.click();
        topicCollapseContainer
                .shouldBe(visible)
                .shouldHave(text("Topic Name"))
                .shouldHave(text("New Test"));
        emotionsStateAndRiskContainer.shouldBe(visible);
        expandInterviewTopic.click();
        interviewTopicBlock
                .shouldBe(visible)
                .shouldHave(text("New Test Question Text"));
        topicPlayerIcon.shouldBe(visible);
        riskAnalysisBlock
                .shouldBe(visible)
                .shouldHave(text("Risk Analysis"))
                .shouldHave(text("Sense of Risk"))
                .shouldHave(text("Inner Conflict"))
                .shouldHave(text("Stress Level"));
        riskScoreSegmentsChart
                .shouldBe(visible)
                .shouldHave(text("Risk Score"));
        strengthChallengesBlock
                .shouldBe(visible)
                .shouldHave(text("Strength / Challenges"))
                .shouldHave(text("Strength"))
                .shouldHave(text("Confidence"))
                .shouldHave(text("Hesitation"))
                .shouldHave(text("Excitement"))
                .shouldHave(text("Energy"))
                .shouldHave(text("Stress"));
        emotionsCharts
                .shouldBe(visible)
                .shouldHave(text("Authentic Motivation"))
                .shouldHave(text("Social Conformity"))
                .shouldHave(text("Cautious Communication"))
                .shouldHave(text("Open Expression"))
                .shouldHave(text("Emotion driven"))
                .shouldHave(text("Logic driven"))
                .shouldHave(text("Key Emotions"))
                .shouldHave(text("Sadness"))
                .shouldHave(text("Aggression"))
                .shouldHave(text("Joy"));
        raTranscriptionBlock
                .shouldBe(visible)
                .shouldHave(text("Transcription"))
                .shouldHave(text("but i wanna say one thing"));
    }

    public void expandProfilesContainer() {
        profilesBlock
                .shouldBe(visible)
                .shouldHave(text("Profiles"));
        expandProfilesIcon.shouldBe(visible);
        expandProfilesIcon.click();
        sleep(4000);
    }

    public void checkRaStressProfile() {
        raStressProfile
                .shouldBe(visible)
                .shouldHave(text("Stress Profile"));
        raStressStatus
                .shouldBe(visible)
                .shouldHave(text("Normal stress levels"));
        raClStressScoreBlock
                .shouldBe(visible)
                .shouldHave(text("CLStress Score"))
                .shouldHave(text("Low"))
                .shouldHave(text("High"))
                .shouldHave(text("Summarizes general stress level behaviour and indicates the recovery ability from acute stress spikes."));
        raStressAvgLevelBlock
                .shouldBe(visible)
                .shouldHave(text("Stress"))
                .shouldHave(text(" Avg. level "))
                .shouldHave(text("Indicates how nervous or concerned the speaker is. Note that spikes of stress are common."));
        raStressAvgLevelChart
                .shouldBe(visible)
                .shouldHave(text("High"))
                .shouldHave(text("Medium"))
                .shouldHave(text("Low"))
                .shouldHave(text("No Reaction"));
        raStressGrid.shouldBe(visible);
        raExtremeStressCountersBlock
                .shouldBe(visible)
                .shouldHave(text("Extreme Stress Counters"))
                .shouldHave(text("Conversation Portions"))
                .shouldHave(text("Extreme stress counters track the number of extreme stress segments and consecutive stress portions detected in the call."));
    }

    public void checkRaMoodProfile() {
        raMoodProfile
                .shouldBe(visible)
                .shouldHave(text("Mood Profile"))
                .shouldHave(text("High"))
                .shouldHave(text("Medium"))
                .shouldHave(text("Low"))
                .shouldHave(text("No Reaction"));
        raMoodProfileStatus
                .shouldBe(visible);
        if (raMoodProfileStatus.is(text("Neutral"))) {
            raMoodProfileStatus.shouldBe(visible);
        } else raMoodProfileStatus.shouldHave(text("Assertive"));
        raMoodProfileChartContainer.shouldBe(visible);
        raJoyMoodChart
                .shouldBe(visible)
                .shouldHave(text("Joy"));
        raSadnessMoodChart.isDisplayed();
        raAggressionMoodChart.isDisplayed();
    }

    public void checkRaBehavioralProfile() {
        raBehaviorProfile
                .shouldBe(visible)
                .shouldHave(text("Behavioral Profile"))
                .shouldHave(text("High"))
                .shouldHave(text("Medium"))
                .shouldHave(text("Low"))
                .shouldHave(text("No Reaction"));
        raBehaviorProfileStatus
                .shouldBe(visible)
                .shouldHave(text("Unfocused"));
        raHesitationChart
                .shouldBe(visible)
                .shouldHave(text("Hesitation"))
                .shouldHave(text("Avg."))
                .shouldHave(text("of 30"))
                .shouldHave(text("Normal"))
                .shouldHave(text("Indicates the speaker's self-control during the conversation. Higher values suggest significant care and hesitation in speech, while low values indicate careless speaking."));
        raConcentrationChart
                .shouldBe(visible)
                .shouldHave(text("Concentration"))
                .shouldHave(text("Avg."))
                .shouldHave(text("of 30"))
                .shouldHave(text("Unfocused"))
                .shouldHave(text("Indicates how focused and/or emotionally invested in the topic the speaker is."));
        raAnticipationChart
                .shouldBe(visible)
                .shouldHave(text("Anticipation"))
                .shouldHave(text("Avg."))
                .shouldHave(text("of 30"))
                .shouldHave(text("Normal"))
                .shouldHave(text("Indicates the speaker's expectation for the listener's response. It may indicate interest, engagement, or an attempt to elicit a desired response through conscious manipulation."));
    }
    private final SelenideElement topStrengthsAndChallengesTopic = $(shadowDeepCss("nms-dr-interview-sw-collapse"));

    private final SelenideElement employeeInterview = $x("//div[@data-test-id='7abf1949-2438-4cd9-832e-eec0be9b3650']");
    private final SelenideElement employeeInterviewChooseButton = $x("//div[@data-test-id='7abf1949-2438-4cd9-832e-eec0be9b3650']//div[@class='base-btn base-btn-outline']");

    public void selectEmployeeInterview() {
        employeeInterview
                .shouldBe(visible)
                .shouldHave(text("Employee Interview"));
//                .shouldHave(text("Use This report offers a graphical representation of the human resources application, including per-question, per topic risk indications and interviewee strengths and weaknesses analysis."));
        employeeInterviewChooseButton.shouldBe(visible).click();
    }

    public void checkEmployeeInterviewIsOpened() {
        backButton.shouldBe(visible);
        pageTitle
                .shouldBe(visible)
                .shouldHave(text("Employee Interview"));
        reportDescription
                .shouldBe(visible)
                .shouldHave(text("Use this report to inspire your own data visualization concepts"));
        reportGuidelines
                .shouldBe(visible)
                .shouldHave(text("Guidelines"))
                .shouldHave(text("All remaining dockers will cease to perform analysis at midnight tonight"))
                .shouldHave(text("You will not be able to call the Cloud API, or analyze file on the Hub"))
                .shouldHave(text("Your unused credits will be refunded within 14 business days"));
    }

    public void checkEmployeeInterviewRiskHeader() {
        raRiskHeaderBlock
                .shouldBe(visible)
                .shouldHave(text("Report Name"))
                .shouldHave(text("Recruitment 1"))
                .shouldHave(text("General Risk Score"))
                .shouldHave(text(" Low "));
    }

    private final SelenideElement interviewTopics = $x("//div[normalize-space()='Interview Topics']");
    private final SelenideElement expandInterviewTopicsIcon = $x("//div[normalize-space()='Interview Topics']//*[name()='svg']");

    public void checkInterviewTopics() {
        interviewTopics
                .shouldBe(visible)
                .shouldHave(text("Interview Topics"));
        expandInterviewTopicsIcon.click();
        topicCollapseContainer
                .shouldBe(visible)
                .shouldHave(text("Topic Name"))
                .shouldHave(text("Topic 1"));
    }

    public void checkPremiumModalWindow() {
        premiumModalWindow
                .shouldHave(text("Premium Service"))
                .shouldHave(text("Unlock Premium"))
                .shouldHave(text("Access premium services by adding a payment method. Your free credits will still be applicable, and you'll enjoy an extra 10% discount once you add your payment details."))
                .shouldHave(text("Note: To ensure security and validate your payment method, a small charge of 20 cents will be applied during the verification process"));
        maybeLaterButton.shouldBe(visible);
        submitPaymentMethodButton.shouldBe(visible);
        maybeLaterButton.click();
    }

    private final static SelenideElement numberOfChurnRisk = $(shadowDeepCss("#page_data > div > div:nth-child(2) > div > div.base-tab-content > div > div.summary-badges > nms-dr-badge-churn-risk > div > div > div:nth-child(3)"));
    private final static SelenideElement priorityOfChurnRisk = $(shadowDeepCss("#page_data > div > div:nth-child(2) > div > div.base-tab-content > div > div.summary-badges > nms-dr-badge-churn-risk > div > div > div:nth-child(2)"));
    public void checkingChurnRiskPriority() {
        numberOfChurnRisk.shouldBe(visible);
        double number = Double.parseDouble(numberOfChurnRisk.getText().replaceAll("[^\\d\\.-]+", ""));
        if (number < 6) {
            priorityOfChurnRisk.shouldHave(text("Low churn risk"));
        } else if (number >= 6 & number < 14) {
            priorityOfChurnRisk.shouldHave(text("Normal churn risk"));
        }
        else {
            priorityOfChurnRisk.shouldHave(text("High churn risk"));
        }
    }
    private final SelenideElement dotsButton = $x("//div[@class='menu align-self-center']//*[name()='svg']");
    private final SelenideElement editButton = $x("//div[@class='popup__header']//a[@href='#']");
    public void editTestActivity(){
        dotsButton.shouldBe(visible).click();
        editButton.shouldBe(visible).click();
    }
}
