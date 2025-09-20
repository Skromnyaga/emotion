package utils;


import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.shadowDeepCss;
import static com.codeborne.selenide.Selenide.*;

public class ProfilesMethods {
    private final SelenideElement stressProfile = $(shadowDeepCss(".sp-container"));
    private final SelenideElement stressStatus = $(shadowDeepCss(".sp-container .profile-header-text"));
    private final SelenideElement clStressScoreBlock = $(shadowDeepCss(".sp-info-item-container:nth-child(1)"));
    private final SelenideElement stressAvgLevelBlock = $(shadowDeepCss(".sp-info-item-container:nth-child(2)"));
    private final SelenideElement stressAvgLevelChart = $(shadowDeepCss(".css-separation"));
    private final SelenideElement stressGrid = $(shadowDeepCss(".css-grid"));
    private final SelenideElement extremeStressCountersBlock = $(shadowDeepCss(".sp-info-item-container.extreme"));
    private final SelenideElement moodProfile = $(shadowDeepCss(".mp-container"));
    private final SelenideElement moodProfileStatus = $(shadowDeepCss(".mp-container .profile-header-text"));
    private final SelenideElement moodProfileChartContainer = $(shadowDeepCss(".mp-pie-display-container"));
    private final SelenideElement joyMoodChart = $(shadowDeepCss(".mp-pie-item:nth-child(1)"));
    private final SelenideElement sadnessMoodChart = $(shadowDeepCss(".mp-pie-item:nth-child(2)"));
    private final SelenideElement aggressionMoodChart = $(shadowDeepCss(".mp-pie-item:nth-child(3)"));
    private final SelenideElement behaviorProfile = $(shadowDeepCss(".bp-container"));
    private final SelenideElement behaviorProfileStatus = $(shadowDeepCss(".bp-container .profile-header-text"));
    private final SelenideElement hesitationChart = $(shadowDeepCss(".bp-content > div:nth-child(1)"));
    private final SelenideElement concentrationChart = $(shadowDeepCss(".bp-content > div:nth-child(2)"));
    private final SelenideElement anticipationChart = $(shadowDeepCss(".bp-content > div:nth-child(3)"));
    private final SelenideElement emotionProfile = $(shadowDeepCss(".emp-container"));
    private final SelenideElement emotionProfileStatus = $(shadowDeepCss(".emp-container .profile-header-text"));
    private final SelenideElement excitementLine = $(shadowDeepCss(".emp-item:nth-child(1)"));
    private final SelenideElement arousalLine = $(shadowDeepCss(".emp-item:nth-child(2)"));
    private final SelenideElement uneasinessLine = $(shadowDeepCss(".emp-item:nth-child(3)"));
    private final SelenideElement logicalProfile = $(shadowDeepCss(".lp-container"));
    private final SelenideElement logicalStatus = $(shadowDeepCss(".lp-container .profile-header-text"));
    private final SelenideElement uncertaintyGraph = $(shadowDeepCss(".lp-pie-item:nth-child(1)"));
    private final SelenideElement imaginationGraph = $(shadowDeepCss(".lp-pie-item:nth-child(2)"));
    private final SelenideElement mentalEffortGraph = $(shadowDeepCss(".lp-pie-item:nth-child(3)"));
    private final SelenideElement mentalEffortEfficiency = $(shadowDeepCss(".lp-mee-container"));
    private final SelenideElement mentalEffortSummaryContainer = $(shadowDeepCss(".lp-mee-summary-container"));
    private final SelenideElement atmosphereProfile = $(shadowDeepCss(".ap-container"));
    private final SelenideElement atmosphereChart = $(shadowDeepCss(".ap-item:nth-child(1)"));
    private final SelenideElement discomfortChart = $(shadowDeepCss(".ap-item:nth-child(3)"));
    private final SelenideElement discomfortChartArrow = $(shadowDeepCss(".ap-item:nth-child(3) svg"));
    private final SelenideElement stressProfileChannelZero = $(shadowDeepCss(".sp-container"));
    private final SelenideElement stressStatusChannelZero = $(shadowDeepCss(".sp-container .profile-header-text"));
    private final SelenideElement clStressScoreBlockChannelZero = $(shadowDeepCss(".sp-info-item-container:nth-child(1)"));
    private final SelenideElement stressAvgLevelBlockChannelZero = $(shadowDeepCss(".sp-info-item-container:nth-child(2)"));
    private final SelenideElement stressAvgLevelChartChannelZero = $(shadowDeepCss(".css-separation"));
    private final SelenideElement stressGridChannelZero = $(shadowDeepCss(".css-grid"));
    private final SelenideElement extremeStressCountersBlockChannelZero = $(shadowDeepCss(".sp-info-item-container.extreme"));
    private final SelenideElement moodProfileChannelZero = $(shadowDeepCss(".mp-container"));
    private final SelenideElement moodProfileStatusChannelZero = $(shadowDeepCss(".mp-container .profile-header-text"));
    private final SelenideElement moodProfileChartContainerChannelZero = $(shadowDeepCss(".mp-pie-display-container"));
    private final SelenideElement joyMoodChartChannelZero = $(shadowDeepCss(".mp-pie-item:nth-child(1)"));
    private final SelenideElement sadnessMoodChartChannelZero = $(shadowDeepCss("div:nth-child(2) > div:nth-child(2) > div:nth-child(1) > div:nth-child(1) > div:nth-child(2) > div:nth-child(1) > div:nth-child(1)"));
    private final SelenideElement aggressionMoodChartChannelZero = $(shadowDeepCss("div:nth-child(2) > div:nth-child(2) > div:nth-child(1) > div:nth-child(1) > div:nth-child(2) > div:nth-child(2) > div:nth-child(1)"));
    private final SelenideElement behaviorProfileChannelZero = $(shadowDeepCss(".bp-container"));
    private final SelenideElement behaviorProfileStatusChannelZero = $(shadowDeepCss(".bp-container .profile-header-text"));
    private final SelenideElement hesitationChartChannelZero = $(shadowDeepCss(".bp-content > div:nth-child(1)"));
    private final SelenideElement concentrationChartChannelZero = $(shadowDeepCss(".bp-content > div:nth-child(2)"));
    private final SelenideElement anticipationChartChannelZero = $(shadowDeepCss(".bp-content > div:nth-child(3)"));
    private final SelenideElement emotionProfileChannelZero = $(shadowDeepCss(".emp-container"));
    private final SelenideElement emotionProfileStatusChannelZero = $(shadowDeepCss(".emp-container .profile-header-text"));
    private final SelenideElement excitementLineChannelZero = $(shadowDeepCss(".emp-item:nth-child(1)"));
    private final SelenideElement arousalLineChannelZero = $(shadowDeepCss(".emp-item:nth-child(2)"));
    private final SelenideElement uneasinessLineChannelZero = $(shadowDeepCss(".emp-item:nth-child(3)"));
    private final SelenideElement logicalProfileChannelZero = $(shadowDeepCss(".lp-container"));
    private final SelenideElement logicalStatusChannelZero = $(shadowDeepCss(".lp-container .profile-header-text"));
    private final SelenideElement uncertaintyGraphChannelZero = $(shadowDeepCss(".lp-pie-item:nth-child(1)"));
    private final SelenideElement imaginationGraphChannelZero = $(shadowDeepCss(".lp-pie-item:nth-child(2)"));
    private final SelenideElement mentalEffortGraphChannelZero = $(shadowDeepCss(".lp-pie-item:nth-child(3)"));
    private final SelenideElement mentalEffortEfficiencyChannelZero = $(shadowDeepCss(".lp-mee-container"));
    private final SelenideElement mentalEffortSummaryContainerChannelZero = $(shadowDeepCss(".lp-mee-summary-container"));
    private final SelenideElement atmosphereProfileChannelZero = $(shadowDeepCss(".ap-container"));
    private final SelenideElement atmosphereChartChannelZero = $(shadowDeepCss(".ap-item:nth-child(1)"));
    private final SelenideElement discomfortChartChannelZero = $(shadowDeepCss(".ap-item:nth-child(3)"));
    private final SelenideElement expandIconProfileChannelZero = $x("//div[text()='Profiles  (Channel 0)']/../..//*[name()='svg'][@class='arrow']");
    private final SelenideElement expandIconProfileChannelZeroArrowDown = $x("//div[text()='Profiles  (Channel 0)']/../..//*[name()='svg'][@class='arrow down']");
    private final SelenideElement expandIconProfileChannelOne = $x("//div[text()='Profiles  (Channel 1)']/../..//*[name()='svg'][@class='arrow']");
    private final SelenideElement stressProfileChannelOne = $(shadowDeepCss(".analysis-inner-block.mt-3.styled-border.bg-ch1 .sp-container"));
    private final SelenideElement stressStatusChannelOne = $(shadowDeepCss(".analysis-inner-block.mt-3.styled-border.bg-ch1 .sp-container .profile-header-text"));
    private final SelenideElement clStressScoreBlockChannelOne = $(shadowDeepCss(".analysis-inner-block.mt-3.styled-border.bg-ch1 .sp-info-item-container:nth-child(1)"));
    private final SelenideElement stressAvgLevelBlockChannelOne = $(shadowDeepCss(".analysis-inner-block.mt-3.styled-border.bg-ch1 .sp-info-item-container:nth-child(2)"));
    private final SelenideElement stressAvgLevelChartChannelOne = $(shadowDeepCss(".analysis-inner-block.mt-3.styled-border.bg-ch1 .css-separation"));
    private final SelenideElement stressGridChannelOne = $(shadowDeepCss(".analysis-inner-block.mt-3.styled-border.bg-ch1 .css-grid"));
    private final SelenideElement extremeStressCountersBlockChannelOne = $(shadowDeepCss(".analysis-inner-block.mt-3.styled-border.bg-ch1 .sp-info-item-container.extreme"));
    private final SelenideElement moodProfileChannelOne = $(shadowDeepCss(".analysis-inner-block.mt-3.styled-border.bg-ch1 .mp-container"));
    private final SelenideElement moodProfileStatusChannelOne = $(shadowDeepCss(".analysis-inner-block.mt-3.styled-border.bg-ch1 .mp-container .profile-header-text"));
    private final SelenideElement moodProfileChartContainerChannelOne = $(shadowDeepCss(".analysis-inner-block.mt-3.styled-border.bg-ch1 .mp-pie-display-container"));
    private final SelenideElement joyMoodChartChannelOne = $(shadowDeepCss(".analysis-inner-block.mt-3.styled-border.bg-ch1 .mp-pie-item:nth-child(1)"));
    private final SelenideElement sadnessMoodChartChannelOne = $(shadowDeepCss(".analysis-inner-block.mt-3.styled-border.bg-ch1 div:nth-child(2) > div:nth-child(2) > div:nth-child(1) > div:nth-child(1) > div:nth-child(2) > div:nth-child(1) > div:nth-child(1)"));
    private final SelenideElement aggressionMoodChartChannelOne = $(shadowDeepCss(".analysis-inner-block.mt-3.styled-border.bg-ch1 div:nth-child(2) > div:nth-child(2) > div:nth-child(1) > div:nth-child(1) > div:nth-child(2) > div:nth-child(2) > div:nth-child(1)"));
    private final SelenideElement behaviorProfileChannelOne = $(shadowDeepCss(".analysis-inner-block.mt-3.styled-border.bg-ch1 .bp-container"));
    private final SelenideElement behaviorProfileStatusChannelOne = $(shadowDeepCss(".analysis-inner-block.mt-3.styled-border.bg-ch1 .bp-container .profile-header-text"));
    private final SelenideElement hesitationChartChannelOne = $(shadowDeepCss(".analysis-inner-block.mt-3.styled-border.bg-ch1 .bp-content > div:nth-child(1)"));
    private final SelenideElement concentrationChartChannelOne = $(shadowDeepCss(".analysis-inner-block.mt-3.styled-border.bg-ch1 .bp-content > div:nth-child(2)"));
    private final SelenideElement anticipationChartChannelOne = $(shadowDeepCss(".analysis-inner-block.mt-3.styled-border.bg-ch1 .bp-content > div:nth-child(3)"));
    private final SelenideElement emotionProfileChannelOne = $(shadowDeepCss(".analysis-inner-block.mt-3.styled-border.bg-ch1 .emp-container"));
    private final SelenideElement emotionProfileStatusChannelOne = $(shadowDeepCss(".analysis-inner-block.mt-3.styled-border.bg-ch1 .emp-container .profile-header-text"));
    private final SelenideElement excitementLineChannelOne = $(shadowDeepCss(".analysis-inner-block.mt-3.styled-border.bg-ch1 .emp-item:nth-child(1)"));
    private final SelenideElement arousalLineChannelOne = $(shadowDeepCss(".analysis-inner-block.mt-3.styled-border.bg-ch1 .emp-item:nth-child(2)"));
    private final SelenideElement uneasinessLineChannelOne = $(shadowDeepCss(".analysis-inner-block.mt-3.styled-border.bg-ch1 .emp-item:nth-child(3)"));
    private final SelenideElement logicalProfileChannelOne = $(shadowDeepCss(".analysis-inner-block.mt-3.styled-border.bg-ch1 .lp-container"));
    private final SelenideElement logicalStatusChannelOne = $(shadowDeepCss(".analysis-inner-block.mt-3.styled-border.bg-ch1 .lp-container .profile-header-text"));
    private final SelenideElement uncertaintyGraphChannelOne = $(shadowDeepCss(".analysis-inner-block.mt-3.styled-border.bg-ch1 .lp-pie-item:nth-child(1)"));
    private final SelenideElement imaginationGraphChannelOne = $(shadowDeepCss(".analysis-inner-block.mt-3.styled-border.bg-ch1 .lp-pie-item:nth-child(2)"));
    private final SelenideElement mentalEffortGraphChannelOne = $(shadowDeepCss(".analysis-inner-block.mt-3.styled-border.bg-ch1 .lp-pie-item:nth-child(3)"));
    private final SelenideElement mentalEffortEfficiencyChannelOne = $(shadowDeepCss(".analysis-inner-block.mt-3.styled-border.bg-ch1 .lp-mee-container"));
    private final SelenideElement mentalEffortSummaryContainerChannelOne = $(shadowDeepCss(".analysis-inner-block.mt-3.styled-border.bg-ch1 .lp-mee-summary-container"));
    private final SelenideElement atmosphereProfileChannelOne = $(shadowDeepCss(".analysis-inner-block.mt-3.styled-border.bg-ch1 .ap-container"));
    private final SelenideElement atmosphereChartChannelOne = $(shadowDeepCss(".analysis-inner-block.mt-3.styled-border.bg-ch1 .ap-item:nth-child(1)"));
    private final SelenideElement discomfortChartChannelOne = $(shadowDeepCss(".analysis-inner-block.mt-3.styled-border.bg-ch1 .ap-item:nth-child(3)"));

