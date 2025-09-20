package pages.analyzeNow;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import java.io.File;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static utils.CustomFramework.clickAndClear;

public class AnalyzeNowPage {

    private final SelenideElement analyzeNowHelloTitle = $x("//div[@class='analyze-now-main-hello']");
    private final SelenideElement breadcrumbs = $x("//div[@class='breadcrumbs']");
    private final SelenideElement pageTitle = $x("//div[@class='breadcrumbs__title']");
    private final SelenideElement subTitle = $x("//div[@class='title1']");
    private final SelenideElement logo = $x("//div[@class='logo-elogic']");
    private final SelenideElement aboutEmotionLogic = $x("//div[text()='About Emotion Logic']/../..//div[@class='analyze-now-main__apps__list__item__body']");
    private final SelenideElement feelGptApp = $x("//div[text()='FeelGPT Advisors']/../..//div[@class='analyze-now-main__apps__list__item__body']");
    private final SelenideElement emotionalDiamondApp = $x("//div[text()='Emotional Diamond']/../..//div[@class='analyze-now-main__apps__list__item__body']");
    private final SelenideElement discoveryReportApp = $x("//div[text()='Discovery Report']/../..//div[@class='analyze-now-main__apps__list__item__body']");
    private final SelenideElement developersZoneApp = $x("(//div[@class='analyze-now-main__apps__list__item__body'])[5]");
    private final SelenideElement startNowButton = $x("//div[@class='base-btn'][text()='Start Now']");
    private final SelenideElement feelGptAdvisorsPopup = $x("//div[@class='modal-content feelgpt-advisors-modal']");
    private final SelenideElement emotionalDiamondHelloPopup = $x("//div[@class='modal-content form diamond-hello-modal']");
    private final SelenideElement discoveryReportHelloPopup = $x("//div[@class='modal-content form discovery-report-hello-modal']");
    private final SelenideElement appDescription = $x("//div[@class='analyze-now-main__apps__selected__body__description']");
    private final SelenideElement appFeatures = $x("//div[@class='analyze-now-main__apps__selected__body__features']");
    private final SelenideElement videoFrame = $x("//div[@class='analyze-now-main__apps__selected__body__video']");
    private final SelenideElement videoFramePicture = $x("//img[@alt='info']");
    private final SelenideElement gotItButton = $x("//div[text()='Got it']");
    private final SelenideElement addNewServiceButton = $x("//div[@class='analyze-now-main__apps__list__item']//div[text()='Add Service']");
    private final SelenideElement nameInput = $x("//div[text()='Name ']/../..//input[@class='base-input-control']");
    private final SelenideElement typeDropDown = $x("//div[@class='multiselect']");
    private final SelenideElement publishedType = $x("//li[@id='multiselect-option-published']");
    private final SelenideElement descriptionTextArea = $x("//body[@id='tinymce']");
    private final SelenideElement bulletTitleInput = $x("//div[text()='Bullet Title ']/../..//input");
    private final SelenideElement bulletTextArea = $x("//div[text()='Bullet Text ']/../..//textarea");
    private final SelenideElement bulletRemoveIcon = $x("//div[@class='bullet-item-remove']//*[name()='svg']");
    private final SelenideElement addNewBulletButton = $x("//div[@class='bullet-new']//*[name()='svg']");
    private final SelenideElement removeButton = $x("//div[text()='Remove']");
    private final SelenideElement closeButton = $x("//div[text()='Close']");
    private final SelenideElement saveButton = $x("//div[text()='Save']");
    private final SelenideElement notificationPopup = $x("//div[@class='badge-notify badge-notify-visible']");
    private final SelenideElement automatedTestApp = $x("//div[text()='Test Name']/../..//div[@class='analyze-now-main__apps__list__item__body']");
    private final SelenideElement comingSoonIcon = $("svg[data-name='an-coming-soon.svg']");
    private final SelenideElement leavePageButton = $x("//div[@class='base-btn w-50 ml-2']");

    public void checkAboutEmotionLogic() {
        aboutEmotionLogic.shouldBe(visible);
        aboutEmotionLogic.click();
        appDescription.shouldHave(text("Connecting emotions, voice and data, providing insightful analysis independent of tonality, language, or cultural context."));
        appFeatures
                .shouldHave(text("Business Intelligence"))
                .shouldHave(text("Advanced voice analysis to strengthen your process for improved outcomes"))
                .shouldHave(text("Affective Computing"))
                .shouldHave(text("Create an optimal product experience"))
                .shouldHave(text("Easy Integration"))
                .shouldHave(text("Bring your vision to life, with an easy API integration"))
                .shouldHave(text("Accuracy"))
                .shouldHave(text("The most accurate tool in the market, boasting a proven success rate of more than 80%"));
        videoFrame.shouldBe(visible);
    }

