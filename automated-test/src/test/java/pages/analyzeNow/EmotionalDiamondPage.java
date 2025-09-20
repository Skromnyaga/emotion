package pages.analyzeNow;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import java.io.File;
import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.shadowDeepCss;
import static com.codeborne.selenide.Selenide.*;
import static utils.CustomFramework.clickAndClear;

public class EmotionalDiamondPage {

    private final SelenideElement startNewAnalysisButton = $x("//div[@class='base-btn']");
    private final SelenideElement pageTitle = $x("//div[@class='breadcrumbs__title']");
    private final SelenideElement breadcrumbsItem = $x("//div[@class='breadcrumbs__item']");
    private final SelenideElement uploadFileInput = $x("//input[@type='file']");
    private final SelenideElement uploadedFile = $x("//div[@class='file-name']");
    private final SelenideElement uploadingPercent = $x("//div[@class='percent']");
    private final SelenideElement deleteUploadedFileIcon = $x("//div[@class='base-fu-uploaded']//*[name()='svg'][2]");
    private final SelenideElement analyseButton = $x("//div[@class='base-btn mt-4 btn-process align-self-center'][text()='Analyse']");
    private final SelenideElement saveButton = $x("//div[@class='base-btn'][text()='Save']");
    private final SelenideElement pluginDropDown = $x("//*[@id='page_data']/div[1]/div[2]/div/div[2]/div[2]/div/div[2]/div/div[1]");
    private final SelenideElement lvaPlugin = $x("//li[@id='multiselect-option-81bbc0c9-8925-11ee-a259-065df9dea88b']");
    private final SelenideElement player = $(shadowDeepCss(".player"));
    private final SelenideElement playerLvaEmotionMarks = $(shadowDeepCss(".lva-wrapper"));
    private final SelenideElement currentEmotionalStyle = $(shadowDeepCss(".ces-body"));
    private final SelenideElement emotions = $(shadowDeepCss(".emotions.nms-emotions"));
    private final SelenideElement diamond = $(shadowDeepCss(".emlo-diamond"));
    private final SelenideElement stt = $(shadowDeepCss(".stt"));
    private final SelenideElement registeredEmotions = $(shadowDeepCss(".lva"));
    private final SelenideElement backButtonLoaderPage = $x("//div[@class='base-btn base-btn-outline base-btn-middle-size']");
    private final SelenideElement downloadVideoIcon = $("svg[data-name='video-file.svg']");
    private final SelenideElement importantNoticeModalWindow = $x("//div[@class='modal-content form']");
    private final SelenideElement modalLeavePageButton = $x("//div[@class='base-btn w-50 ml-2'][text()='Leave Page']");
    private final SelenideElement pricingDiscount = $x("//div[@class='pricing-block__discount--badge']");
    private final SelenideElement totalDiscountModalWindow = $x("//div[@class='total-disc']");
    private final SelenideElement gotItButton = $x("//div[@class='base-btn m-auto'][text()='Got it']");
    private final SelenideElement gotItThanksButton = $x("//div[@class='base-btn'][text()='Got it, thanks!']");
    private final SelenideElement pricingInfoIcon = $x("//div[@class='pricing-block__discount--info']");
    private final SelenideElement currentAccountTierBlock = $x("//div[@class='current-tier']");
    private final SelenideElement nextTierBlock = $x("//div[@class='tier-line']");
    private final SelenideElement analyzeLoader = $x("//div[@class='dot white']");
    private final SelenideElement progressPercentage = $x("//div[@class='fake-progress__percentage']");
    private final SelenideElement loaderTips = $x("//div[@class='fake-progress__tips__header']");
    private final SelenideElement speechToTextSwitchButton = $x("//div[@class='toggle-container']");
    private final SelenideElement backgroundNoiseInput = $x("//div[text()='Background Noise ']/../..//input[@type='number']");
    private final SelenideElement sttProviderDropdown = $x("//div[text()='STT Provider ']/../..//div[@class='multiselect']");
    private final SelenideElement deepgramProvider = $x("//span[normalize-space()='Deepgram']");
    private final SelenideElement speechMaticsProvider = $x("//li[@id='multiselect-option-speechmatics']//span[contains(text(),'Speechmatics')]");
    private final SelenideElement audioLanguageDropdown= $x("//div[text()='Audio Language ']/../..//div[@class='multiselect']");
    private final SelenideElement dutchAudioLanguage = $x("//li[@id='multiselect-option-nl']//span[contains(text(),'Dutch')]");
    private final SelenideElement audioLanguageText = $x("//*[@id='page_data']/div[1]/div[2]/div[2]/div[2]/div[1]/div[2]/div[3]/div/div[2]/div/div[1]/div/span");
    private final SelenideElement englishUsAudioLanguage = $x("//span[normalize-space()='English']");
    private final SelenideElement sensitivityDropdown = $x("//div[text()='Sensitivity ']/../..//div[@class='multiselect']");
    private final SelenideElement lowSensitivity = $x("//li[@id='multiselect-option-low']");
    private final SelenideElement normalSensitivity = $x("//li[@id='multiselect-option-normal']");
    private final SelenideElement highSensitivity = $x("//li[@id='multiselect-option-high']");
    private final SelenideElement analysisSummaryReport = $x("//div[@class='styled-border']");
    private final SelenideElement analysisChannelResultsBlock = $(shadowDeepCss(".analysis-channel"));
    private final SelenideElement analysisPlayerResultsTags = $(shadowDeepCss(".analysis-tags"));
    private final SelenideElement analysisChannelResultsBlock1 = $(shadowDeepCss(".main-content"));
    private final SelenideElement skipForwardButton = $(shadowDeepCss(".skip-forward"));
    private final SelenideElement downloadVideoPopup = $x("//div[@class='modal-content form diamond-download-modal']");
    private final SelenideElement thankYouImage = $x("//div[@class='edd-line1']//*[name()='svg']");
    private final SelenideElement advancedInsightsApp = $x("//div[text()='Advanced Insights']/../../../../..//div[@class='an']");
    private final SelenideElement advancedInsightsApp1 = $x("//div[@data-test-id='c7b22a4d-d8f9-48f1-bbed-42795b0bca29']");
    private final SelenideElement advancedInsightsAppEditIcon = $x("//div[@data-test-id='c7b22a4d-d8f9-48f1-bbed-42795b0bca29']//*[name()='svg']");
    private final SelenideElement advancedInsightsAppStartButton = $x("//div[@id='emotionaldiamond_letsstart_advanced_insights']");
    private final SelenideElement employeeInterviewAppStartButton = $x("//div[normalize-space(text())='Employee Interview']/../../../../..//div[@class='an__body__button']");
    private final SelenideElement descriptionBlock = $x("//div[@class='an2__description']");
    private final SelenideElement descriptionImage = $x("//div[@class='an2__description__image__img']");
    private final SelenideElement guidelinesBlock = $x("//div[@class='an2__guidelines']");
    private final SelenideElement testActivityAppEditIcon = $x("//div[@data-test-id='98f849c2-5564-4fe0-be36-77b14bf3e58a']//*[name()='svg']");
    private final SelenideElement testActivityAppStartButton = $x("//div[normalize-space(text())='Test Activity']/../../../../..//div[@class='an__body__button']");
    private final SelenideElement premiumPopup = $x("//div[@class='modal-content form unlock-premium-modal']");
    private final SelenideElement maybeLaterButton = $x("//div[@class='base-btn base-btn-outline mr-2 w-100'][text()='Maybe Later']");
    private final SelenideElement submitPaymentMethodButton = $x("//div[@class='base-btn w-100'][text()='Submit Payment Method']");
    private final SelenideElement closePremiumPopupIcon = $x("//div[@class='modal-close']//*[name()='svg']");
    private final SelenideElement addNewActivityButton = $x("//div[@class='base-btn base-btn-add base-btn-middle-size']");
    private final SelenideElement activityNameInput = $x("//input[@type='text']");
    private final SelenideElement temperatureInput = $x("//div[text()='Temperature ']/../..//input[@class='base-input-control']");
    private final SelenideElement generalSettingsEditIcon = $x("//div[text()='General Settings']/..//a[@href='#']");
    private final SelenideElement frameTextArea = $x("//body[@id='tinymce']");
    private final SelenideElement reportInstructionsEditIcon = $x("//div[text()='Report Instructions']/..//a[@href='#']");
    private final SelenideElement instructionTextArea = $x("//div[@class='rule-list-item']//div[@class='tox-edit-area']//iframe[@class='tox-edit-area__iframe']");
    private final SelenideElement checkboxPublic = $x("//span[text()='Public']/../span[@class='base-checkbox-checkmark base-checkbox-checkmark-mr']");
    private final SelenideElement closeButton = $x("//div[contains(@class,'base-btn')][text()='Close']");
    private final SelenideElement breadcrumbsRow = $x("//div[@class='breadcrumbs__path']");
    private final SelenideElement automatedTestActivity = $x("//div[text()=' Automated test']/../../../../..//div[@class='an']");
    private final SelenideElement automatedTestActivityEditIcon = $x("//div[contains(text(),'Automated test')]//*[name()='svg']");
    private final SelenideElement removeButton = $x("//div[@class='base-btn btn-del'][text()='Remove']");
    private final SelenideElement attentionModalWindow = $x("//div[@class='modal-content form']");
    private final SelenideElement applyButton = $x("//div[text()='Apply']");
    private final SelenideElement emotionalDiamondHelloPopup = $x("//div[@class='modal-content form diamond-hello-modal']");
    private final SelenideElement agreeWithTermsOfUseCheckbox = $x("//span[text()='I agree to the General ']/..//span[@class='base-checkbox-checkmark base-checkbox-checkmark-mr']");
    private final SelenideElement lvaPluginDropdown = $x("//div[@aria-label='LVA']");
    private final SelenideElement selectionModeCheckbox = $x("//label[@class='base-checkbox mb-3']//span[@class='base-checkbox-checkmark base-checkbox-checkmark-mr']");
    private final SelenideElement selectionModeActiveCheckbox = $x("//span[@class='base-checkbox-checkmark base-checkbox-checkmark-mr base-checkbox-checkmark-checked']//span[1]//*[name()='svg']");
    private final SelenideElement advancedInsightsAppHideFooter = $x("//div[text()='Advanced Insights']/../../../..//div[@class='an__footer__hidden']");
    private final SelenideElement advancedInsightsAppHeader = $x("//div[@class='breadcrumbs__title'][text()='Advanced Insights']");