    public void checkStressProfileHrm() {
        stressProfile
                .shouldBe(visible)
                .shouldHave(text("Stress Profile"))
                .shouldNotHave(text("NaN"));
        stressStatus
                .shouldBe(visible)
                .shouldHave(text("Normal stress levels"))
                .shouldNotHave(text("NaN"));
        clStressScoreBlock
                .shouldBe(visible)
                .shouldHave(text("CLStress Score"))
                .shouldHave(text("Summarizes general stress level behaviour and indicates the recovery ability from acute stress spikes."))
                .shouldNotHave(text("NaN"));
        stressAvgLevelBlock
                .shouldBe(visible)
                .shouldHave(text("Stress"))
                .shouldHave(text(" Avg. level "))
                .shouldHave(text("Indicates how nervous or concerned the speaker is. Note that spikes of stress are common."))
                .shouldNotHave(text("NaN"));
        stressAvgLevelChart
                .shouldBe(visible)
                .shouldHave(text("High")).shouldHave(text("%"))
                .shouldHave(text("Medium")).shouldHave(text("%"))
                .shouldHave(text("Low")).shouldHave(text("%"))
                .shouldHave(text("No Reaction"))
                .shouldNotHave(text("NaN"));
        stressGrid.shouldBe(visible);
        extremeStressCountersBlock
                .shouldBe(visible)
                .shouldHave(text("Extreme Stress Counters"))
                .shouldHave(text("Conversation Portions"))
                .shouldHave(text("Extreme stress counters track the number of extreme stress segments and consecutive stress portions detected in the call."))
                .shouldNotHave(text("NaN"));
    }

