package utils;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.Keys;

import java.io.File;
import java.util.Objects;
import java.util.Random;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static specs.BaseConstant.BasicElements.SAVE_BUTTON;
import static specs.BaseConstant.FilesForAnalysis.*;
import static specs.BaseConstant.ProjectInformation.APPROVE_ACTION;
import static com.codeborne.selenide.Selenide.executeJavaScript;

public class CustomFramework {
    private static final SelenideElement pageTitle = $x("//div[@class='breadcrumbs__title']");
    private static final SelenideElement uploadFileInput = $x("//input[@type='file']");
    private static final SelenideElement selectedFileToUpload = $x("//div[@class='base-fu-uploaded']");
//    private static final SelenideElement deleteUploadedFileIcon = $x("//div[@class='base-fu-uploaded']//*[@data-name='trash-red.svg']");
    private static final SelenideElement uploadingPercent = $x("//div[@class='percent']");
    private final SelenideElement notifyWrongMessage = $x("//div[@class='badge-notify-text']");
    private final SelenideElement filterIconName = $x("//div[text()=' Name']/..//div[@class='filter-icon']");
    private final SelenideElement filterIconQuestName = $x("//div[text()=' Questionnaire Name']/..//div[@class='filter-icon']");
    private static final SelenideElement searchInput = $x("//input[@type='text']");
    private final SelenideElement startNewAnalysisButton = $x("//div[@class='base-btn'][text()='Start a New Analysis']");
    private final SelenideElement leavePageButton = $x("//div[@class='base-btn w-50 ml-2']");
    private final SelenideElement pdfIcon = $x("//*[name()='path' and contains(@d,'M28.9438 1')]");
    private final SelenideElement modelSelectionMode = $x("//span[normalize-space()='Switch to model selection mode']");
    private final SelenideElement crossButtonWarningWindow = $x("//*[name()='path' and contains(@d,'M16.2427 1')]");
    private final SelenideElement discardAnalyseButton = $x("//div[@class='base-btn w-50 base-btn-outline']");
    private final SelenideElement waitForAnalyseButton = $x("//div[@class='base-btn w-50 ml-2']");
    private final SelenideElement setHomePageIcon = $x("//div[@class='tooltip-wrapper']//*[name()='svg']");
    private final SelenideElement homePagePopUpTitle = $x("//div[contains(text(),'Home Page Settings')]");
    private final SelenideElement homePagePopUpSvg = $x("//div[@class='text-center my-3']//*[name()='svg']//*[name()='path'][1]");
    private final SelenideElement homePagePopUpDescription = $x("//div[@class='text-center']");
    private final SelenideElement applyNewHomePageButton = $x("//div[text()='Apply']");
    private final SelenideElement successfulPopUpOfNewHomePage = $x("//div[@class='badge-notify-text']");
    private final SelenideElement analyzeNowPage = $x("//div[@class='logo-elogic']//img");
    private final SelenideElement crossButtonPopUpHomePage = $x("//div[@class='modal-close']//*[name()='svg']");
    private final SelenideElement analyzeLoader = $x("//div[@class='dot white']");
    private final SelenideElement backButtonED = $x("//div[@class='base-btn base-btn-outline base-btn-middle-size']");
    private final SelenideElement backButtonFeelGpt = $x("//div[@class='base-btn base-btn-outline w-auto'][text()='Back']");
    private final SelenideElement progressPercentage = $x("//div[@class='fake-progress__percentage']");
    private final SelenideElement loaderTips = $x("//div[@class='fake-progress__tips__header']");
    private final SelenideElement vanishingText = $x("//div[@class='slide-fade-enter-active slide-fade-enter-to']");
    private final SelenideElement loaderRoot = $x("//div[@class='root']");
    private final SelenideElement loadingStageUploadingFile = $x("//div[@class='anim marker--1']");
    private static final SelenideElement randomTitle = $x("//div[@class='breadcrumbs__title']");
    private final SelenideElement loadingStageTranscribing = $x("//div[@class='anim marker--2']");
    private final SelenideElement loadingStageGenerating = $x("//div[@class='anim marker--3']");
    private static final SelenideElement keepEditedButton = $x("//div[@class='footer']//div[2]"); // button in the New Prompt Window when user switch to the new Plugin in the advisor settings
    private static final SelenideElement notificationPopupWindow = $x("//div[@class='badge-notify-text']");//div[@class='base-fu-uploaded']//*[name()='svg']
    private static final SelenideElement approveActionInput = $x("//div[@class='modal-content form project-form__modal']//input");
    private static final SelenideElement paginator = $x("//div[@class='bt-pagination']");
    private static final SelenideElement deleteUploadedFileIcon= $x("//div[@class='base-fu-uploaded']//*[name()='svg']//*[name()='path' and contains(@fill-rule,'evenodd')]");

    public static SelenideElement getTextFromPage(String text) {
        return $x(String.format("//*[text()='%s']", text));
    }

