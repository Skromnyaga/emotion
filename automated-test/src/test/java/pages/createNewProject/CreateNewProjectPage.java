package pages.createNewProject;

import com.codeborne.selenide.SelenideElement;
import utils.CustomFramework;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static specs.BaseConstant.NotificationPopupText.DATA_UPDATED_SUCCESSFULLY;
import static utils.CustomFramework.approveAction;
import static utils.CustomFramework.clickAndClear;

public class CreateNewProjectPage {
    private final SelenideElement pageTitle = $x("//div[@class='breadcrumbs__title']");
    private final SelenideElement developmentTools = $x("//div[text()=\"Developers' Zone\"]");
    private final SelenideElement projectsModule = $x("//span[normalize-space()='Projects']");
    private final SelenideElement createNewProjectButton = $x("//span[normalize-space()='Create New Project']");
    private final SelenideElement projectNameInput = $x("//input[@placeholder='Project Name Example']");
    private final SelenideElement continueButton = $x("//div[@class='base-btn btn-save']");
    private final SelenideElement gotItButton = $x("//div[@class='base-btn mx-auto']");
    private final SelenideElement projectTemplatesCC = $x("//div[contains(text(),'Call Centers')]");
    private final SelenideElement projectCCTelesales = $x("//div[contains(text(),'Call Center - Telesales')]");
    private final SelenideElement descriptionText = $x("//h1[normalize-space()='H1 test']");
    private final SelenideElement descriptionTemplates = $x("//div[contains(text(),'Description')]");
    private final SelenideElement datasetsTemplates = $x("//div[contains(text(),'Datasets')]");
    private final SelenideElement datasetsText = $x("//div[@class='datasets-overlay']");
    private final SelenideElement chooseThisApplicationButton = $x("//div[@class='base-btn w-auto mx-1']");
    private final SelenideElement generateAPIKeyButton = $x("//div[@class='base-btn mx-auto']");
    private final SelenideElement archiveProjectButton = $x("//div[@class='base-btn but but-del']");
    private final SelenideElement applyButton = $x("//div[@class='base-btn mr-2 delete-btn']");
    private final SelenideElement addIPButton = $x("//a[normalize-space()='Restrict Access by IP Address (0)']");
    private final SelenideElement addIPButton2 = $x("//a[normalize-space()='Restrict Access by IP Address (2)']");
    private final SelenideElement ipInput = $x("//div[@class='base-input w-25 me-3']//input[@type='text']");
    private final SelenideElement nameIPInput = $x("//div[@class='base-input flex-grow-1']//input[@type='text']");
    private final SelenideElement addIPIcon = $x("//div[@class='btn-add-ip ms-2 mb-1']");
    private final SelenideElement addMyIPButton = $x("//a[normalize-space()='Add My IP']");
    private final SelenideElement createdMyIPText = $x("//td[normalize-space()='My IP']");
    private final SelenideElement createdCustomIPText = $x("//td[normalize-space()='Test 001 My IP Name']");
    private final SelenideElement deleteIPIcon = $x("//tr[1]//td[3]//div[1]");
    private final SelenideElement commentInput = $x("//input[@class='base-input-control'][@maxlength='120']");
    private final SelenideElement notifyWindowUpdate = $x("//div[@class='badge-notify-text']");
    private final SelenideElement dockerTutorialButton = $x("//div[@class='base-btn w-100']");
    private final SelenideElement cloudApiTutorialButton = $x("//div[text()='Cloud API Tutorial']");
    private final SelenideElement createdProject = $x("(//div[text()='Test 001'])[1]");
    private final SelenideElement projectApplications = $x("//div[text()='Applications']");
    private final SelenideElement createNewApplicationButton = $x("//div[contains(text(),'Create New Application')]");
    private final SelenideElement nameOfApplicationInput = $x("(//input[@type='text'])[1]");
    private final SelenideElement createdApplication = $x("//div[contains(text(),'Test 002')]");
    private final SelenideElement archiveApplicationButton = $x("//div[@class='base-btn but but-del']");
    private final SelenideElement seatsInput = $x("(//input[@type='number'])[1]");
    private final SelenideElement testsPerDayInput = $x("//input[@type='number']");
    private final SelenideElement invalidMaxValueText = $x("//div[@class='base-input-error']");
    private final SelenideElement testArchivedApplication = $x("//div[contains(text(),'Test Test Test Test Test')]");
    private final SelenideElement closeButton = $x("//div[text()='Close']");
    private final SelenideElement approveActionInput = $x("//div[@class='modal-content form project-form__modal']//input");
    private final SelenideElement documentationPageTitle = $x("//div[text()='Emotion Logic Knowledge']");
    private final SelenideElement documentationLogo = $x("//a[@class='logo']");
    private final SelenideElement statusArchived = $x("//div[@class='status-badge status-badge__red']");
    private final SelenideElement notificationIconApplicationType = $x("(//*[name()='svg'][@class='icon-info pad'])[1]");
    private final SelenideElement notificationIconDockerDeployment = $x("(//*[name()='svg'][@class='icon-info pad'])[2]");
    private final SelenideElement notificationIconSpeechToText = $x("(//*[name()='svg'][@class='icon-info pad'])[3]");
    private final SelenideElement notificationIconAnonData = $x("(//*[name()='svg'][@data-name='info-circle.svg'])[5]");
    private final SelenideElement notificationIconComment = $x("(//*[name()='svg'][@data-name='info-circle.svg'])[6]");
    private final SelenideElement notificationPopupAppType = $x("(//div[@class='popper'])[1]");
    private final SelenideElement notificationPopupDockerDeployment = $x("(//div[@class='popper'])[2]");
    private final SelenideElement notificationPopupSpeechToText = $x("(//div[@class='popper'])[3]");
    private final SelenideElement notificationPopupAnonData = $x("(//div[@class='popper'])[5]");
    private final SelenideElement notificationPopupComment = $x("(//div[@class='popper'])[6]");
    private final SelenideElement testProject = $x("//div[contains(text(),'test 1379')]");
    private final SelenideElement currentStepSecond = $x("//div[@class='step step-current']");
    private final SelenideElement howToSelectApplicationBlock = $x("//div[@class='txt']");
    private final SelenideElement hrSecurityVettingProjectTemplate = $x("//div[contains(text(),'HR & Security vetting')]");
    private final SelenideElement humanResourcesApplication = $x("//div[@class='app-type-item__text'][normalize-space()='Human Resources']");
    private final SelenideElement permissionUpgradeModalWindow = $x("//div[@class='modal-content onboarding-perm-request']");
    private final SelenideElement applicationsDropDown = $x("//div[@class='multiselect']");
    private final SelenideElement submitButton = $x("//div[text()='Submit']");
    private final SelenideElement industryTextArea = $x("(//textarea[@type='text'])[1]");
    private final SelenideElement intendedUseTextArea = $x("(//textarea[@type='text'])[2]");
    private final SelenideElement gotItThanksButton = $x("//div[text()='Got it, thanks!']");
    private final SelenideElement notificationWindow = $x("//div[@class='badge-notify-text']");
    private final SelenideElement dockerDeploymentPricingBlock = $x("//div[@class='ddt docker empty mt-2']");
    private final SelenideElement dockerDiscountIcon = $x("//div[@class='ddt docker empty mt-2']//div[@class='pricing-discount--info']");
    private final SelenideElement cloudApiDeploymentPricingBlock = $x("//div[@class='ddt cloud empty mt-2']");
    private final SelenideElement cloudApiDiscountIcon = $x("//div[@class='ddt cloud empty mt-2']//div[@class='pricing-discount--info']");
    private final SelenideElement discountModalWindow = $x("//div[@class='modal-content ad-modal']");
    private final SelenideElement dockerHrpProject = $x("//div[@class='d-flex link-btn'][text()='dockerHRPtest']");
    private final SelenideElement testProjectWithArchivedApplication = $x("//div[contains(text(),'Test Project with Archived Application')]");
    private final SelenideElement testApplicationComingSoonIcon = $x("//div[text()='Call Center - Standard']/..//*[name()='svg'][@data-name='comingsoon.svg']");
    private final SelenideElement dockerPricingBlock = $x("(//div[@class='pricing'])[1]");
    private final SelenideElement dockerPricingDetails = $x("(//div[@class='pricing'])[1]//div[@class='pricing-details-i'][2]");
    private final SelenideElement cloudPricingBlock = $x("(//div[@class='pricing'])[2]");
    private final SelenideElement applicationDatasetsTab = $x("//div[@class='base-tab']//div[text()='Datasets']");
    private final SelenideElement testDatasetDiamondEmotions = $x("(//div[@class='dataset-box'])[1]");
    private final SelenideElement testDatasetRiskPlayer = $x("(//div[@class='dataset-box'])[2]");

