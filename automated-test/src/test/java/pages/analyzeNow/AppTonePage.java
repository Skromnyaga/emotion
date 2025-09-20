package pages.analyzeNow;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.Keys;
import utils.CustomFramework;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class AppTonePage extends CustomFramework {

    private final SelenideElement pageTitle = $x("//div[@class='breadcrumbs__title']");
    private final SelenideElement historyTab = $x("//div[contains(text(),'History')]");
    private final SelenideElement refreshButton = $x("//div[@class='base-btn base-btn-outline base-btn-icon-square base-btn-middle-size']//*[name()='svg']");
    private final SelenideElement questionnairesManagementTab = $x("//div[contains(text(),'Questionnaires Management')]");
    private final SelenideElement reportSearchInput = $x("//input[@type='text']");
    private final SelenideElement createNewQuestionnaireButton = $x("//div[@class='base-btn w-auto btn-header']");
    private final SelenideElement saveButton = $x("//div[@class='base-btn w-auto']");
    private final SelenideElement modalWindow = $x("//div[contains(text(),'Send to Customer')]");
    private final SelenideElement nameSendToCustomerInput = $x("//div[@class='base-input col mb-3']//input[@type='text']");
    private final SelenideElement phoneNumberSendToCustomerInput = $x("//input[@class='vti__input vti__phone']");
    private final SelenideElement modalSendButtonSendToCustomer = $x("//div[@class='base-btn flex-grow-1']");
    private final SelenideElement closeButtonSendToCustomer = $x("//div[@class='base-btn base-btn-outline flex-grow-1']");
    private final SelenideElement aTestQuestionnaire = $x("//div[@data-test-id='d555b7e1-0357-4e25-97e5-cbdfc029a026']//div[@class='an__footer__hidden']");

    private final SelenideElement sendButtonAtest = $x("//div[@id='apptone_questionnaires_send_atest']");
    private final SelenideElement threeDotsButton = $x("//div[@class='menu align-self-center']//*[name()='svg']");
    private final SelenideElement copyToMyQuestionnaireButtonPublick = $x("//div[@id='apptone_templates_copy_publick']");
    private final SelenideElement paginator = $x("//div[@class='bt-pagination']");
    private final SelenideElement nameInputQuestionnaire = $x("//div[@class='row mb-3']//div[1]//div[1]//label[1]//input[1]");
    private final SelenideElement descriptionTextAreaQuestionnaire = $x("//textarea[@type='text']");
    private final SelenideElement retryMessageQuestionnaire = $x("//div[text()='Retry Message ']/../..//textarea[@type='text']");
    private final SelenideElement errorText = $x("//div[@class='base-input-error-text']");
    private final SelenideElement settingsTab = $x("//div[contains(text(),'Settings')]");
    private final SelenideElement questionnarieGeneralDescription = $x("//div[@class='questionnaires_management__info']");
    private final SelenideElement questionnarieSearch = $x("//input[@type='text']");
    private final SelenideElement questionnarieCategories = $x("//div[@class='flex-grow-1']");
    private final SelenideElement questionnarieTestActivity = $x("//div[@data-test-id='d555b7e1-0357-4e25-97e5-cbdfc029a026']");
    private final SelenideElement closingMessageArea = $x("//div[@class='base-input position-relative']//textarea[@type='text']");
    private final SelenideElement reportInstructionsArea = $x("//textarea[@id='txtFeelGptInstruction']");
    private final SelenideElement temperatureNumber = $x("//input[@type='number']");
    private final SelenideElement imageTitle = $x("//div[@class='base-input w-100 txt-editor position-relative']//textarea[@type='text']");
    private final SelenideElement topicTab = $x("//div[contains(text(),'Topics & Questions')]");
    private final SelenideElement gptTab = $x("//div[contains(text(),'GPT Instructions')]");
    private final SelenideElement  generalTab = $x("//div[contains(text(),'General')]");
    private final SelenideElement  topicTextArea = $x("//input[@class='autocomplete-editor__input']");
    private final SelenideElement  myQuestionnaireTab = $x("//div[contains(text(),'My Questionnaires')]");
    private final SelenideElement  templatesTab = $x("//div[contains(text(),'Templates')]");
    private final SelenideElement  archiveToggle = $x("//span[@class='toggle-label']");
    private final SelenideElement  deleteActivityButton = $x("//div[@class='base-btn delete-btn w-auto']");
    private final SelenideElement  confirmDeletionOfActivityButton = $x("//div[@class='base-btn']");
    private final SelenideElement  archiveButton = $x("//div[@class='base-btn delete-btn w-auto']");
    private final SelenideElement  confirmArchiveButton = $x("//div[@class='base-btn']");
    private final SelenideElement  restoreButton = $x("//div[@class='base-btn restore-btn w-auto d-flex gap-2']");
    private final SelenideElement  confirmRestoreButton = $x("//div[@class='base-btn']");
    private final SelenideElement  customToggleOff = $x("//span[@class='toggle-handle toggle-handle-off']"); // That is mean that toggle is disable
    private final SelenideElement  authorizationTokenField = $x("//input[@type='password']");
    private final SelenideElement  accountSidField = $x("//div[3]//div[2]//div[1]//label[1]//input[1]");
    private final SelenideElement  saveButtonSettingsTab = $x("//div[@class='base-btn w-auto']");
    private final SelenideElement  authField = $x("//span[normalize-space()='Authorization Token']");
    private final SelenideElement  senderField = $x("//div[3]//div[1]//div[1]//label[1]//input[1]");
    private final SelenideElement  requiredErrorText = $x("//div[contains(text(),'This field is required!')]");
    private final SelenideElement  invalidPhoneNumberErrorText = $x("//div[contains(text(),'Invalid Phone Number')]");
    private final SelenideElement  successWindowAfterCopyTemplate = $x("//div[@class='badge-notify-text']");

    public void checkingQuestionnairesTabs() {
        historyTab.shouldBe(visible);
        questionnairesManagementTab.shouldBe(visible);
        settingsTab.shouldBe(visible);
        createNewQuestionnaireButton.shouldBe(visible);
    }

    public void checkingValidationOnTheSettingsTabFields(String sender, String authorizationToken, String accountSid) {
        //check validation for sender field
        settingsTab.shouldBe(visible).click();
        sleep(2000);
        customToggleOff.shouldBe(visible).click();
        senderField.shouldBe(visible);
        authorizationTokenField.doubleClick().sendKeys(authorizationToken);
        accountSidField.sendKeys(accountSid);
        saveButtonSettingsTab.click();
        requiredErrorText.shouldBe(visible);
        //check validation for auth field
        authorizationTokenField.sendKeys(Keys.BACK_SPACE);
        authField.shouldBe(visible);
        senderField.sendKeys(sender);
        saveButtonSettingsTab.click();
        requiredErrorText.shouldBe(visible);
        //check validation for account sid field
        accountSidField.sendKeys(Keys.BACK_SPACE);
        accountSidField.shouldBe(visible);
        authorizationTokenField.sendKeys(authorizationToken);
        saveButtonSettingsTab.click();
        requiredErrorText.shouldBe(visible);
        //refresh the page to make sure that all fields is empty
        Selenide.refresh();
        customToggleOff.shouldBe(visible);
        senderField.shouldBe(visible);
        authField.shouldBe(visible);
        accountSidField.shouldBe(visible);
    }

    public void openMyQuestionnaireTab(){
        myQuestionnaireTab.shouldBe(visible);
        myQuestionnaireTab.click();
    }

    public void openTemplatesTab(){
        templatesTab.shouldBe(visible);
        templatesTab.click();
        archiveToggle.shouldNotBe(visible);
    }

    public void checkThatUserOnTheTemplatesTab(){
        archiveToggle.shouldNotBe(visible);
    }

    public void checkThatUserOnTheMyQuestionnaireTab(){
        archiveToggle.shouldBe(visible);
    }

    public void copieTemplate(SelenideElement activityID) {
        copyToMyQuestionnaireButtonPublick.shouldBe(visible).click();
        successWindowAfterCopyTemplate.shouldBe(visible);
    }

    public void deleteTemplate() {
        deleteActivityButton.shouldBe(visible);
        deleteActivityButton.click();
        confirmDeletionOfActivityButton.shouldBe(visible);
        confirmDeletionOfActivityButton.click();
    }

    public void archiveTemplate() {
        archiveButton.shouldBe(visible);
        archiveButton.click();
        confirmArchiveButton.shouldBe(visible);
        confirmArchiveButton.click();
    }

    public void restoreTemplateFromArchive(SelenideElement activity, SelenideElement editIconId) {
        threeDotsButton.shouldBe(visible).click();
        editIconId.click();
        restoreButton.shouldBe(visible).click();
        confirmRestoreButton.shouldBe(visible).click();
    }

    public void clickOnArchiveToggle() {
        archiveToggle.shouldBe(visible);
        archiveToggle.click();
    }

    public void openHistoryTab() {
        historyTab.click();
        refreshButton.shouldBe(visible);
        //resetFilterButtonActive.shouldBe(visible).click();
    }

    public void checkingHistoryTab() {
        questionnairesManagementTab.shouldBe(visible);
        reportSearchInput.shouldBe(visible);
        refreshButton.shouldBe(visible);
        paginator.shouldBe(visible);
    }

    public void checkingQuestionnairesManagementTabTable() {
        questionnarieCategories.shouldBe(visible);
        archiveToggle.shouldBe(visible);
        questionnarieTestActivity.shouldBe(visible);
        questionnarieSearch.shouldBe(visible);
        questionnarieGeneralDescription.shouldBe(visible);
    }

    public void openQuestionnarieTab() {
        questionnairesManagementTab.click();
    }

    public void clickEditIcon(SelenideElement editIconId, SelenideElement activityID) {
        threeDotsButton.shouldBe(visible).click();
        editIconId.click();
    }

    public void checkNameAndDescriptionOfEditedSurvey(String editQuestName, String editQuestDescription) {
        questionnarieTestActivity.shouldHave(text(editQuestName))
                .shouldHave(text(editQuestDescription));
    }

    public void editQuestionnaireGeneralTab(String editQuestName, String editQuestDescription) {
        generalTab.click();
        pageTitle.shouldHave(text("Edit"));
        nameInputQuestionnaire.clear();
        nameInputQuestionnaire.sendKeys(editQuestName);
        descriptionTextAreaQuestionnaire.clear();
        descriptionTextAreaQuestionnaire.sendKeys(editQuestDescription);
        saveButton.click();
    }

    public void editQuestionnaireTopicsTab(String editClosingMessage, String editRetryMessage) {
        topicTab.click();
        closingMessageArea.clear();
        closingMessageArea.sendKeys(editClosingMessage);
        retryMessageQuestionnaire.clear();
        retryMessageQuestionnaire.sendKeys(editRetryMessage);
        saveButton.click();
    }

    public void editQuestionnaireGptTab(String editReportMessage, String editTemperatureMessage, String editImageMessage) {
        gptTab.click();
        reportInstructionsArea.clear();
        reportInstructionsArea.sendKeys(editReportMessage);
        temperatureNumber.clear();
        temperatureNumber.sendKeys(editTemperatureMessage);
        imageTitle.clear();
        imageTitle.sendKeys(editImageMessage);
        saveButton.click();
    }

    public SelenideElement getErrorText(String text) {
        return $x(String.format("//*[text()='%s']", text));
    }

    public void checkingSendToCustomer(String nameText, String phoneNumber) {
        sendButtonAtest.shouldBe(visible).click();
        modalWindow
                .shouldBe(visible)
                .shouldHave(text("Send to Customer"));
        nameSendToCustomerInput.shouldBe(visible);
        nameSendToCustomerInput.sendKeys(nameText);
        modalSendButtonSendToCustomer.click();
        requiredErrorText.shouldBe(visible);;
        nameSendToCustomerInput.clear();
        phoneNumberSendToCustomerInput.sendKeys(phoneNumber);
        errorText.shouldNotBe(visible);
        modalSendButtonSendToCustomer.click();
        invalidPhoneNumberErrorText.shouldBe(visible);
        closeButtonSendToCustomer.click();
    }
    public void checkingNameFiledValidationSendToCustomer(String nameText, String phoneNumber) {
        sendButtonAtest.shouldBe(visible).click();
        modalWindow
                .shouldBe(visible)
                .shouldHave(text("Send to Customer"));
        nameSendToCustomerInput.shouldBe(visible);
        phoneNumberSendToCustomerInput.sendKeys(phoneNumber);
        errorText.shouldNotBe(visible);
        modalSendButtonSendToCustomer.click();
        requiredErrorText.shouldBe(visible);
        closeButtonSendToCustomer.click();
    }


    public void sendToCustomer(String nameText, String phoneNumber, SelenideElement activityId) {
        sendButtonAtest.shouldBe(visible).click();
        nameSendToCustomerInput.shouldBe(visible);
        nameSendToCustomerInput.sendKeys(nameText);
        phoneNumberSendToCustomerInput.sendKeys(phoneNumber);
        modalSendButtonSendToCustomer.click();
    }
    private final SelenideElement pendingStatus = $x("//div[@class='status-badge'][normalize-space()='Pending']");
    private final SelenideElement canceledStatus = $x("//tbody/tr[1]/td[8]/div[1]/div[1]/div[1]/div[1]/div[1]");
    private final SelenideElement adminStatusFirstRow = $x("//tbody/tr[1]/td[8]/div[1]/div[1]/div[1]");
    private final SelenideElement pullBackButton = $x("//tbody/tr[1]/td[13]/div[1]/div[1]/div[1]/div[1]//*[name()='svg']");

    public void checkingPullBackIconFeature() {
        refreshButton.shouldBe(visible).click();
        pendingStatus.hover().shouldBe(visible).shouldHave(text("Pending"));
        pullBackButton.shouldBe(visible).click();
        adminStatusFirstRow.shouldBe(visible).shouldHave(text("CANCELLED"));
    }

    private final SelenideElement deleteIconReportTab = $("tr:nth-of-type(1) > .sticky-col > .actions-wrapper > .base-cf.container-fluid svg[name='bin']");
    private final SelenideElement deleteWindowConfirmButton = $x("//div[@class='base-btn flex-grow-1']");
    public void deleteReportFromReportsTab() {
        refreshButton.shouldBe(visible).click();
        pendingStatus.hover().shouldBe(visible).shouldHave(text("pending"));
        deleteIconReportTab.shouldBe(visible).click();
        deleteWindowConfirmButton.shouldBe(visible).click();
        canceledStatus.shouldBe(visible).shouldHave(text("cancelled"));
        pendingStatus.shouldNotBe(visible);
    }

    public void checkingClosingOfSendToCustomer() {
        sendButtonAtest.shouldBe(visible).click();
        closeButtonSendToCustomer.click();
    }
    private SelenideElement reportsColumnTable = $x("//*[@id='page_data']/div[1]/div[2]/div[2]/div/div[3]/div[1]/table/thead");
    private SelenideElement reportsTable = $x("//*[@id=\"page_data\"]/div/div[2]/div[2]/div/div[3]/div[1]/table/tbody");
    public void checkReportsColumnsAreVisible() {
        reportsColumnTable.shouldHave(text("Name"))
                .shouldHave(text("Questionnaire Name"))
                .shouldHave(text("Conclusion"))
                .shouldHave(text("Phone No."))
                .shouldHave(text("Identifier"))
                .shouldHave(text("Status"))
                .shouldHave(text("Created"))
                .shouldHave(text("Started"))
                .shouldHave(text("Completed"))
                .shouldHave(text("Mb/Assets"))
                .shouldHave(text("Campaign"));
    }

    private SelenideElement shareButton = $x("//div[@class='base-btn base-btn-outline w-auto btn-header']");
    private SelenideElement accountIdInShareForm = $x("//input[@class='base-input-control']");
    private SelenideElement confirmButtonInShareForm = $x("//div[@class='base-btn flex-grow-1']");
    private SelenideElement questionnaireFieldInShareForm = $x("//input[@aria-placeholder='Choose questionnaires you want to share']");
    private static SelenideElement itemFromDropDown = $x("//li[@aria-label='Atest']");

    public static void selectDropdownValue(SelenideElement dropDownLocator, SelenideElement dropDownItem) {
        dropDownLocator.shouldBe(visible).click();
        dropDownItem.shouldBe(visible).click();
    }
    public void shareWithQuestionnaire(String accountId) {
        shareButton.shouldBe(visible).click();
        selectDropdownValue(questionnaireFieldInShareForm, itemFromDropDown);
        accountIdInShareForm.click();
        accountIdInShareForm.sendKeys(accountId);
        confirmButtonInShareForm.shouldBe(visible).click();
    }

    public void checkSearchByInput(String shouldVisible, String shouldNotVisible) {
        reportsTable.shouldHave(text(shouldVisible));
        reportsTable.shouldNotHave(text(shouldNotVisible));
    }

    private final SelenideElement phoneNumberField = $x("//tbody/tr[1]/td[3]/div[1]");
    public void checkPhoneNumber(String artyomPhoneNumber, String danielPhoneNumber) {
        phoneNumberField.shouldHave(text(danielPhoneNumber));
        getErrorText(artyomPhoneNumber).shouldNotBe(visible);
    }

    private SelenideElement questionnaireDropBoxFilter = $x("//*[@id=\"page_data\"]/div/div[2]/div[2]/div/div[1]/div/div[2]/div/div/div[1]");
    private SelenideElement chooseAtestInDropBox = $x("//li[@id='multiselect-option-d555b7e1-0357-4e25-97e5-cbdfc029a026']//span[contains(text(),'Atest')]");
    private SelenideElement statusInDropBox = $x("//*[@id=\"page_data\"]/div[1]/div[2]/div[2]/div/div[1]/div/div[6]/div/div/div[1]");

    public void chooseFilterByAtestOfQuestionnaireReportsTab() {
        questionnaireDropBoxFilter.shouldBe(visible);
        questionnaireDropBoxFilter.click();
        chooseAtestInDropBox.click();
    }

    public void chooseFilterByStatusReports(SelenideElement status) {
        statusInDropBox.shouldBe(visible).click();
        status.shouldBe(visible).click();
    }

    //Campaigns locators
    private SelenideElement createNewCampaignButton = $x("//div[@class='base-btn base-btn-add w-auto btn-header']");
    private SelenideElement nameField = $x("//input[@class='base-input-control']");
    private SelenideElement questionnaireDropDownMenu = $x("//div[@aria-placeholder='Choose Questionnaire']");
    private SelenideElement idOfThequestionnaireInTheDropDownList = $x("//li[@id='multiselect-option-71cf61bc-0ad9-40f1-9e82-064bd31ec797']");
    private SelenideElement campaignSaveButton = $x("//div[@class='base-btn w-auto']");
    private SelenideElement campaignStatusInTheSettings = $x("//div[@class='campaign-status']");
    private SelenideElement startCampaignButton = $x("//div[@class='base-btn base-btn-outline base-btn-add base-btn-green-color']");
    private SelenideElement deleteCampaignButtonInTheSettings = $x("//div[@class='base-btn base-btn-icon-square base-btn-red-color w-auto']");
    private SelenideElement confirmDeletebutton = $x("//div[@class='base-btn flex-grow-1']");
    private SelenideElement campaignTable = $x("//*[@id=\"page_data\"]/div[1]/div[2]/div[3]/div/div[1]/table");
    private SelenideElement campaignDiagramChart = $x("//*[@id=\"page_data\"]/div[1]/div[2]/div[2]");
    private SelenideElement firstCampaignInTheTable = $x("//tbody/tr[1]/td[2]/a[1]");
    private SelenideElement successPopUpAfterSave = $x("//div[@class='badge-notify-text']");
    private SelenideElement pauseButton = $x("//div[@class='base-btn base-btn-outline base-btn-add base-btn-orange-color']");
    private SelenideElement firstStatusInTheTable = $x("//tbody/tr[1]/td[4]/div[1]");
    private SelenideElement allCampaignsFilterHistoryTab = $x("//div[@aria-placeholder='All campaigns']");
    private SelenideElement campaignCheckboxHistoryTab = $x("//label[@class='base-checkbox']//span[contains(text(),'Campaigns')]");
    private SelenideElement errorLinkHistoryTab = $x("//a[normalize-space()='Errors (0)']");
    private final SelenideElement campaignSideBarButton = $x("//span[normalize-space()='Campaigns']");
    private final SelenideElement deleteButtonInTheTableOfTheCampaign = $x("//div[@class='actions-container']//div[2]//*[name()='svg']");
    private final SelenideElement checkBoxOfTheFirstCampaignInTheTable = $x("//tbody/tr[1]/td[1]/label[1]/span[1]");
    private final SelenideElement backButtonInTheSettingsOfTheCampaign = $x("//div[@class='base-btn base-btn-outline btn-header w-auto']");


    public void createAppToneCampaign(String campaignName){
        createNewCampaignButton.shouldBe(visible).click();
        nameField.shouldBe(visible).doubleClick();
        nameField.sendKeys(campaignName);
        questionnaireDropDownMenu.shouldBe(visible).click();
        idOfThequestionnaireInTheDropDownList.shouldBe(visible).click();
        campaignSaveButton.shouldBe(visible).click();
        successPopUpAfterSave.shouldBe(visible).shouldHave(text("The data has been updated!"));
    }

    public void checkStatusOfTheCampaignInTheSettings(String textOfTheStatus){
        $(campaignStatusInTheSettings).scrollIntoView(true);
        $(campaignStatusInTheSettings).shouldBe(visible).click();
    }

    public void checkStatusOfTheCampaignInTheTable(String textOfTheStatus){
        firstStatusInTheTable.shouldHave(text(textOfTheStatus));
    }

    public void checkThatCampaignExistInTheTable(String campaignName){
        campaignDiagramChart.shouldHave(text(campaignName));
        campaignTable.shouldHave(text(campaignName));
    }

    public void checkThatCampaignIsNotExistInTheTable(String campaignName){
        campaignDiagramChart.shouldNotHave(text(campaignName));
        campaignTable.shouldNotHave(text(campaignName));
    }

    public void clickOnTheBackButtonInTheSettings(){
        backButtonInTheSettingsOfTheCampaign.shouldBe(visible).click();
    }

    public void deleteCampaignInTheSettings(){
        deleteCampaignButtonInTheSettings.shouldBe(visible).click();
        confirmDeletebutton.shouldBe(visible).click();
    }

    public void deleteCampaignInTheTable(){
        checkBoxOfTheFirstCampaignInTheTable.shouldBe(visible).click();
        deleteButtonInTheTableOfTheCampaign.shouldBe(visible).click();
        confirmDeletebutton.shouldBe(visible).click();
        refresh();
    }

    public void clickOnTheFirstCampaignInTheTable(){
        firstCampaignInTheTable.shouldBe(visible).click();
    }

    public void clickOnTheStartButton(){
        $(startCampaignButton).scrollIntoView(true);
        $(startCampaignButton).shouldBe(visible).click();
    }

    public void clickOnThePauseButton(){
        pauseButton.shouldBe(visible).click();
    }
    public void checkCampaignReadPermissionsCampaignPage(){
        createNewCampaignButton.shouldNotBe(visible);
        clickOnTheFirstCampaignInTheTable();
        saveButtonSettingsTab.shouldNotBe(visible);
        deleteCampaignButtonInTheSettings.shouldNotBe(visible);
        startCampaignButton.shouldNotBe(visible);
        pauseButton.shouldNotBe(visible);
        deleteButtonInTheTableOfTheCampaign.shouldNotBe(visible);
    }

    public void checkCampaignReadPermissionHistoryTab(){
        allCampaignsFilterHistoryTab.shouldBe(visible);
        campaignCheckboxHistoryTab.shouldBe(visible);
        errorLinkHistoryTab.shouldBe(visible);
        reportsColumnTable.shouldHave(text("Campaign"));
    }

    public void checkCampaignWithoutReadAndEditPermissionsHistoryTab(){
        allCampaignsFilterHistoryTab.shouldNotBe(visible);
        campaignCheckboxHistoryTab.shouldNotBe(visible);
        errorLinkHistoryTab.shouldNotBe(visible);
        reportsColumnTable.shouldNotHave(text("Campaign"));
    }

    public void checkCampaignWithoutReadAndEditPermissionsCampaignPage(){
        campaignSideBarButton.shouldNotBe(visible);
    }
}