    public void checkFeelGptAiApp() {
        feelGptApp.shouldBe(visible);
        feelGptApp.click();
        appDescription.shouldHave(text("Actionable AI insights driven by genuine emotion detection for any use case you can imagine."));
        appFeatures
                .shouldHave(text("Content Recognition"))
                .shouldHave(text("Converting spoken words into written text in various languages"))
                .shouldHave(text("Emotion analysis"))
                .shouldHave(text("Revealing inner and deeper emotions that are not noticeable in traditional methods"))
                .shouldHave(text("AI insights"))
                .shouldHave(text("Providing valuable information derived from the analysis of data using AI techniques"));
        startNowButton.shouldBe(visible);
        videoFrame.shouldBe(visible);
        videoFramePicture.shouldBe(visible);
    }

    public void selectFeelGptAiApp() {
        actions().moveToElement(feelGptApp).perform();
        feelGptApp.click();
        startNowButton.click();
        if (feelGptAdvisorsPopup.is(visible)) {
            gotItButton.click();
        }
        breadcrumbs.shouldHave(text("Analyze Now/\n" +
                "FeelGPT Advisors: Pre-recorded file analyzers\n" +
                "FeelGPT Advisors: Pre-recorded file analyzers\n" +
                "Share Advisor\n" +
                "Add New\n" +
                "Back"));
        if (feelGptAdvisorsPopup.is(visible)) {
            gotItButton.click();
        }
    }

    public void openAnalyzeNowMainPage() {
        logo.click();
        if (leavePageButton.is(visible)) {
            leavePageButton.click();
        }
        aboutEmotionLogic.shouldBe(visible);
        feelGptApp.shouldBe(visible);
        emotionalDiamondApp.shouldBe(visible);
//        discoveryReportApp.shouldBe(visible);
        developersZoneApp.shouldBe(visible);
    }

    public void checkEmotionalDiamondApp() {
        emotionalDiamondApp.shouldBe(visible);
        emotionalDiamondApp.click();
        appDescription.shouldHave(text("Unlock real-time emotion visualization and see deeper into your media with the Emotional Diamond."));
        appFeatures
                .shouldHave(text("Visualize emotions"))
                .shouldHave(text("See emotional cues as they occur in your video or audio file"))
                .shouldHave(text("Unlock deeper insights"))
                .shouldHave(text("Access transcription, contextual insights and emotion profiles analysis"))
                .shouldHave(text("Share the Emotional Diamond"))
                .shouldHave(text("Download and share the Emotional Diamond"))
                .shouldHave(text("Developer tools"))
                .shouldHave(text("Gain access to JSON, API and Emotion Diamond source code"));
        startNowButton.shouldBe(visible);
        videoFrame.shouldBe(visible);
        videoFramePicture.shouldBe(visible);
    }

    public void selectEmotionalDiamondApp() {
        emotionalDiamondApp.click();
        startNowButton.click();
        emotionalDiamondHelloPopup.shouldBe(visible);
        gotItButton.click();
        breadcrumbs
                .shouldHave(text("Analyze Now"))
                .shouldHave(text("Emotional Diamond"));
        pageTitle.shouldHave(text("Emotional Diamond"));
    }

    public void checkDiscoveryReportApp() {
        discoveryReportApp.shouldBe(visible);
        discoveryReportApp.click();
        appDescription.shouldHave(text("Explore tailored emotion analytics reports designed to inspire visualisation concepts and reveal deep insights about your voice data."));
        appFeatures
                .shouldHave(text("Visualize emotion datasets"))
                .shouldHave(text("Transform raw data into clear visualisations, summaries and charts"))
                .shouldHave(text("Multiple use-cases"))
                .shouldHave(text("Explore what’s possible with use-case specific discovery reports"))
                .shouldHave(text("Deep emotion and risk insights"))
                .shouldHave(text("Access profound analytics to enhance decision-making"))
                .shouldHave(text("Inspire your reports and UIs"))
                .shouldHave(text("Use Discovery Reports as an inspirational launch pad for your next great product"));
//        startNowButton.shouldBe(visible);
        videoFrame.shouldBe(visible);
        videoFramePicture.shouldBe(visible);
    }

    public void selectDiscoveryReportApp() {
        discoveryReportApp.click();
        startNowButton.click();
        discoveryReportHelloPopup.shouldBe(visible);
        gotItButton.click();
        breadcrumbs
                .shouldHave(text("Analyze Now"))
                .shouldHave(text("Discovery Reports"));
        pageTitle.shouldHave(text("Discovery Reports"));
    }

    public void checkDevelopersZone() {
        developersZoneApp.shouldBe(visible);
        developersZoneApp.click();
        appDescription.shouldHave(text("Easily incorporates external applications with our technology."));
        appFeatures
                .shouldHave(text("Streamlined Integration"))
                .shouldHave(text("Efficient way to integrate reducing development time and ensuring a smooth connection"))
                .shouldHave(text("Better Functionality"))
                .shouldHave(text("Access and add additional features and data sets"))
                .shouldHave(text("Improved Efficiency"))
                .shouldHave(text("Optimizes processes, enabling faster and more automated interactions"));
        startNowButton.shouldBe(visible);
        videoFrame.shouldBe(visible);
        videoFramePicture.shouldBe(visible);
    }