    public void createNewTestProjectWithTestAppType(String projectTitle, SelenideElement projectTemplate, SelenideElement applicationTemplate) {
        projectNameInput.sendKeys(projectTitle);
        continueButton.click();
        projectTemplate.shouldBe(visible);
        projectTemplate.click();
        applicationTemplate.shouldBe(visible);
        applicationTemplate.click();
    }

    public void checksTestProjectStatusAndPricing() {
        testApplicationComingSoonIcon.shouldBe(visible);
        dockerPricingBlock.shouldBe(visible);
        dockerPricingDetails
                .shouldHave(text("List Pricing"))
                .shouldHave(text("$0.4"))
                .shouldHave(text("/test"));
//        cloudPricingBlock
//                .shouldBe(visible)
//                .shouldHave(text("$0.4"));
    }

    public void checkDatasetsIsDisplayed() {
        applicationDatasetsTab.click();
        testDatasetDiamondEmotions.shouldBe(visible);
        testDatasetRiskPlayer.shouldBe(visible);
    }

    public void checkDatasetsIsNotDisplayed() {
        applicationDatasetsTab.click();
        testDatasetDiamondEmotions.shouldNot(visible);
        testDatasetRiskPlayer.shouldNot(visible);
    }

    public void creatingNewProject(String projectTitle) {
        projectNameInput.sendKeys(projectTitle);
        continueButton.shouldHave(text("Next"));
        continueButton.click();
        if (gotItButton.isDisplayed()) {
            gotItButton.click();
        }
        continueButton.shouldHave(text("Save"));
        projectTemplatesCC.shouldHave(text("Call Centers"));
        projectTemplatesCC.click();
        projectCCTelesales.click();
    }

