package pages.projects;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static utils.CustomFramework.clickAndClear;

public class ProjectsPage {

    private final SelenideElement phoneVerificationModalWindow = $x("//div[@class='modal-content phone-verification-modal']");
    private final SelenideElement closeIconNumberVerification = $x("//div[@class='modal-close']");
    private final SelenideElement devTools = $x("//div[text()=\"Developers' Zone\"]");
    private final SelenideElement projectsSidebar = $x("//span[normalize-space()='Projects']");
    private final SelenideElement pageTitle = $x("//div[@class='breadcrumbs__title']");

    private final SelenideElement projectQwe1 = $x("//div[contains(text(),'qwe 1')]");
    private final SelenideElement projectNameInput = $x("//input[@class='base-input-control']");
    private final SelenideElement industryDropDown = $x("(//input[@class='multiselect-search'])[1]");
    private final SelenideElement telecomIndustry = $x("//li[@id='multiselect-option-telecommunications']");
    private final SelenideElement utilitiesIndustry = $x("//li[@id='multiselect-option-utilities']");
    private final SelenideElement useCaseDropDown = $x("(//input[@class='multiselect-search'])[2]");
    private final SelenideElement medicalEvaluation = $x("//li[@id='multiselect-option-psycho_evaluation']");
    private final SelenideElement otherEvaluation = $x("//li[@id='multiselect-option-other']");
    private final SelenideElement countryDropDown = $x("(//input[@class='multiselect-search'])[3]");
    private final SelenideElement switzerlandCountry = $x("//span[normalize-space()='Switzerland']");
    private final SelenideElement swedenCountry = $x("//span[normalize-space()='Sweden']");

    private final SelenideElement questionMark = $x("//div[@class='d-flex align-items-center']//*[name()='svg']");
    private final SelenideElement questionMarkModalWindow = $x("//div[@class='modal-content form']");
    private final SelenideElement questionModalWindowTitle = $x("//div[@class='title'][text()='Share anonymized data']");
    private final SelenideElement closeButton = $x("//div[text()='Close']");

    private final SelenideElement switchButton = $x("//div[@role='switch']");
    private final SelenideElement createNewProjectApplicationButton = $x("//div[contains(text(),'Create New Application')]");
    private final SelenideElement generateApiKeyButton = $x("//div[text()='Generate API key']");
    private final SelenideElement seeAllApplicationsButton = $x("//div[text()='See All']");
    private final SelenideElement paginator = $x("//div[@class='d-flex justify-content-between my-3']");

    private final SelenideElement panelButton = $x("//div[@class='pnl-buttons']");
    private final SelenideElement archiveButton = $x("//div[text()='Archive ']");
    private final SelenideElement archiveModalWindowTitle = $x("//div[contains(text(),'Project archiving')]");
    private final SelenideElement suspendButton = $x("//div[text()='Suspend ']");
    private final SelenideElement suspendModalWindowTitle = $x("//div[contains(text(),'Project suspending')]");
    private final SelenideElement activateButton = $x("//div[text()='Activate ']");
    private final SelenideElement activateModalWindowTitle = $x("//div[contains(text(),'Project activating')]");
    private final SelenideElement saveButton = $x("//div[@class='base-btn but but-save'][text()='Save ']");
    private final SelenideElement approveActionInput = $x("(//input[@type='text'])[5]");
    private final SelenideElement cancelActionButton = $x("//div[text()='No, cancel action']");
    private final SelenideElement approveArchiveButton = $x("//div[text()='Yes, archive it']");
    private final SelenideElement approveSuspendButton = $x("//div[text()='Yes, suspend it']");
    private final SelenideElement activateActionButton = $x("//div[text()='Yes, activate it']");