    public void checkMoodProfileHrm() {
        moodProfile
                .shouldBe(visible)
                .shouldHave(text("Mood Profile"))
                .shouldHave(text(" High % "))
                .shouldHave(text(" Medium % "))
                .shouldHave(text(" Low % "))
                .shouldHave(text(" No Reaction % "))
                .shouldNotHave(text("NaN"));
        moodProfileStatus
                .shouldBe(visible)
                .shouldHave(text("Neutral"))
                .shouldNotHave(text("NaN"));
        moodProfileChartContainer.shouldBe(visible);
        joyMoodChart
                .shouldBe(visible)
                .shouldHave(text("NR\n" +
                        "100%\n" +
                        "Joy\n" +
                        "0\n" +
                        "Low/Normal"))
                .shouldNotHave(text("NaN"));
        sadnessMoodChart
                .shouldBe(visible)
                .shouldHave(text("Sadness"))
                .shouldNotHave(text("NaN"));
        aggressionMoodChart
                .shouldBe(visible)
                .shouldHave(text("Aggression"))
                .shouldNotHave(text("NaN"));
    }

    public void checkBehavioralProfileHrm() {
        behaviorProfile
                .shouldBe(visible)
                .shouldHave(text("Behavioral Profile"))
                .shouldHave(text(" High % "))
                .shouldHave(text(" Medium % "))
                .shouldHave(text(" Low % "))
                .shouldHave(text(" No Reaction % "))
                .shouldNotHave(text("NaN"));
        behaviorProfileStatus
                .shouldBe(visible)
                .shouldHave(text("Unfocused"))
                .shouldNotHave(text("NaN"));
        hesitationChart
                .shouldBe(visible)
                .shouldHave(text("Hesitation"))
                .shouldHave(text("Avg."))
                .shouldHave(text("Normal"))
                .shouldHave(text("Indicates the speaker's self-control during the conversation. Higher values suggest significant care and hesitation in speech, while low values indicate careless speaking."))
                .shouldNotHave(text("NaN"));
        concentrationChart
                .shouldBe(visible)
                .shouldHave(text("Concentration"))
                .shouldHave(text("Avg."))
                .shouldHave(text("Unfocused"))
                .shouldHave(text("Indicates how focused and/or emotionally invested in the topic the speaker is."))
                .shouldNotHave(text("NaN"));
        anticipationChart
                .shouldBe(visible)
                .shouldHave(text("Anticipation"))
                .shouldHave(text("Avg."))
                .shouldHave(text("Normal"))
                .shouldHave(text("Indicates the speaker's expectation for the listener's response. It may indicate interest, engagement, or an attempt to elicit a desired response through conscious manipulation."))
                .shouldNotHave(text("NaN"));
    }