    public void checkDescriptionText(){
        descriptionTemplates.click();
        descriptionText.shouldBe(visible);
        descriptionText.shouldHave(text("H1 test"));
    }

    public void checkDatasetsText() {
        datasetsTemplates.click();
        datasetsText.shouldBe(visible);
    }

    public void creatingRestrictIP(String myIP, String myIPName) {
        sleep(2000);
        addIPButton.click();
        ipInput.sendKeys(myIP);
        nameIPInput.sendKeys(myIPName);
        addIPIcon.click();
        addMyIPButton.click();
        closeButton.click();
    }

    public void checkRestrictIP() {
        addIPButton2.click();
        createdMyIPText.shouldBe(visible);
        createdCustomIPText.shouldBe(visible);
        createdMyIPText.shouldHave(text("My IP"));
        createdCustomIPText.shouldHave(text("Test 001 My IP Name"));
    }

    public void deleteCreatedIP() {
        deleteIPIcon.doubleClick();
        closeButton.click();
    }

    public void chooseApplication() {
        if (gotItButton.isDisplayed()) {
            gotItButton.click();
        }
        chooseThisApplicationButton.click();
    }

    public void checkingDockerDeploymentPricing() {
        dockerDeploymentPricingBlock
                .shouldBe(visible)
                .shouldHave(text("Docker Deployment Pricing"))
                .shouldHave(text("Analysis Units"))
                .shouldHave(text("Day"))
                .shouldHave(text("List Pricing"))
                .shouldHave(text("$1/day"))
                .shouldHave(text("Your Pricing"))
                .shouldHave(text("$0.5/day"))
                .shouldHave(text("Est. Price"))
                .shouldHave(text("$10/day"))
                .shouldHave(text("-50%"));
        dockerDiscountIcon.click();
        discountModalWindow
                .shouldBe(visible)
                .shouldHave(text("Account Discounts"))
                .shouldHave(text("Your current tier"))
                .shouldHave(text("Basic"))
                .shouldHave(text("Next account tier"))
                .shouldHave(text("Silver"));
        gotItThanksButton.click();
        discountModalWindow.shouldNotBe(visible);
    }