    ElementsCollection playerResultsLines = $$(shadowDeepCss(".analysis-p-line"));
    ElementsCollection visibleLines = playerResultsLines.filter(visible);


    public void checkingEmotionalDiamondActivities() {
        advancedInsightsApp1
                .shouldBe(visible)
                .shouldHave(text("Advanced Insights"))
                .shouldHave(text("Explore deeper emotional insights with Emotion Player Insight."))
                .shouldHave(text("Our advanced tool decodes vocal emotions and detects verbal inconsistencies, offering a visual overlay for enhanced understanding."))
                .shouldHave(text("Ideal for professionals in communication, security, and research, it's your key to uncovering hidden emotions and assessing speech reliability."));
        advancedInsightsAppEditIcon.shouldBe(visible);
        advancedInsightsAppHideFooter.shouldBe(visible).hover();
        advancedInsightsAppStartButton.shouldBe(visible);
    }

    public void selectAdvancedInsightsApp() {
        if (emotionalDiamondHelloPopup.is(visible)) {
            gotItButton.click();
        }
        advancedInsightsAppStartButton.click();
        pageTitle.shouldHave(text("Advanced Insights"));
        descriptionImage.shouldBe(visible);
        descriptionBlock
                .shouldBe(visible)
                .hover()
                .shouldHave(text("Emotion Player Insight, an advanced Emotional Diamond video maker, excels in revealing the true emotions behind spoken words through a visual overlay, and extends its capabilities to assess risks linked with speech inconsistencies. The system is adept at identifying variations between emotional expressions and verbal content. These insights not only illuminate the speaker's genuine feelings and intentions but also enhance the user's understanding of the statement's reliability, offering a comprehensive view of both the emotional and factual aspects of communication."));
//        guidelinesBlock
//                .shouldBe(visible)
//                .shouldHave(text("Select Your Video/Audio: Choose a video or audio file you wish to analyze. Ideally, the content should be concise; a maximum length of 3 minutes is recommended for most use cases."))
//                .shouldHave(text("Check Audio Quality: Ensure the audio in your selected file is clear. Avoid files with excessive background noise or music, as this can interfere with the analysis accuracy."))
//                .shouldHave(text("Upload for Analysis: Drag and drop your file into the designated 'analysis zone' on our platform, or use the file browser to select and upload it."))
//                .shouldHave(text("Opt for Speech-to-Text (Optional): In some instances, we offer an additional speech-to-text service. If you opt for this, it’s crucial to select the correct language spoken in the video/audio file to ensure accurate transcription and analysis."))
//                .shouldHave(text("By following these guidelines, you can effectively utilize Emotion Player Insight to gain a comprehensive emotional and verbal analysis of your video or audio content."));
    }