    private final SelenideElement applicationQwe1 = $x("//div[text()='qwe 1']");
    private final SelenideElement applicationTest = $x("//div[@class='d-flex link-btn'][normalize-space()='test']");
    private final SelenideElement dockerList = $x("//div[@class='project-docker-list']");
    private final SelenideElement dockerStatusActive = $x("//div[text()='active']");
    private final SelenideElement dockerStatusSuspended = $x("//td//div[text()='suspended']");
    private final SelenideElement applicationStatusSuspended = $x("//div[text()='suspended']");
    private final SelenideElement applicationStatusActive = $x("//div[text()='active']");
    private final SelenideElement openProjectBreadcrumbs = $x("//div[text()='Project (qwe 1)']");
    private final SelenideElement applicationArchiveModalWindowTitle = $x("//div[contains(text(),'Application archiving')]");
    private final SelenideElement applicationSuspendModalWindowTitle = $x("//div[contains(text(),'Application suspending')]");
    private final SelenideElement applicationActivateModalWindowTitle = $x("//div[contains(text(),'Application activating')]");
    private final SelenideElement applicationActionConfirmText = $x("//div[@class='attention-modal-title text-center mb-3']");
    private final SelenideElement projectModalWindowText = $x("//div[@class='text-center']");
    private final SelenideElement filterByLicenseStatus = $x("(//div[@class='filter-icon'])[7]");
    private final SelenideElement title = $x("//div[@class='title1']");
    private final SelenideElement contactCenterApplications = $x("//div[contains(text(),'Call Centers')]");
    private final SelenideElement telesalesApplication = $x("//div[contains(text(),'Call Center - Telesales')]");
    private final SelenideElement chooseThisApplicationButton = $x("//div[@class='base-btn w-auto mx-1']");
    private final SelenideElement testProjectForSuspend = $x("//div[contains(text(),'testProjectForSuspend')]");

    ElementsCollection applicationsLinkButtons = $$("div.d-flex.link-btn");
    ElementsCollection visibleLinks = applicationsLinkButtons.filter(visible);

    public void openProjectsModule() {
        if (projectsSidebar.is(disappear)) {
            devTools.click();
            projectsSidebar.click();
        }
        projectsSidebar.click();
        pageTitle.shouldBe(visible);
        pageTitle.shouldHave(text("Projects"));
    }

    public void openTestProject() {
        projectQwe1.click();
        pageTitle.shouldHave(text("Project (qwe 1)"));
    }

    public void openingTestProjectForSuspend() {
        testProjectForSuspend.click();
        pageTitle.shouldHave(text("Project (testProjectForSuspend)"));
    }

    public void checkProjectInputs(String projectName) {
        clickAndClear(projectNameInput);
        projectNameInput.sendKeys(projectName);
        industryDropDown.click();
        telecomIndustry.click();
        useCaseDropDown.click();
        medicalEvaluation.click();
        countryDropDown.click();
        switzerlandCountry.click();
        saveButton.click();
    }

    public void setupDefaultProjectInfo() {
        industryDropDown.click();
        utilitiesIndustry.click();
        useCaseDropDown.click();
        otherEvaluation.click();
        countryDropDown.click();
        swedenCountry.click();
        saveButton.click();
    }

    public void checkQuestionMark() {
        questionMark.click();
        questionMarkModalWindow.shouldBe(visible);
        questionModalWindowTitle.shouldHave(text("Share anonymized data"));
        closeButton.click();
    }

    public void checkSwitchButton() {
        switchButton.shouldBe(visible);
        switchButton.click();
    }

    public void checkCreateNewProjectApplicationButton() {
        createNewProjectApplicationButton.click();
        title.shouldBe(visible);
        title.shouldHave(text("Learn about our apps"));
        contactCenterApplications.click();
        telesalesApplication.shouldBe(visible);
        telesalesApplication.click();
        chooseThisApplicationButton.click();
        generateApiKeyButton.shouldBe(visible);
        projectsSidebar.click();
        pageTitle.shouldBe(visible);
        pageTitle.shouldHave(text("Projects"));
    }

    public void checkListOfApplications() {
        seeAllApplicationsButton.click();
        pageTitle.shouldHave(text("Applications"));
        visibleLinks.shouldHave(CollectionCondition.size(applicationsLinkButtons.size()));
        paginator.shouldBe(visible);
        projectsSidebar.click();
        pageTitle.shouldBe(visible);
        pageTitle.shouldHave(text("Projects"));
    }