    public void checkingCloudApiDeploymentPricing() {
        cloudApiDeploymentPricingBlock
                .shouldBe(visible)
                .shouldHave(text("Cloud API Deployment Pricing"))
                .shouldHave(text("Analysis Units"))
                .shouldHave(text("Min"))
                .shouldHave(text("List Pricing"))
                .shouldHave(text("$0.2/min"))
                .shouldHave(text("Your Pricing"))
                .shouldHave(text("$0.1/min"))
                .shouldHave(text("-50%"));
        cloudApiDiscountIcon.click();
        discountModalWindow
                .shouldBe(visible)
                .shouldHave(text("Account Discounts"))
                .shouldHave(text("Your current tier"))
                .shouldHave(text("Basic"))
                .shouldHave(text("Next account tier"))
                .shouldHave(text("Silver"));
        gotItThanksButton.click();
        discountModalWindow.shouldNotBe(visible);
    }

    public void checkPopup() {
        generateAPIKeyButton.click();
        notifyWindowUpdate.shouldBe(visible);
        notifyWindowUpdate.shouldHave(text("The data was successfully updated!"));
    }

    public void deleteCreatedProject() {
        if (projectsModule.is(disappear)) {
            developmentTools.click();
        }
        projectsModule.click();
        createdProject.click();
        archiveProjectButton.click();
        approveAction(applyButton);
        createdProject.shouldNotBe(visible);
        refresh();
        if (projectsModule.is(disappear)) {
            developmentTools.click();
        }
        projectsModule.click();
    }

    public void generateApiKey() {
        generateAPIKeyButton.click();
    }

    public void creatingNewApplicationIntoProject(String applicationTitle, String comment) {
        projectsModule.click();
        createdProject.shouldBe(visible);
        createdProject.click();
        createNewApplicationButton.click();
//        clickAndClear(nameOfApplicationInput);
        projectTemplatesCC.click();
        projectCCTelesales.click();
        chooseThisApplicationButton.click();
        clickAndClear(nameOfApplicationInput);
        nameOfApplicationInput.sendKeys(applicationTitle);
//        applicationTypeDropDown.click();
//        applicationTelesalesType.click();
        commentInput.sendKeys(comment);
        generateAPIKeyButton.click();
        notificationWindow.shouldNotBe(visible);
    }

    public void checkCreatedApplication() {
        projectsModule.click();
        createdProject.shouldBe(visible);
        createdProject.click();
        if (createdApplication.is(disappear)) {
            refresh();
        }
        createdApplication.shouldBe(visible);
        createdApplication.shouldHave(text("Test 002"));
    }

    public void deleteCreatedApplication() {
        if (projectsModule.is(disappear)) {
            developmentTools.click();
        }
        projectsModule.click();
        if (createdProject.is(disappear)) {
            refresh();
        }
        createdProject.shouldBe(visible);
        createdProject.click();
        createdApplication.shouldBe(visible);
        createdApplication.click();
        archiveApplicationButton.shouldBe(visible);
        archiveApplicationButton.click();
        approveAction(applyButton);
        statusArchived.shouldBe(visible);
        refresh();
        if (projectsModule.is(disappear)) {
            developmentTools.click();
        }
        projectsModule.click();
        createdProject.click();
        projectApplications.click();
    }

    public void openingDockerHrpApplication() {
        dockerHrpProject.click();
        pageTitle.shouldHave(text("Project (dockerHRPtest)"));
        dockerHrpProject.click();
        pageTitle.shouldHave(text("dockerHRPtest"));
    }

    public void changeMaxConcurrentSeats(String validValue, String secondValidValue, String invalidValue) {
        clickAndClear(seatsInput);
        seatsInput.sendKeys(secondValidValue);
        generateAPIKeyButton.click();
        CustomFramework.checkNotificationPopupText(DATA_UPDATED_SUCCESSFULLY);
        clickAndClear(seatsInput);
        seatsInput.sendKeys(validValue);
        generateAPIKeyButton.click();
        CustomFramework.checkNotificationPopupText(DATA_UPDATED_SUCCESSFULLY);
        clickAndClear(testsPerDayInput);
        testsPerDayInput.sendKeys(invalidValue);
        generateAPIKeyButton.click();
        invalidMaxValueText.shouldBe(visible);
        invalidMaxValueText.shouldHave(text("Min value - 10"));
    }