    public void selectEmployeeInterviewApp() {
        if (emotionalDiamondHelloPopup.is(visible)) {
            gotItButton.click();
        }
        employeeInterviewAppStartButton.click();
        pageTitle.shouldHave(text("Employee Interview"));
        descriptionImage.shouldBe(visible);
        descriptionBlock
                .shouldBe(visible)
                .shouldHave(text("Temp GPTexts Explore the potential of your data with our Discovery Reports. These reports turn JSON responses into clear visualizations, graphs and summaries. Choose your report based on your needs and use-cases. They serve two roles: simplifying data for developers and providing insights foe analysis. "))
                .shouldHave(text("Use this report to inspire your own data visualization concepts"));
        guidelinesBlock
                .shouldBe(visible)
                .shouldHave(text("All remaining dockers will cease to perform analysis at midnight tonight"))
                .shouldHave(text("You will not be able to call the Cloud API, or analyze file on the Hub"))
                .shouldHave(text("Your unused credits will be refunded within 14 business days"));
    }

    public void selectTestActivityApp() {
        if (emotionalDiamondHelloPopup.is(visible)) {
            gotItButton.click();
        }
        testActivityAppStartButton.click();
        pageTitle.shouldHave(text("Test Activity"));
        descriptionImage.shouldBe(visible);
        descriptionBlock
                .shouldBe(visible)
                .shouldHave(text("Test Description"));
        guidelinesBlock
                .shouldBe(visible)
                .shouldHave(text("Test Guidelines"));
    }