    public void checkEmotionProfileHrm() {
        emotionProfile
                .shouldBe(visible)
                .shouldHave(text("Emotional Profile"))
                .shouldHave(text(" High % "))
                .shouldHave(text(" Medium % "))
                .shouldHave(text(" Low % "))
                .shouldHave(text(" No Reaction % "))
                .shouldNotHave(text("NaN"));
        emotionProfileStatus
                .shouldBe(visible)
                .shouldHave(text("Normal"))
                .shouldNotHave(text("NaN"));
        excitementLine
                .shouldBe(visible)
                .shouldHave(text("Excitement"))
                .shouldHave(text("%")).shouldHave(text("%")).shouldHave(text("%"))
                .shouldHave(text("Indicates percentages of excitement levels detected throughout the recording."))
                .shouldNotHave(text("NaN"));
        arousalLine
                .shouldBe(visible)
                .shouldHave(text("Arousal"))
                .shouldHave(text("%")).shouldHave(text("%"))
                .shouldHave(text("Indicates percentages of a profound interest in the topic of conversation (positive or negative), or arousal towards the conversation partner."))
                .shouldNotHave(text("NaN"));
        uneasinessLine
                .shouldBe(visible)
                .shouldHave(text("Uneasiness"))
                .shouldHave(text("%")).shouldHave(text("%"))
                .shouldHave(text("Indicates percentages of uneasiness or embarrassment levels detected in the recording."))
                .shouldNotHave(text("NaN"));
    }