    public static void checkNotificationPopupText(String text) {
        notificationPopupWindow.shouldHave(text(text));
    }

    public static void searchByInput(String text) {
        searchInput.sendKeys(text);
    }

    public static void clickAndClear(SelenideElement element) {
        element.shouldBe(visible);
        element.click();
        sleep(1000);
        element.sendKeys(Keys.CONTROL + "A", Keys.BACK_SPACE);
        sleep(1000);
    }

    public void checkThatActivityIsExistById(SelenideElement activityID){
        activityID.shouldBe(visible);
    }

    public void checkThatActivityIsNotExistById(SelenideElement activityID){
        activityID.shouldNotBe(visible);
    }

    public void checkThatActivityIsNotExistByName(SelenideElement activityName){
        activityName.shouldNotBe(visible);
    }

    public void checkThatActivityIsExistByName(SelenideElement activityName){
        activityName.shouldBe(visible);
    }

    public static void copyAll(SelenideElement element) {
        element.click();
        element.sendKeys(Keys.CONTROL + "A");
        element.sendKeys(Keys.CONTROL + "C");
    }
    public static void uploadFile(String path) {
        uploadFileInput.uploadFile(new File(path));
        uploadingPercent.shouldNotBe(visible);
        selectedFileToUpload.shouldBe(visible);
        deleteUploadedFileIcon.shouldBe(visible);
    }

    public void checkUploadError(String fileName, String errorText, SelenideElement uploadErrorSelector) {
        uploadFileInput.uploadFile(new File(fileName));
        uploadingPercent.shouldNotBe(visible);
        selectedFileToUpload.shouldNotBe(visible);
        deleteUploadedFileIcon.shouldNotBe(visible);
        uploadErrorSelector.shouldHave(text(errorText));
    }
    private final SelenideElement saveButton = $x("//div[text()='Save']");
    private final SelenideElement closeButton = $x("//div[text()='Close']");

    public void editMinMaxLengthFields(String minValue, String maxValue, SelenideElement minFileLengthField, SelenideElement maxFileLengthField) {
        minFileLengthField.shouldBe(visible).click();

        // Use JS for clear field, because Selenide doesn't work
        executeJavaScript("arguments[0].value = ''; arguments[0].dispatchEvent(new Event('input'));", minFileLengthField);;
        minFileLengthField.setValue(minValue);

        maxFileLengthField.shouldBe(visible).click();

        // Use JS for clear field, because Selenide doesn't work
        executeJavaScript("arguments[0].value = ''; arguments[0].dispatchEvent(new Event('input'));", maxFileLengthField);;
        maxFileLengthField.setValue(maxValue);

        saveButton.click();
        closeButton.click();
    }

    public void checkUploadErrorForFileLength(String fileName, String errorText, SelenideElement uploadErrorSelector) {
        uploadFileInput.uploadFile(new File(fileName));
        uploadingPercent.shouldBe(visible);
        selectedFileToUpload.shouldBe(visible);
        deleteUploadedFileIcon.shouldBe(visible);
        uploadErrorSelector.shouldHave(text(errorText));
    }

    public void checkUploadedFileIsNotVisible() {
        uploadingPercent.shouldNotBe(visible);
        selectedFileToUpload.shouldNotBe(visible);
        deleteUploadedFileIcon.shouldNotBe(visible);
    }

    public void checkThatNotifyErrorMessageIsAppear(String notifyMessage) {
        notifyWrongMessage.shouldBe(visible);
        notifyWrongMessage.shouldHave(text(notifyMessage));
    }

    public void sortByNameFilter() {
        filterIconName.shouldBe(visible);
        filterIconName.click();
    }

    public void sortByQuestNameFilter() {
        filterIconQuestName.shouldBe(visible);
        filterIconQuestName.click();
    }

    public void checkingThatBackButtonIsWork(SelenideElement element) {
        if (pageTitle.is(text("FeelGPT - Fraud Detection"))) {
            backButtonFeelGpt.shouldBe(visible);
            backButtonFeelGpt.click();
            element.shouldBe(visible);
        } else if (backButtonED.is(visible)) {
            backButtonED.click();
            element.shouldBe(visible);
        }
    }

    public void checkingThatWarningWindowIsAppearAndWork(SelenideElement backToResultsButton) {
        pdfIcon.shouldBe(visible);
        startNewAnalysisButton.shouldBe(visible);
        startNewAnalysisButton.click();
        backToResultsButton.shouldBe(visible);
        backToResultsButton.click();
        pdfIcon.shouldBe(visible);
        startNewAnalysisButton.click();
        crossButtonWarningWindow.shouldBe(visible);
        crossButtonWarningWindow.click();
        pdfIcon.shouldBe(visible);
        startNewAnalysisButton.click();
        leavePageButton.shouldBe(visible);
        leavePageButton.click();
        modelSelectionMode.shouldBe(visible);
    }