    public void checkPremiumPopup() {
        employeeInterviewAppStartButton.click();
        premiumPopup
                .shouldBe(visible)
                .shouldHave(text("Premium Service"))
                .shouldHave(text("Access premium services by adding a payment method. Your free credits will still be applicable, and you'll enjoy an extra 10% discount once you add your payment details."))
                .shouldHave(text("Note: To ensure security and validate your payment method, a small charge of 20 cents will be applied during the verification process"));
        maybeLaterButton.shouldBe(visible);
        submitPaymentMethodButton.shouldBe(visible);
        closePremiumPopupIcon.click();
    }

    public void uploadingVideoFileToAnalyze() {
        uploadFileInput.uploadFile(new File("src/main/resources/Clinton_denial.mp4"));
        uploadedFile.shouldBe(visible);
        deleteUploadedFileIcon.shouldBe(visible);
    }

    public void uploadingAudioFileToAnalyze() {
        uploadFileInput.uploadFile(new File("src/main/resources/japan.wav"));
        uploadedFile.shouldBe(visible);
        deleteUploadedFileIcon.shouldBe(visible);
    }

    public void analyzingFile() {
        uploadingPercent.shouldNotBe(visible);
        agreeWithTermsOfUseCheckbox.shouldBe(visible);
        agreeWithTermsOfUseCheckbox.click();
        analyseButton.shouldBe(visible);
        actions().moveToElement(analyseButton).perform();
        analyseButton.click();
    }