    public void checkLogicalProfileHrm() {
        logicalProfile
                .shouldBe(visible)
                .shouldHave(text("Logical Profile"))
                .shouldHave(text(" High % "))
                .shouldHave(text(" Medium % "))
                .shouldHave(text(" Low % "))
                .shouldHave(text(" No Reaction % "))
                .shouldNotHave(text("NaN"));
        logicalStatus
                .shouldBe(visible)
                .shouldHave(text("Normal"))
                .shouldNotHave(text("NaN"));
        uncertaintyGraph
                .shouldBe(visible)
                .shouldHave(text("Uncertainty"))
                .shouldHave(text("Avg."))
                .shouldHave(text("Indicates the speaker's certainty level. Lower values mean higher confidence, while high values suggest internal conflict and uncertainty."))
                .shouldNotHave(text("NaN"));
        imaginationGraph
                .shouldBe(visible)
                .shouldHave(text("Imagination"))
                .shouldHave(text("Avg."))
                .shouldHave(text("Indicates percentages of profound cognitive efforts and potential mental 'visualization' employed by the speaker."))
                .shouldNotHave(text("NaN"));
        mentalEffortGraph
                .shouldBe(visible)
                .shouldHave(text("Mental Effort"))
                .shouldHave(text("Avg."))
                .shouldHave(text("The detected percentages of mental effort intensities reflecting the level of intellectual challenge."))
                .shouldNotHave(text("NaN"));
        mentalEffortEfficiency
                .shouldBe(visible)
                .shouldHave(text("Mental Effort Efficiency"))
                .shouldHave(text("Efficiency"))
                .shouldHave(text("Mental Effort"))
                .shouldHave(text("Measures two aspects of the thinking process: the level of mental effort and how efficient the process is. Low mental effort and high efficiency are optimal."))
                .shouldNotHave(text("NaN"));
        if (mentalEffortSummaryContainer.is(visible)) {
            mentalEffortSummaryContainer
                    .shouldHave(text("Low mental effort"))
                    .shouldHave(text("Normal efficiency"));
        } else if (mentalEffortSummaryContainer.is(visible)) {
            mentalEffortSummaryContainer.shouldHave(text("Unavailable"));
        }
    }