    public static String getRandomAudioFile() {
        String[] resources = {JAPAN_AUDIO, CLINTON_MP4};
        Random random = new Random();
        int randomIndex = random.nextInt(resources.length);
        return resources[randomIndex];
    }

    public void checkingWorkOfCancelModalWindowOfAnalyzingFile(String leavePageOrStay, SelenideElement backButton) {
        backButton.shouldBe(visible);
        backButton.click();
        if (Objects.equals(leavePageOrStay, "leave")) {
            discardAnalyseButton.click();
            modelSelectionMode.shouldBe(visible);
        } else {
            waitForAnalyseButton.click();
        }
    }

    public void setNewHomePage() {
        setHomePageIcon.shouldBe(visible);
        setHomePageIcon.click();
        if (!homePagePopUpTitle.is(visible)) {
            analyzeNowPage.click();
            setHomePageIcon.click();
        }
        homePagePopUpTitle.shouldBe(visible);
        homePagePopUpSvg.shouldBe(visible);
        homePagePopUpDescription.shouldBe(visible).shouldHave(text("Set this page as your default home screen."));
        applyNewHomePageButton.click();
        successfulPopUpOfNewHomePage.shouldBe(visible).shouldHave(text("Default home page updated."));
    }

    public void cancelSetHomePage() {
        setHomePageIcon.shouldBe(visible);
        setHomePageIcon.click();
        if (!homePagePopUpTitle.is(visible)) {
            analyzeNowPage.click();
            setHomePageIcon.click();
        }
        homePagePopUpTitle.shouldBe(visible);
        crossButtonPopUpHomePage.click();
    }

    public void checkingHomePageAfterLogin(SelenideElement titleHomePage) {
        titleHomePage.shouldBe(visible);
    }

    public static void checkPageTitle(String title) {
        pageTitle
                .shouldBe(visible)
                .shouldHave(text(title));
    }

    public void checkingLoaderPage() {
        analyzeLoader.shouldBe(visible);
        progressPercentage.shouldBe(visible);
        loaderTips.shouldBe(visible);
        loaderTips.shouldHave(text("WHILE WE'RE BUILDING YOUR REPORT..."));
        vanishingText.shouldBe(visible);
        vanishingText.shouldHave(text("The most frustrating aspect of the customer service experience is automated telephone systems (IVR) and the inability to reach a live person for customer support, according to 34% of U.S. respondents"));
        loaderRoot.shouldBe(visible);
        loadingStageUploadingFile
                .shouldBe(visible)
                .shouldHave(text("UPLOADING FILE"));
        loadingStageTranscribing
                .shouldBe(visible)
                .shouldHave(text("AND EXTRACTING EMOTIONS"));
        loadingStageGenerating
                .shouldBe(visible)
                .shouldHave(text("GENERATING CONCLUSIONS"));
    }

    public static void approveAction(SelenideElement actionButton) {
        approveActionInput.sendKeys(APPROVE_ACTION);
//        if (suspend.is(visible)) {
//            suspendButton.click;
//        } else if (archive.is(visible)) {
//            archiveButton.click;
//        } else if (activate.is(visible)) {
//            activateButton.click;
//        }
        actionButton.click();
    }

    public static void checkPaginator() {
        paginator.shouldBe(visible);
    }

    @Step("Checking that button is visible and clicking it")
    public static void clickButton(SelenideElement button) {
        button.shouldBe(Condition.visible);
        button.click();
    }

    @Step("")
    public static void saveChanges() {
        clickButton(SAVE_BUTTON);
        notificationPopupWindow.shouldBe(visible);
        notificationPopupWindow.shouldNotBe(visible);
    }

    @Step("Checking that element is disappear")
    public static void checkElementIsDisappear(SelenideElement element) {
        element.shouldBe(disappear);
    }

    public static void checkButtonName(SelenideElement button, String buttonName) {
        button
                .shouldHave(text(buttonName))
                .shouldBe(visible);
    }

    private static final SelenideElement distributorListSearchInput = $x("//div[@class='base-input-container']//input");

    public static void modalSearchByInput(String text) {
        distributorListSearchInput.sendKeys(text);
    }

    public static final SelenideElement modalWindow = $x("//div[@class='modal-content form']");
    public static void checkModalWindow(String windowTitle) {
        modalWindow
                .shouldBe(visible)
                .shouldHave(text(windowTitle));//div[@class='row d-flex justify-content-end mb-4']
    }

    public static final SelenideElement textArea = $x("//textarea[@type='text']");
    public static void fillingTextArea(String text) {
        textArea.sendKeys(text);
    }

    public static void selectDropDownValue(SelenideElement dropDown, SelenideElement content) {
        dropDown.shouldBe(visible);
        dropDown.click();
        content.shouldBe(visible);
        content.click();
        if (keepEditedButton.is(visible)) {
            keepEditedButton.click();
        }
        randomTitle.click();
    }
}