    public void checkingResultsOfAnalysis() {
        advancedInsightsAppHeader.shouldBe(visible);
        if (pageTitle.is(text("Emotional Diamond (Basic Analysis)"))) {
            pageTitle.shouldBe(visible);
        } else if (pageTitle.is(text("Emotional Diamond (Advanced Analysis)"))) {
            pageTitle.shouldBe(visible);
        }
        player.shouldBe(visible);
        if (currentEmotionalStyle.is(text("- Defensive Logical -"))) {
            currentEmotionalStyle.shouldBe(visible);
        } else if (currentEmotionalStyle.is(text("- undefined -"))) {
            currentEmotionalStyle.shouldBe(visible);
        }
        playerLvaEmotionMarks.shouldBe(visible);
        currentEmotionalStyle
                .shouldBe(visible)
                .shouldHave(text(" Current Emotional Style "));
        if (currentEmotionalStyle.is(not(text("- Defensive Logical -")))) {
            currentEmotionalStyle.shouldHave(text("- Energetic Logical -"));
        }
        registeredEmotions.shouldBe(visible);
        if (registeredEmotions.is(text("HIGH ENERGY"))) {
            registeredEmotions.shouldBe(visible);
        } else if (registeredEmotions.is(text("CALIBRATION"))) {
            registeredEmotions.shouldBe(visible);
        } else if (registeredEmotions.is(text("STRESS"))) {
            registeredEmotions.shouldBe(visible);
        }
        emotions
                .shouldBe(visible)
                .shouldHave(text("Aggressive"))
                .shouldHave(text("Hesitant"))
                .shouldHave(text("Distress"))
                .shouldHave(text("Mental Effort"));
        diamond
                .shouldBe(visible)
                .shouldHave(text("Emotional"))
                .shouldHave(text("Uneasy"))
                .shouldHave(text("Stressful"))
                .shouldHave(text("Thoughtful"))
                .shouldHave(text("Confident"))
                .shouldHave(text("Concentrated"))
                .shouldHave(text("Energetic"))
                .shouldHave(text("Passionate"));
    }

    public void checkPlayerAnalyzeResults() {
        skipForwardButton.shouldBe(visible).doubleClick().click();
        analysisChannelResultsBlock.shouldBe(visible, Duration.ofSeconds(12));
        visibleLines.shouldHave(CollectionCondition.size(playerResultsLines.size()));
        analysisPlayerResultsTags
                .shouldBe(visible)
                .shouldHave(text("Tags:"))
                .shouldHave(text("#HIGH-UNCERTAINTY\n" +
                        "#SOME-PASSION"));
    }

    public void startingNewAnalysis() {
        startNewAnalysisButton.click();
        modalLeavePageButton.shouldBe(visible);
        importantNoticeModalWindow.shouldBe(visible);
        importantNoticeModalWindow.shouldHave(text("Important Notice"));
        modalLeavePageButton.click();
    }

    public void checkDownloadButtonPopup() {
        downloadVideoIcon.shouldBe(visible);
        downloadVideoIcon.click();
        downloadVideoPopup
                .shouldBe(visible)
                .shouldHave(text("Downloading Video"))
                .shouldHave(text("Your Emotional Diamond video is on its way."))
                .shouldHave(text("You will receive a private link via email shortly."))
                .shouldHave(text("In order to protect your privacy, the link will remain active for 48 hours."));
        thankYouImage.shouldBe(visible);
        gotItButton.click();
    }