        public void checkAtmosphereProfileHrm() {
            atmosphereProfile
                    .shouldBe(visible)
                    .shouldHave(text(" High % "))
                    .shouldHave(text(" Normal % "))
                    .shouldHave(text(" Low % "))
                    .shouldNotHave(text("NaN"));
            atmosphereChart
                    .shouldBe(visible)
                    .shouldHave(text("Atmosphere"))
                    .shouldHave(text("Low")).shouldHave(text("%"))
                    .shouldHave(text("%")).shouldHave(text("Normal"))
                    .shouldHave(text("%")).shouldHave(text("High"))
                    .shouldHave(text("Indicates the overall positive/negative mood tendency. A high percentage of low atmosphere suggests potential problems."))
                    .shouldNotHave(text("NaN"));
            discomfortChart
                    .shouldBe(visible)
                    .shouldHave(text("Discomfort"))
                    .shouldHave(text("Indicates the speaker's level of discomfort and potential disappointment at the beginning of the call compared to the end."))
                    .shouldNotHave(text("NaN"));
            discomfortChartArrow.shouldBe(visible);
        }

    public void expandProfileChannelZero() {
        expandIconProfileChannelZero.scrollIntoView(true);
        expandIconProfileChannelZero.shouldBe(visible);
        expandIconProfileChannelZero.click();
    }

    public void checkStressProfileChannelZero() {
        stressProfileChannelZero
                .shouldBe(visible)
                .shouldHave(text("Stress Profile"));
        stressStatusChannelZero
                .shouldBe(visible)
                .shouldHave(text("Normal stress levels"));
        clStressScoreBlockChannelZero
                .shouldBe(visible)
                .shouldHave(text("CLStress Score"))
                .shouldHave(text(" Low "))
                .shouldHave(text("No Stress Detected"))
                .shouldHave(text("Summarizes general stress level behaviour and indicates the recovery ability from acute stress spikes."));
        stressAvgLevelBlockChannelZero
                .shouldBe(visible)
                .shouldHave(text("Stress"))
                .shouldHave(text(" Avg. level "))
                .shouldHave(text("Indicates how nervous or concerned the speaker is. Note that spikes of stress are common."));
        stressAvgLevelChartChannelZero
                .shouldBe(visible)
                .shouldHave(text("High"))
                .shouldHave(text("Medium"))
                .shouldHave(text("Low"))
                .shouldHave(text("No Reaction"));
        stressGridChannelZero.shouldBe(visible);
        extremeStressCountersBlockChannelZero
                .shouldBe(visible)
                .shouldHave(text("Extreme Stress Counters"))
                .shouldHave(text("Total Segments"))
                .shouldHave(text("Conversation Portions"))
                .shouldHave(text("Extreme stress counters track the number of extreme stress segments and consecutive stress portions detected in the call."));
    }

    public void checkMoodProfileChannelZero() {
        moodProfileChannelZero
                .shouldBe(visible)
                .shouldHave(text("Mood Profile"))
                .shouldHave(text(" High % "))
                .shouldHave(text(" Medium % "))
                .shouldHave(text(" Low % "))
                .shouldHave(text(" No Reaction % "));
        moodProfileStatusChannelZero.shouldBe(visible);
        if (moodProfileStatusChannelZero.is(text("Sadness indicated"))) {
            moodProfileStatusChannelZero.shouldBe(visible);
        } else if (moodProfileStatusChannelZero.is(text("Neutral"))) {
            moodProfileStatusChannelZero.shouldBe(visible);
        }
        moodProfileChartContainerChannelZero.shouldBe(visible);
        joyMoodChartChannelZero
                .shouldBe(visible)
                .shouldHave(text("Joy"));
        sadnessMoodChartChannelZero.isDisplayed();
        aggressionMoodChartChannelZero.isDisplayed();

    }

