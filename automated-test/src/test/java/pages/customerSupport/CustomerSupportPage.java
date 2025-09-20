package pages.customerSupport;

import com.codeborne.selenide.SelenideElement;
import pages.sidebar.SidebarBlock;


import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class CustomerSupportPage extends SidebarBlock{

    private final SelenideElement closeIconNumberVerification = $x("//div[@class='modal-close']");
    private final SelenideElement customerSupportManagerModule = $x("//span[normalize-space()='CS-Management']");
    private final SelenideElement customerSupportModule = $x("//span[normalize-space()='Customer Support']");
    private final SelenideElement pageTitle = $x("//div[@class='breadcrumbs__title']");
    private final SelenideElement createTicketButton = $(".base-btn.ms-2.base-btn-add");
    private final SelenideElement topicDropDown = $x("//div[@class='base-dropdown-container scroll-transparent p-icon-undefined']");
    private final SelenideElement chooseHelpFromDropDownList = $x("//li[@id='multiselect-option-help']");
    private final SelenideElement subjectInput = $x("//label[@class='base-input-container']//input[@type='text']");
    private final SelenideElement messageArea = $x("//textarea[@type='text']");
    private final SelenideElement submitButton = $x("//div[@class='base-btn mr-3']");
    private final SelenideElement topicName = $x("//td[normalize-space()='Help']");//div[normalize-space()='Help']
    private final SelenideElement subjectName = $x("//div[normalize-space()='Test tickets subject unique']");
    private final SelenideElement emptyFieldErrorText = $x("//div[@class='base-input-error']");
    private final SelenideElement actionsEditTicketCs = $x("//div[normalize-space()='Test tickets subject unique']/../..//td[@class='quick-actions']");
    private final SelenideElement actionEditManager = $x("(//div[@class='cursor-pointer mx-2'])[1]");
    private final SelenideElement replyButton = $x("//div[@class='base-btn']");
    private final SelenideElement closeTicketButton = $x("//div[@class='base-btn base-btn-outline base-btn-add mr-2'][text()='Close Ticket ']");
    private final SelenideElement applyButton = $x("//*[text()='Apply']");
    private final SelenideElement notFollowingButton = $x("//button[@data-test-id='unfollowing']");
    private final SelenideElement followTicketButton = $x("//button[@data-test-id='following']");
    private final SelenideElement followStatus = $x("//span[normalize-space()='following']");
    private final SelenideElement messageReplyIcon = $x("//div[@class='mr-2']//*[name()='svg']");
    private final SelenideElement supportReplyText = $x("//span[normalize-space()='Support:']");
    private final SelenideElement dashboardModule = $x("//span[normalize-space()='Dashboard']");
    private final SelenideElement openedTicketsOnlyCheckboxDisable = $x("//span[@class='base-checkbox-checkmark base-checkbox-checkmark-mr base-checkbox-checkmark-checked']");
    private final SelenideElement openedTicketsOnlyCheckboxEnable = $x("//label[@class='base-checkbox undefined']//span[@class='base-checkbox-checkmark base-checkbox-checkmark-mr']");
    private final SelenideElement csBadge = $x("(//span[@class='sidebar-item-counter'])[1]");
    private final SelenideElement requireAttentionCheckbox = $x("(//span)[50]");
    private final SelenideElement requireAttentionInactiveCheckbox = $x("//span[@class='base-checkbox-checkmark base-checkbox-checkmark-mr']");
    private final SelenideElement assignName = $x("(//span[contains(text(),'User Test')])[1]");
    private final SelenideElement companyName = $x("//div[normalize-space()='Qwe company']");
    private final SelenideElement assignedName = $x("//span[@class='assigned-email']");
    private final SelenideElement firstTicketActionIcon = $x("//tr//td[@class='quick-actions']");
    private final SelenideElement closeTicketButtonCustomerSupport = $x("//div[@class='base-btn base-btn-outline base-btn-add mr-2']");
    private final SelenideElement createTicketAccountsButton = $x("//div[@class='base-btn base-btn-add ms-2 base-btn-sm'][text()='Create Ticket ']");
    private final SelenideElement replyAccountsButton = $x("//div[@class='base-btn']");
    private final SelenideElement closeTicketIcon = $x("//div[@class='cursor-pointer']//*[name()='svg']");
    private final SelenideElement breadcrumbsPaginatorAccount = $x("//div[@class='breadcrumbs']//div[@class='d-flex flex-row']//div[1]");
    private final SelenideElement editTicketAccountsIcon = $x("//tbody/tr[2]/td[9]/div[1]/div[1]//*[name()='svg']");
    private final SelenideElement closeTicketAccountsButton = $x("//div[@class='base-btn mr-2'][text()='Close ticket']");
    private final SelenideElement firstLineTicket = $x("(//tr)[2]");
    private final SelenideElement noRequiredAttentionCheckbox = $x("//span[@class='base-checkbox-checkmark base-checkbox-checkmark-mr']");
    private final SelenideElement subTitle = $x("//div[@class='subtitle']");
    private final SelenideElement closeTicketModalWindow = $x("//div[@class='modal-content form']");
    private final SelenideElement devTools = $x("//div[text()=\"Developers' Zone\"]");
    private final SelenideElement createdTicketLine = $x("//div[text()='Test tickets subject unique']/../..");
    private final SelenideElement subjectNameTest = $x("//div[normalize-space()='TEST']");
    private final SelenideElement ticketStatus = $x("//div[@class='status-badge status-badge__green c-secondary']");

    public void addTicket(String subject, String message) {
        createTicketButton.shouldBe(visible);
        createTicketButton.click();
        topicDropDown.click();
        chooseHelpFromDropDownList.click();
        subjectInput.sendKeys(subject);
        messageArea.sendKeys(message);
        submitButton.click();
    }

    public void checkCreatedTicket() {
        topicName.shouldBe(visible);
        topicName.shouldHave(text("Help"));
        subjectName.shouldBe(visible);
        subjectName.shouldHave(text("Test tickets subject unique"));
    }

    public void addTicketWithEmptyFields() {
        createTicketButton.click();
        submitButton.click();
        emptyFieldErrorText.shouldBe(visible);
    }

    public void replyToTicket(String message) {
        if (actionsEditTicketCs.is(visible)) {
            actionsEditTicketCs.click();
        } else {
            actionEditManager.click();
        }
        replyButton.click();
        messageArea.sendKeys(message);
        submitButton.click();
    }

    public void checkReplyIsDisplayed() {
        messageReplyIcon.shouldBe(visible);
        if (dashboardModule.is(disappear)) {
            devTools.click();
            dashboardModule.shouldBe(visible);
            dashboardModule.click();
        }
    }

    public void checkFollowingTicket() {
        customerSupportManagerModule.click();
        actionEditManager.click();
        notFollowingButton.shouldBe(visible);
        notFollowingButton.click();
        applyButton.click();
        customerSupportManagerModule.click();
        followStatus.shouldBe(visible);
        actionEditManager.click();
        followTicketButton.shouldBe(visible);
        followTicketButton.click();
        applyButton.click();
        customerSupportManagerModule.click();
        followStatus.shouldNotBe(visible);
    }

    public void checkClosedTicketButtonsIsDisabled() {
        customerSupportManagerModule.click();
        openedTicketsOnlyCheckboxDisable.click();
        actionsEditTicketCs.click();
        notFollowingButton.shouldBe(disabled);
    }

    public void replyFromAdmin(String message) {
        if (replyButton.is(disappear)) {
            openingCustomerSupportManagement();
        }
        if (ticketStatus.is(text("Closed"))) {
            openedTicketsOnlyCheckboxEnable.click();
            if (ticketStatus.is(visible)) {
                refresh();
            }
            actionsEditTicketCs.click();
        } else {
            actionEditManager.is(visible);
            actionEditManager.click();
        }
        replyButton.click();
        noRequiredAttentionCheckbox.shouldBe(visible);
        messageArea.sendKeys(message);
        submitButton.click();
        assignedName.shouldBe(visible);
        assignedName.shouldHave(text("User Test"));
    }

    public void checkReplyFromAdmin() {
        supportReplyText.shouldBe(visible);
        closeTicketButton.click();
        applyButton.click();
        if (dashboardModule.is(disappear)) {
            devTools.click();
            dashboardModule.shouldBe(visible);
            dashboardModule.click();
        }
        customerSupportManagerModule.click();
        subjectName.shouldNotBe(visible);
    }

    public void checkBadgeSumStart() {
        csBadge.shouldBe(visible);
        csBadge.shouldHave(text("10"));
    }

    public void checkBadgeSumAfterTicketIsClosed() {
        csBadge.shouldBe(visible);
        csBadge.shouldHave(text("9"));
    }

    public void closeTicket() {
        firstTicketActionIcon.click();
        closeTicketButtonCustomerSupport.click();
        applyButton.shouldBe(visible);
        applyButton.click();
        applyButton.shouldNotBe(visible);
        if (firstTicketActionIcon.is(visible)) {
            firstTicketActionIcon.click();
            closeTicketButtonCustomerSupport.click();
            applyButton.shouldBe(visible);
            applyButton.click();
            applyButton.shouldNotBe(visible);
            firstTicketActionIcon.shouldBe(disappear);
        } else {
            firstTicketActionIcon.is(disappear);
        }
    }


    public void createTicketAccounts(String subject, String message) {
        createTicketAccountsButton.shouldBe(visible);
        createTicketAccountsButton.click();
        topicDropDown.click();
        chooseHelpFromDropDownList.click();
        subjectInput.sendKeys(subject);
        messageArea.sendKeys(message);
        submitButton.click();
    }

    public void replyToTicketAccounts(String message) {
        actionsEditTicketCs.click();
        replyAccountsButton.click();
//        replyButton.shouldBe(disabled);
        messageArea.sendKeys(message);
        submitButton.click();
    }

    public void closeTicketAccounts() {
        closeTicketIcon.click();
        closeTicketAccountsButton.shouldBe(visible);
        closeTicketAccountsButton.click();
        firstLineTicket.shouldBe(visible);
        closeTicketIcon.shouldNotBe(visible);
    }

    public void openCreatedTicket() {
        actionEditManager.click();
        subTitle.shouldHave(text("Test tickets subject unique"));
    }

    public void tickNoRequiredTicketCheckbox() {
        noRequiredAttentionCheckbox.shouldBe(visible);
        noRequiredAttentionCheckbox.click();
    }

    public void checkNoRequiredTicketIsDisappear() {
        if (dashboardModule.is(disappear)) {
            devTools.click();
        }
        dashboardModule.click();
        refresh();
        customerSupportManagerModule.click();
        subjectName.shouldNotBe(visible);
    }

    public void closeCustomerSupportTicket() {
        actionsEditTicketCs.click();
        closeTicketButton.click();
        closeTicketModalWindow.shouldBe(visible);
        applyButton.click();
        subjectNameTest.shouldBe(visible);
        if (subjectName.is(visible)) {
            actionsEditTicketCs.click();
            closeTicketButton.click();
            closeTicketModalWindow.shouldBe(visible);
            applyButton.click();
        }
        pageTitle.shouldBe(visible);
        subjectName.shouldNotBe(visible);
        actionsEditTicketCs.shouldNotBe(visible);
    }

    public void checkCreatedTicketLineIsVisible() {
        createdTicketLine.shouldBe(visible);
        createdTicketLine.shouldHave(text("Test tickets subject unique"));
    }
}