    public void checkDownloadButtonIsDisappear() {
        pageTitle
                .shouldBe(visible)
                .shouldHave(text("Emotional Diamond (Clinton_denial.mp4)"));
        downloadVideoIcon.shouldNotBe(visible);
    }

    public void checkingAccountTierDiscount() {
        pricingInfoIcon.click();
        currentAccountTierBlock
                .shouldBe(visible)
                .shouldHave(text("Your current tier"))
                .shouldHave(text("Silver"));
        nextTierBlock
                .shouldBe(visible)
                .shouldHave(text("Next account tier\n" +
                        "Gold\n" +
                        "Enjoy the best rates\n" +
                        "Gold accounts are eligible to a 20% discount rate for included Emotion Logic services.\n" +
                        "Automatic upgrade\n" +
                        "Your account and discount rates will be upgraded automatically when your monthly usage of analysis credits is over $5K."));
    }

    public void checkPricingDiscountIsNotVisible() {
        pricingInfoIcon.click();
        currentAccountTierBlock
                .shouldBe(visible)
                .shouldHave(text("Your current tier"))
                .shouldHave(text("Development"));
        totalDiscountModalWindow
                .shouldBe(visible)
                .shouldHave(text("Total discount: 0% "));
        gotItThanksButton.click();
        pricingDiscount.shouldNotBe(visible);
    }

    public void checkingLoaderPage() {
        analyzeLoader.shouldBe(visible);
        backButtonLoaderPage.shouldBe(visible);
        progressPercentage.shouldBe(visible);
        loaderTips.shouldBe(visible);
        loaderTips.shouldHave(text("WHILE WE'RE BUILDING YOUR REPORT..."));
    }

    public void offSpeechToTextButton() {
        speechToTextSwitchButton.click();
        if (backgroundNoiseInput.is(disappear)) {
            speechToTextSwitchButton.click();
        }
        backgroundNoiseInput.shouldBe(visible);
    }
    public void activateSelectionModeCheckbox() {
        if(selectionModeActiveCheckbox.is(visible)){
            selectionModeCheckbox.shouldNotBe(visible);
        }else{
            selectionModeCheckbox.click();
        }

    }
    public void onSpeechToTextButton() {
        speechToTextSwitchButton.click();
        if (backgroundNoiseInput.is(visible)) {
            speechToTextSwitchButton.click();
        }
        backgroundNoiseInput.shouldBe(disappear);
    }

    public void fillBackgroundNoiseInput(String backgroundNoise) {
        backgroundNoiseInput.sendKeys(backgroundNoise);
    }

    public void checkingSpeechToTextIsNotVisible() {
        pageTitle.shouldHave(text("Emotional Diamond (Clinton_denial.mp4)"));
        player.shouldBe(visible);
        stt.shouldNotBe(visible);
    }

    public void checkingSpeechToTextIsVisible() {
        pageTitle.shouldHave(text("Emotional Diamond (Clinton_denial.mp4)"));
        player.shouldBe(visible);
        stt.shouldBe(visible);
        stt.shouldHave(text("I did"));
    }

    public void selectingSttProviderSpeechMatics() {
        sttProviderDropdown.shouldBe(visible);
        sttProviderDropdown.click();
        speechMaticsProvider.shouldBe(visible);
        speechMaticsProvider.click();
    }

    public void selectingSttProviderDeepgram() {
        sttProviderDropdown.shouldBe(visible);
//        sttProviderDropdown.click();
        deepgramProvider.shouldBe(visible);
        sttProviderDropdown.shouldHave(text("Deepgram"));
    }

    public void selectingAudioLanguageEnglish() {
        audioLanguageDropdown.shouldBe(visible);
        audioLanguageDropdown.click();
        englishUsAudioLanguage.shouldBe(visible);
        englishUsAudioLanguage.click();
        audioLanguageDropdown.shouldHave(text("English"));
    }

    public void selectingAudioLanguageDutch() {
        audioLanguageDropdown.shouldBe(visible);
        audioLanguageDropdown.click();
        dutchAudioLanguage.shouldBe(visible);
        dutchAudioLanguage.click();
        audioLanguageText.shouldHave(text("Dutch"));
    }