    public void checkBehavioralProfileChannelZero() {
        behaviorProfileChannelZero
                .shouldBe(visible)
                .shouldHave(text("Behavioral Profile"))
                .shouldHave(text(" High % "))
                .shouldHave(text(" Medium % "))
                .shouldHave(text(" Low % "))
                .shouldHave(text(" No Reaction % "));
        behaviorProfileStatusChannelZero
                .shouldBe(visible)
                .shouldHave(text("Highly engaged"));
        hesitationChartChannelZero
                .shouldBe(visible)
                .shouldHave(text("Hesitation"))
                .shouldHave(text("Avg."))
                .shouldHave(text("Indicates the speaker's self-control during the conversation. Higher values suggest significant care and hesitation in speech, while low values indicate careless speaking."));
        concentrationChartChannelZero
                .shouldBe(visible)
                .shouldHave(text("Concentration"))
                .shouldHave(text("Avg."))
                .shouldHave(text("Indicates how focused and/or emotionally invested in the topic the speaker is."));
        anticipationChartChannelZero
                .shouldBe(visible)
                .shouldHave(text("Anticipation"))
                .shouldHave(text("Avg."))
                .shouldHave(text("Indicates the speaker's expectation for the listener's response. It may indicate interest, engagement, or an attempt to elicit a desired response through conscious manipulation."));
    }

    public void checkEmotionProfileChannelZero() {
        emotionProfileChannelZero
                .shouldBe(visible)
                .shouldHave(text("Emotional Profile"))
                .shouldHave(text(" High % "))
                .shouldHave(text(" Medium % "))
                .shouldHave(text(" Low % "))
                .shouldHave(text(" No Reaction % "));
        emotionProfileStatusChannelZero
                .shouldBe(visible);
        excitementLineChannelZero
                .shouldBe(visible)
                .shouldHave(text("Excitement"))
                .shouldHave(text("Indicates percentages of excitement levels detected throughout the recording."));
        arousalLineChannelZero
                .shouldBe(visible)
                .shouldHave(text("Arousal"))
                .shouldHave(text("Indicates percentages of a profound interest in the topic of conversation (positive or negative), or arousal towards the conversation partner."));
        uneasinessLineChannelZero
                .shouldBe(visible)
                .shouldHave(text("Uneasiness"))
                .shouldHave(text("Indicates percentages of uneasiness or embarrassment levels detected in the recording."));
    }

    public void checkLogicalProfileChannelZero() {
        logicalProfileChannelZero
                .shouldBe(visible)
                .shouldHave(text("Logical Profile"))
                .shouldHave(text(" High % "))
                .shouldHave(text(" Medium % "))
                .shouldHave(text(" Low % "))
                .shouldHave(text(" No Reaction % "));
        logicalStatusChannelZero
                .shouldBe(visible);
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
        if (mentalEffortSummaryContainerChannelZero.is(text("Normal mental effort"))) {
            mentalEffortSummaryContainerChannelZero
                    .shouldHave(visible);
        } else if (mentalEffortSummaryContainerChannelZero.is(text("Low mental effort"))) {
            mentalEffortSummaryContainerChannelZero
                    .shouldBe(visible);
        }
    }

    public void checkAtmosphereProfileChannelZero() {
        atmosphereProfileChannelZero
                .shouldBe(visible)
                .shouldHave(text(" High % "))
                .shouldHave(text(" Normal % "))
                .shouldHave(text(" Low % "));
        atmosphereChartChannelZero
                .shouldBe(visible)
                .shouldHave(text("Atmosphere"))
                .shouldHave(text("Low"))
                .shouldHave(text("Normal"))
                .shouldHave(text("High"))
                .shouldHave(text("Indicates the overall positive/negative mood tendency. A high percentage of low atmosphere suggests potential problems."));
        discomfortChartChannelZero
                .shouldBe(visible)
                .shouldHave(text("Discomfort"))
                .shouldHave(text("Indicates the speaker's level of discomfort and potential disappointment at the beginning of the call compared to the end."));
        expandIconProfileChannelZeroArrowDown.click();
    }

    public void expandProfileChannelOne() {
        expandIconProfileChannelOne.scrollIntoView(true);
        expandIconProfileChannelOne.shouldBe(visible);
        expandIconProfileChannelOne.click();
    }