    public void checkButtonPanel(String approveAction) {
        panelButton.shouldBe(visible);
        archiveButton.click();
        archiveModalWindowTitle.shouldBe(visible);
        archiveModalWindowTitle.shouldHave(text("Project archiving"));
        projectModalWindowText.shouldHave(text("Once archived, this project licenses will not be renewed and analysis will no longer be performed. This action is not reversible."));
        cancelActionButton.click();

        suspendButton.click();
        suspendModalWindowTitle.shouldBe(visible);
        suspendModalWindowTitle.shouldHave(text("Project suspending"));
        projectModalWindowText.shouldHave(text("Once suspended this project licenses will not be renewed and analysis will not be performed."));
        approveActionInput.sendKeys(approveAction);
        approveSuspendButton.click();

        activateButton.shouldBe(visible);
        activateButton.click();
        activateModalWindowTitle.shouldBe(visible);
        activateModalWindowTitle.shouldHave(text("Project activating"));
        approveActionInput.sendKeys(approveAction);
        activateActionButton.click();
        suspendButton.shouldBe(visible);
    }

    public void openTestApplication() {
        applicationTest.click();
        pageTitle.shouldHave(text("test"));
    }

    public void suspendApplicationAndActivation(String approveAction) {
        archiveButton.click();
        applicationArchiveModalWindowTitle.shouldBe(visible);
        applicationArchiveModalWindowTitle.shouldHave(text("Application archiving"));
        projectModalWindowText.shouldHave(text("Once archived, this Application licenses will not be renewed and analysis will no longer be performed. This action is not reversible."));
        cancelActionButton.click();

        suspendButton.click();
        applicationSuspendModalWindowTitle.shouldBe(visible);
        applicationSuspendModalWindowTitle.shouldHave(text("Application suspending"));
        projectModalWindowText.shouldHave(text("Once suspended, this Application licenses will not be renewed and analysis will not be performed."));
        approveActionInput.sendKeys(approveAction);
        approveSuspendButton.click();

        openProjectBreadcrumbs.click();
        applicationStatusSuspended.shouldBe(visible);

        applicationTest.click();

        activateButton.shouldBe(visible);
        activateButton.click();
        applicationActivateModalWindowTitle.shouldBe(visible);
        applicationActivateModalWindowTitle.shouldHave(text("Application activating"));
        applicationActionConfirmText.shouldHave(text("Are you sure you want to activate application test?"));
        approveActionInput.sendKeys(approveAction);
        activateActionButton.click();
        suspendButton.shouldBe(visible);
    }

    public void suspendProject(String approveAction) {
        projectQwe1.shouldBe(visible);
        projectQwe1.click();
        applicationStatusActive.shouldBe(visible);
        suspendButton.click();
        approveActionInput.sendKeys(approveAction);
        approveSuspendButton.click();
    }

    public void checkApplicationsIsSuspendedIntoSuspendedProject() {
        applicationStatusSuspended.shouldBe(visible);
        applicationStatusSuspended.shouldHave(text("suspended"));
    }

    public void activateProject(String approveAction) {
        activateButton.click();
        approveActionInput.sendKeys(approveAction);
        activateActionButton.click();
    }

    public void checkApplicationsIsActiveIntoActiveProject() {
        applicationStatusActive.shouldBe(visible);
        applicationStatusActive.shouldHave(text("active"));
    }

    public void changeProjectName(String projectName) {
        clickAndClear(projectNameInput);
        projectNameInput.sendKeys(projectName);
        saveButton.shouldBe(visible);
        saveButton.click();
    }

    public void checkActiveButton() {
        activateButton.shouldBe(visible);
        refresh();
        activateButton.shouldBe(visible);
    }

    public SelenideElement getAnalyzeNowProjectText(String text) {
        return $x(String.format("//*[text()='%s']", text));
    }

    public void checkAnalyzeNowProjectIsDisappear() {
        getAnalyzeNowProjectText("ANALYZE NOW PROJECT").shouldBe(disappear);
    }
}