    public void createProjectWithoutCountry(String projectTitle) {
        createNewProjectButton.click();
        projectNameInput.sendKeys(projectTitle);
        continueButton.click();
        if (gotItButton.isDisplayed()) {
            gotItButton.click();
        }
        projectTemplatesCC.click();
        projectCCTelesales.click();
        chooseThisApplicationButton.click();
        generateAPIKeyButton.click();
    }

    public void checkCreatedProjectWithoutCountry() {
        projectsModule.click();
        createdProject.shouldBe(visible);
        createdProject.shouldHave(text("Test 001"));
    }

    public void openArchivedApplication() {
        testProjectWithArchivedApplication.click();
        pageTitle.shouldHave(text("Project (Test Project with Archived Application)"));
        testArchivedApplication.click();
        pageTitle.shouldHave(text("Application Archived"));
    }

    public void checkTutorialButtonsRedirect() {
        dockerTutorialButton.click();
        switchTo().window(1);
        documentationPageTitle.shouldHave(text("Emotion Logic Knowledge"));
        documentationLogo.click();
        switchTo().window(0);
        cloudApiTutorialButton.shouldBe(visible);
        cloudApiTutorialButton.click();
        switchTo().window(2);
        documentationPageTitle.shouldHave(text("Emotion Logic Knowledge"));
    }
    public void mouseOverApplicationTypeNotificationIcon() {
        actions().moveToElement(notificationIconApplicationType).build().perform();
        notificationPopupAppType.shouldBe(visible);
        notificationPopupAppType.shouldHave(text("Changed your mind? Navigate back to the previous screen and select a different application type."));
        actions().moveToElement(notificationIconDockerDeployment).build().perform();
        notificationPopupDockerDeployment.shouldBe(visible);
        notificationPopupDockerDeployment.shouldHave(text("This indicates your budgeting forecast for the maximum number of tests to be performed in a day."));
        actions().moveToElement(notificationIconSpeechToText).build().perform();
        notificationPopupSpeechToText.shouldBe(visible);
        notificationPopupSpeechToText.shouldHave(text("Add speech to text translation"));
        actions().moveToElement(notificationIconAnonData).build().perform();
        notificationPopupAnonData.shouldBe(visible);
        notificationPopupAnonData.shouldHave(text("Sharing anonymized data helps us to provide you with even more insights. "));
        notificationIconAnonData.click();
        actions().moveToElement(notificationIconComment).build().perform();
        notificationPopupComment.shouldBe(visible);
        notificationPopupComment.shouldHave(text("Note down useful info about this application. Notes you add here will appear in your applications table"));
    }

    public void openNewApplicationTemplatesIntoProject() {
        projectsModule.click();
        testProject.click();
        createNewApplicationButton.click();
        currentStepSecond.shouldHave(text("2"));
        projectNameInput.shouldNotBe(visible);
    }

    public void checkTextBlockIsDisplayed() {
        howToSelectApplicationBlock.shouldBe(visible);
        projectTemplatesCC.click();
        projectCCTelesales.click();
        descriptionText.shouldBe(visible);
        descriptionText.shouldHave(text("H1 test"));
        projectTemplatesCC.click();
        howToSelectApplicationBlock.shouldBe(visible);
        howToSelectApplicationBlock.shouldHave(text("This is where you select the Emotion Logic application that's most suitable for your use-case.\n" +
                "Each of the use-case specific applications is comprised of a collection of datasets.\n" +
                "Each dataset is a bundle of parameters that appear in the JSON responses of the respective applications."));
    }

    public void createApplicationWithoutPermissionLvl(String projectTitle) {
        createNewProjectButton.click();
        nameOfApplicationInput.sendKeys(projectTitle);
        continueButton.click();
        hrSecurityVettingProjectTemplate.click();
        humanResourcesApplication.click();
        chooseThisApplicationButton.click();
    }

    public void checkPermissionUpgradeWindowIsDisplayed() {
        permissionUpgradeModalWindow.shouldBe(visible);
        applicationsDropDown.shouldBe(visible);
    }

    public void checkPermissionUpgradeModalWindowErrorText() {
        submitButton.click();
        CustomFramework.getTextFromPage("This field is required!");
    }

    public void fillTextAreasInPermissionUpgradeModalWindow(String textAreaData) {
        industryTextArea.sendKeys(textAreaData);
        intendedUseTextArea.sendKeys(textAreaData);
        submitButton.click();
        gotItThanksButton.click();
    }
}