    public void checkStressProfileChannelOne() {
        stressProfileChannelOne
                .shouldBe(visible)
                .shouldHave(text("Stress Profile"));
    }

    public void checkMoodProfileChannelOne() {
        moodProfileChannelOne
                .shouldBe(visible)
                .shouldHave(text("Mood Profile"))
                .shouldHave(text(" High % "))
                .shouldHave(text(" Medium % "))
                .shouldHave(text(" Low % "))
                .shouldHave(text(" No Reaction % "));
        moodProfileStatusChannelOne.shouldBe(visible);
        if (moodProfileStatusChannelOne.is(text("Sadness indicated"))) {
            moodProfileStatusChannelOne.shouldBe(visible);
        } else if (moodProfileStatusChannelOne.is(text("Neutral"))) {
            moodProfileStatusChannelOne.shouldBe(visible);
        }
        moodProfileChartContainerChannelOne.shouldBe(visible);
        joyMoodChartChannelOne
                .shouldBe(visible)
                .shouldHave(text("Joy"));
        sadnessMoodChartChannelOne.isDisplayed();
        aggressionMoodChartChannelOne.isDisplayed();
    }

    public void checkBehavioralProfileChannelOne() {
        behaviorProfileChannelOne
                .shouldBe(visible)
                .shouldHave(text("Behavioral Profile"))
                .shouldHave(text(" High % "))
                .shouldHave(text(" Medium % "))
                .shouldHave(text(" Low % "))
                .shouldHave(text(" No Reaction % "));
        behaviorProfileStatusChannelOne
                .shouldBe(visible)
                .shouldHave(text("Highly engaged"));
        hesitationChartChannelOne
                .shouldBe(visible)
                .shouldHave(text("Hesitation"))
                .shouldHave(text("Avg."))
                .shouldHave(text("Indicates the speaker's self-control during the conversation. Higher values suggest significant care and hesitation in speech, while low values indicate careless speaking."));
        concentrationChartChannelOne
                .shouldBe(visible)
                .shouldHave(text("Concentration"))
                .shouldHave(text("Avg."))
                .shouldHave(text("Indicates how focused and/or emotionally invested in the topic the speaker is."));
        anticipationChartChannelOne
                .shouldBe(visible)
                .shouldHave(text("Anticipation"))
                .shouldHave(text("Avg."))
                .shouldHave(text("Indicates the speaker's expectation for the listener's response. It may indicate interest, engagement, or an attempt to elicit a desired response through conscious manipulation."));
    }

    public void checkEmotionProfileChannelOne() {
        emotionProfileChannelOne
                .shouldBe(visible)
                .shouldHave(text("Emotional Profile"))
                .shouldHave(text(" High % "))
                .shouldHave(text(" Medium % "))
                .shouldHave(text(" Low % "))
                .shouldHave(text(" No Reaction % "));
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
    }

    public void checkLogicalProfileChannelOne() {
        logicalProfileChannelOne
                .shouldBe(visible)
                .shouldHave(text("Logical Profile"))
                .shouldHave(text(" High % "))
                .shouldHave(text(" Medium % "))
                .shouldHave(text(" Low % "))
                .shouldHave(text(" No Reaction % "));
        if (logicalStatusChannelOne.is(text("Normal"))) {
            logicalStatusChannelOne.shouldBe(visible);
        } else if (logicalStatusChannelOne.is(text("Highly confident"))) {
            logicalStatusChannelOne.shouldBe(visible);
        }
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
        if (mentalEffortSummaryContainerChannelOne.is(text("Normal mental effort"))) {
            mentalEffortSummaryContainerChannelOne
                    .shouldHave(visible);
        } else if (mentalEffortSummaryContainerChannelOne.is(text("Low mental effort"))) {
            mentalEffortSummaryContainerChannelOne
                    .shouldBe(visible);
        }
    }

    public void checkAtmosphereProfileChannelOne() {
        atmosphereProfileChannelOne
                .shouldBe(visible)
                .shouldHave(text(" High % "))
                .shouldHave(text(" Normal % "))
                .shouldHave(text(" Low % "));
        atmosphereChartChannelOne
                .shouldBe(visible)
                .shouldHave(text("Atmosphere"))
                .shouldHave(text("Low"))
                .shouldHave(text("Normal"))
                .shouldHave(text("High"))
                .shouldHave(text("Indicates the overall positive/negative mood tendency. A high percentage of low atmosphere suggests potential problems."));
        discomfortChartChannelOne
                .shouldBe(visible)
                .shouldHave(text("Discomfort"));
    }
}