    public void selectDevelopersZone() {
        developersZoneApp.click();
        startNowButton.shouldBe(visible);
        startNowButton.click();
        subTitle.shouldHave(text("Let’s get started!"));
    }

    ElementsCollection uploadFileInputs = $$("input[type='file']");
    ElementsCollection homePageEditIcons = $$("svg[data-name='edit.svg']");

    public void addNewService(String name, String description, String bulletTitle, String bulletText) {
        addNewServiceButton.click();
        nameInput.sendKeys(name);
        switchTo().frame(0);
        descriptionTextArea.shouldBe(visible);
        descriptionTextArea.sendKeys(description);
        switchTo().parentFrame();
        addNewBulletButton.click();
        bulletTitleInput.shouldBe(visible);
        bulletTitleInput.sendKeys(bulletTitle);
        bulletTextArea.sendKeys(bulletText);
        uploadFileInputs.get(0).uploadFile(new File("src/main/resources/okIcon.png"));
        uploadFileInputs.get(1).uploadFile(new File("src/main/resources/testImage.jpg"));
        uploadFileInputs.get(2).uploadFile(new File("src/main/resources/top2v.jpg"));
        saveButton.click();
        if (notificationPopup.is(disappear)) {
            saveButton.click();
        }
        notificationPopup
                .shouldBe(visible)
                .shouldHave(text("The data was successfully updated!"));
        closeButton.click();
    }

    public void checkNewServiceIsCreated() {
        automatedTestApp.shouldBe(visible);
        automatedTestApp.click();
        comingSoonIcon.shouldBe(visible);
        appDescription.shouldHave(text("Test Description"));
        appFeatures
                .shouldHave(text("Test Bullet Title"))
                .shouldHave(text("Test Bullet Text"));
    }

    public void editNewService(String description) {
        homePageEditIcons.get(0).click();
        pageTitle.shouldHave(text("Test Name"));
        typeDropDown.click();
        publishedType.click();
        switchTo().frame(0);
        clickAndClear(descriptionTextArea);
        descriptionTextArea.shouldBe(visible);
        descriptionTextArea.sendKeys(description);
        switchTo().parentFrame();
        bulletRemoveIcon.click();
        saveButton.click();
        if (notificationPopup.is(disappear)) {
            saveButton.click();
        }
        notificationPopup
                .shouldBe(visible)
                .shouldHave(text("The data was successfully updated!"));
        closeButton.click();
    }

    public void checkNewServiceIsChanged() {
        automatedTestApp.shouldBe(visible);
        automatedTestApp.click();
        comingSoonIcon.shouldNotBe(visible);
        appDescription.shouldHave(text("Edit Test Description"));
        appFeatures
                .shouldNotHave(text("Test Bullet Title"))
                .shouldNotHave(text("Test Bullet Text"));
    }

    public void deleteCreatedService() {
        homePageEditIcons.get(0).click();
        pageTitle.shouldHave(text("Test Name"));
        removeButton.click();
        automatedTestApp.shouldNotBe(visible);
        notificationPopup
                .shouldBe(visible)
                .shouldHave(text("The data was successfully updated!"));
    }

    public void checkEmotionalDiamondPopupIsDisappear() {
        emotionalDiamondApp.click();
        startNowButton.click();
        pageTitle.shouldHave(text("Emotional Diamond"));
        emotionalDiamondHelloPopup.shouldNotBe(visible);
    }

    public void checkFeelGptPopupIsDisappear() {
        feelGptApp.click();
        startNowButton.click();
        pageTitle.shouldHave(text("FeelGPT - Advisors"));
        feelGptAdvisorsPopup.shouldNotBe(visible);
    }

    public void checkDiscoveryReportPopupIsDisappear() {
        discoveryReportApp.click();
        startNowButton.click();
        pageTitle.shouldHave(text("Discovery Reports"));
        discoveryReportHelloPopup.shouldNotBe(visible);
    }

    private final SelenideElement phoneStrip = $x("//div[@class='phone-strip']");
    private final SelenideElement claimMoneyButton = $x("//div[@class='base-btn base-btn-middle-size text-nowrap w-auto']");
    private final SelenideElement phoneNumberVerificationModal = $x("//div[@class='modal-content phone-verification-modal']");
    private final SelenideElement closeIconPhoneNumberVerification = $x("//div[@class='modal-close']//*[name()='svg']");

    public void checkPhoneStrip() {
        phoneStrip.shouldBe(visible);
        claimMoneyButton.click();
        phoneNumberVerificationModal.shouldBe(visible);
        closeIconPhoneNumberVerification.click();
    }
}