    public void checkingSensitivity() {
        sensitivityDropdown.shouldBe(visible);
        sensitivityDropdown.click();
        lowSensitivity.shouldBe(visible);
        normalSensitivity.shouldBe(visible);
        highSensitivity.shouldBe(visible);
    }

    public void checkAnalysisSummaryReportIsVisible() {
        analysisSummaryReport.shouldBe(visible);
    }

    public void checkBasicAnalysisSettings() {
        speechToTextSwitchButton.shouldNotBe(visible);
        backgroundNoiseInput.shouldNotBe(visible);
        sttProviderDropdown.shouldNotBe(visible);
        audioLanguageDropdown.shouldNotBe(visible);
        sensitivityDropdown.shouldNotBe(visible);
    }

    public void checkAdvancedAnalysisSettings() {
        speechToTextSwitchButton.shouldBe(visible);
        speechToTextSwitchButton.click();
        audioLanguageDropdown.shouldBe(visible);
        backgroundNoiseInput.shouldNotBe(visible);
        sttProviderDropdown.shouldNotBe(visible);
        audioLanguageDropdown.shouldBe(visible);
        sensitivityDropdown.shouldNotBe(visible);
    }

    public void createNewActivity(String activityName, String temperature, String generalSettingsText, String reportInstructionsText, String selectorText, String descriptionText, String guidelinesText) {
        addNewActivityButton.click();
        breadcrumbsRow.shouldHave(text("New"));
        activityNameInput.sendKeys(activityName);
        pluginDropDown.click();
        lvaPlugin.click();
        clickAndClear(temperatureInput);
        temperatureInput.sendKeys(temperature);
        sensitivityDropdown.click();
        normalSensitivity.click();
        uploadFileInput.uploadFile(new File("src/main/resources/testImage.jpg"));
        generalSettingsEditIcon.click();
        instructionTextArea.sendKeys(generalSettingsText);
        pageTitle.click();
        reportInstructionsEditIcon.click();
        instructionTextArea.sendKeys(reportInstructionsText);
        pageTitle.click();
        switchTo().frame(0);
        frameTextArea.sendKeys(selectorText);
        switchTo().parentFrame();
        switchTo().frame(1);
        frameTextArea.sendKeys(descriptionText);
        switchTo().parentFrame();
        switchTo().frame(2);
        frameTextArea.sendKeys(guidelinesText);
        switchTo().parentFrame();
        checkboxPublic.click();
        saveButton.click();
        closeButton.click();
    }

    public void deleteAutomatedTestTemplate() {
        if (emotionalDiamondHelloPopup.is(visible)) {
            gotItButton.click();
        }
        automatedTestActivity.shouldBe(visible);
        automatedTestActivityEditIcon.shouldBe(visible);
        automatedTestActivityEditIcon.click();
        if (pageTitle.is(not(visible))) {
            automatedTestActivityEditIcon.click();
        }
        pageTitle.shouldHave(text("Automated test"));
        removeButton.click();
        attentionModalWindow.shouldBe(visible);
        attentionModalWindow.shouldHave(text("Attention"));
        applyButton.click();
        if (emotionalDiamondHelloPopup.is(visible)) {
            agreeWithTermsOfUseCheckbox.click();
            gotItButton.click();
        }
        advancedInsightsApp.shouldBe(visible);
        automatedTestActivity.shouldNotBe(visible);
    }

    public void checkPluginIsDisplayed() {
        if (gotItButton.is(visible)) {
            gotItButton.click();
        }
        testActivityAppEditIcon.click();
        lvaPluginDropdown
                .shouldBe(visible)
                .shouldHave(text("LVA"));
    }

    public void moveByBreadcrumbs() {
        breadcrumbsItem.shouldBe(visible);
        breadcrumbsItem.click();
    }

    public void editActivity(SelenideElement activity) {
        activity.shouldBe(visible);
        activity.click();
    }
}

