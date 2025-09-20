package pages.organizations;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.Keys;
import utils.CustomFramework;

import java.io.File;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static specs.BaseConstant.PageTitles.ACCOUNTS_DISTRIBUTOR_PAGE_TITLE;
import static specs.BaseConstant.SystemText.TEST_BASIC_TEXT;
import static utils.CustomFramework.approveAction;
import static utils.CustomFramework.clickAndClear;

public class AccountsPage {

    private final SelenideElement adminTools = $x("//div[contains(text(),'Admin Tools')]");
    private final SelenideElement closeIconNumberVerification = $x("//div[@class='modal-close']");
    private final SelenideElement organizationsSidebar = $x("//span[normalize-space()='Accounts']");
    private final SelenideElement pageTitle = $x("//div[@class='breadcrumbs__title']");
    private final SelenideElement fourthPage = $x("//div[@class='px-2'][text()='4']");
    private final SelenideElement newTestOrganization = $x("//div[@class='link-btn bt-td-container'][text()='New unique organization test name']");
    private final SelenideElement projectsTab = $x("//div[contains(text(),'Projects')]");
    private final SelenideElement usersTab = $x("//div[normalize-space()='Users']");
    private final SelenideElement paymentTab = $x("//div[normalize-space()='Payment Methods']");
    private final SelenideElement invoicesTab = $x("//div[normalize-space()='Invoices']");
    private final SelenideElement creditsManagementTab = $x("//div[normalize-space()='Credits Management']");
    private final SelenideElement notificationsTab = $x("//div[@class='base-tab'][normalize-space()='Notifications']");
    private final SelenideElement configurationTab = $x("//div[normalize-space()='Configuration']");
    private final SelenideElement debtLimitInput = $x("//div[contains(text(),'Debt Limit')]/../..//input[@type='number']");
    private final SelenideElement cloudAnalysisHistoryTab = $x("//div[contains(text(),'Cloud Analysis')]");
    private final SelenideElement organizationProfileTab = $x("//div[normalize-space()='Account Profile']");
    private final SelenideElement customerSupportTab = $x("//div[@class='base-tab']//div[text()=' Customer Support']");
    private final SelenideElement projectNameQwe1 = $x("//div[contains(text(),'qwe 1')]");//should have text qwe 1
    private final SelenideElement createNewProjectAddButton = $x("//div[@class='base-btn base-btn-add'][text()='Create New Project ']");
    private final SelenideElement projectStatusSuspended = $x("//div[text()='Suspended']");
    private final SelenideElement projectStatusActive = $x("//div[text()='Active']");
    private final SelenideElement userName = $x("//div[contains(text(),'artyom.m@tahion.pro')]");
    private final SelenideElement inviteNewUserButton = $x("//div[@class='base-btn base-btn-add'][text()='Invite new user ']");
    private final SelenideElement addUserPopupTitle = $x("//div[contains(text(),'Add User')]");
    private final SelenideElement actionButtonEdit = $x("//div[@class='cursor-pointer']");
    private final SelenideElement editPopupTitle = $x("//div[contains(text(),'Edit User')]");
    private final SelenideElement closePopupWindowButton = $x("//div[text()='Close']");
    private final SelenideElement actionButtonDelete = $x("(//div[@class='cursor-pointer'])[3]");
    private final SelenideElement deletePopupText = $x("//b[normalize-space()='delete']");
    private final SelenideElement cancelPopupWindowButton = $x("//div[text()='Cancel']");
    private final SelenideElement invoicesIdColumn = $x("//div[normalize-space()='Invoice ID']");
    private final SelenideElement sendAccountNotificationsText = $x("//div[normalize-space()='Send Account Notifications']");
    private final SelenideElement discountPercentText = $x("//div[contains(text(),'Discount Percent')]");
    private final SelenideElement closeDateRangeAnalysis = $x("//input[@placeholder='Choose dates range']");
    private final SelenideElement userOrgBadge = $x("//div[@class='user-org-badge d-flex flex-row align-items-center']");
    private final SelenideElement badgeAccountInfo = $x("//div[@class='o-badge ai blue']");
    private final SelenideElement badgeStatisticInfo = $x("//div[@class='o-badge gi orange']");
    private final SelenideElement badgeTotalPayments = $x("//div[@class='o-badge tp green']");
    private final SelenideElement badgeAmountDue = $x("//div[@class='o-badge ad green2']");
    private final SelenideElement giftsAndDevCreditsTitle = $x("//div[normalize-space()='Gifts & Dev Credits']");
    private final SelenideElement sumInput = $x("(//input[@type='number'])[1]");
    private final SelenideElement transactionTypeDropDown = $x("//div[text()='Transaction Type ']/../..//div[@class='multiselect']");
    private final SelenideElement devCredits = $x("//li[@id='multiselect-option-dev_credits']//span[contains(text(),'Dev Credits')]");
    private final SelenideElement gift = $x("//li[@id='multiselect-option-manual']");
    private final SelenideElement giftCommentTextArea = $x("(//textarea[@type='text'])[1]");
    private final SelenideElement giftUpdateButton = $x("(//div[text()='Update'])[1]");
    private final SelenideElement discountInput = $x("(//input[@type='number'])[2]");
    private final SelenideElement discountsTypeDropDown = $x("(//div[@class='multiselect'])[2]");
    private final SelenideElement discountsUntilDateType = $x("//span[normalize-space()='Until Date']");
    private final SelenideElement discountsPermanentType = $x("//li[@id='multiselect-option-permanent']//span[contains(text(),'Permanent')]");
    private final SelenideElement expirationDateInput = $x("//input[@autocomplete='off']");
    private final SelenideElement discountsTextArea = $x("(//textarea[@type='text'])[2]");
    private final SelenideElement discountsUpdateButton = $x("(//div[text()='Update'])[2]");
    private final SelenideElement discountSumColumnContent = $x("(//span[contains(text(),'$1')])[2]");
    private final SelenideElement discountSumColumnContentPercent = $x("//span[@style='white-space: nowrap;']");
    private final SelenideElement discountSumColumnTextContent = $x("(//span[contains(text(),'(permanent)')])[1]");
    private final SelenideElement transactionTypeDiscountColumnContent = $x("(//div[contains(text(),'Permanent')])[1]");
    private final SelenideElement transactionTypeColumnContent = $x("(//tbody/tr[1]/td[3]/div[1])");
    private final SelenideElement commentsColumnContent = $x("(//div[@title='test'][normalize-space()='test'])[1]");
    private final SelenideElement sidebarBilling = $x("//span[normalize-space()='Billing']");
    private final SelenideElement overviewModule = $x("//a[normalize-space()='Overview']");
    private final SelenideElement invoiceTotal = $x("(//div[@class='d-flex flex-row align-items-center'][normalize-space()='1$'])[1]");
    private final SelenideElement statusDev = $x("(//span[contains(text(),'Dev')])[1]");
    private final SelenideElement notificationPopupWindow = $x("//div[@class='badge-notify-text']");
    private final SelenideElement applicationsTabIntoProject = $x("//div[text()='Applications']");
    private final SelenideElement applicationQwe1 = $x("//div[@class='d-flex link-btn'][text()='qwe 1']");
    private final SelenideElement applicationTest = $x("//div[@class='d-flex link-btn'][normalize-space()='test']");
    private final SelenideElement createNewApplicationButton = $x("//div[contains(text(),'Create New Application')]");
    private final SelenideElement generateApiKeyButton = $x("//div[text()='Generate API key']");
    private final SelenideElement permissionLevelDropDown = $x("//div[@class='base-dropdown-container scroll-transparent p-icon-undefined']//div[@class='multiselect']");
    private final SelenideElement fourthLevel = $x("//li[@id='multiselect-option-4']");
    private final SelenideElement thirdLevel = $x("//li[@id='multiselect-option-3']");
    private final SelenideElement secondLevel = $x("//li[@id='multiselect-option-2']");
    private final SelenideElement elevatePermissionLevelIcon = $x("(//div[@class='icon green'])[2]");
    private final SelenideElement updateButton = $x("//div[text()='Update']");
    private final SelenideElement cancelDateFilter = $x("(//*[name()='svg'][@class='dp__icon dp__clear_icon dp__input_icons'])[1]");
    private final SelenideElement notificationInfoIcon = $x("(//div[@class='cursor-pointer'])[1]");
    private final SelenideElement notificationIconModalWindow = $x("//div[@class='modal-content w768']");
    private final SelenideElement modalWindowTitle = $x("//div[contains(text(),'Cloud Request Info')]");
    private final SelenideElement showOnlyErrorsCheckbox = $x("//span[@class='base-checkbox-checkmark base-checkbox-checkmark-mr']");
    private final SelenideElement cloudErrorText = $x("//div[contains(text(),'No segments found')]");

    private final SelenideElement orgListNameFilter = $x("//div[text()=' Account']");
    private final SelenideElement orgListCountryFilter = $x("//div[text()=' Country']");
    private final SelenideElement orgCreationDateFilter = $x("//div[text()=' Creation Date']");
    private final SelenideElement orgListAccountTypeFilter = $x("//div[text()=' Account Tier']");
    private final SelenideElement developmentAccountType = $x("//tr//td//div//div[@class='bt-td-container']");
    private final SelenideElement orgListPermLvlFilter = $x("//div[text()=' Perm. Level']");
    private final SelenideElement orgListStatusFilter = $x("//div[text()=' Status']");
    private final SelenideElement orgListActiveProjectsFilter = $x("//div[text()=' Active Projects']");
    private final SelenideElement orgListDailyErrorsFilter = $x("//div[text()=' Daily Errors']");
    private final SelenideElement orgListTotalDockerMinFilter = $x("//div[text()=' Total Docker Min']");
    private final SelenideElement orgListTotalCloudUsageFilter = $x("//div[text()=' Total Cloud Usage']");
    private final SelenideElement orgListCurrentBalanceFilter = $x("//div[text()=' Balance Last 7 days']");
    private final SelenideElement orgListPaymentStatusFilter = $x("//div[text()=' Payment Status']");
    private final SelenideElement orgListCountryContent = $x("//tbody/tr[1]/td[1]/div[1]");
    private final SelenideElement orgListAccountTypeContent = $x("//tbody/tr[1]/td[1]/div[1]");
    private final SelenideElement orgListTotalUsageContent = $x("//*[@id='organizations-list']/div[2]/div[2]/div[1]/table/thead/tr/th[9]");
    private final SelenideElement searchInput = $x("//input[@type='text']");
    private final SelenideElement firstStringOfTable = $x("//tbody/tr[1]");
    private final SelenideElement notificationsEmailInput = $x("//div[text()='Notifications Email ']/../..//input[@type='text']");
    private final SelenideElement invoicesEmailInput = $x("//div[text()='Invoices Email ']/../..//input[@type='text']");
    private final SelenideElement billingEmailInput = $x("//div[text()='Billing Email ']/../..//input[@type='text']");
    private final SelenideElement seeAllButton = $x("//div[@class='base-btn base-btn-outline base-btn-sm w-auto'][text()='See All']");
    private final SelenideElement dockerIntoApplicationQwe1 = $x("//div[@class='d-flex link-btn'][text()='qwe 1 docker']");
    private final SelenideElement dockerIntoAppTest = $x("//div[contains(text(),'testAppSeeAllDocker')]");
    private final SelenideElement adminChartGraph = $x("//x-vue-echarts[@class='echarts chart-graph']//div//canvas");
    private final SelenideElement subTitle = $x("//div[@class='subtitle']");
    private final SelenideElement seeAsUserButton = $x("//a[normalize-space()='See as User']");
    private final SelenideElement backToAdminButton = $x("//a[normalize-space()='Back to Admin']");
    private final SelenideElement userMode = $x("//div[@class='change-user']");
    private final SelenideElement testCompany = $x("//div[contains(text(),'test popup')]");
    private final SelenideElement testQweCompany = $x("//div[contains(text(),'Qwe company')]");
    private final SelenideElement activeProjectsValue = $x("//div[@class='header_stats_badge']//div[@class='value']");
    private final SelenideElement activeApplicationsValue = $x("(//div[@class='header_stats_badge']//div[@class='value'])[2]");
    private final SelenideElement notVerifiedOrganization = $x("//div[contains(text(),'dasasdsadas')]");
    private final SelenideElement popupWindow = $x("//div[@class='badge-notify badge-notify-visible']");
    private final SelenideElement cloudAnalysisApplication = $x("//div[@class='link-btn bt-td-container'][text()='ANALYZE NOW PROJECT']");
    private final SelenideElement revokeCreditsButton = $x("//div[@class='revoke-btn']");
    private final SelenideElement revokeCreditsModalButton = $x("//div[@class='base-btn delete-btn w-50 ml-3']");
    private final SelenideElement revokeCreditsModalWindow = $x("//div[@class='modal-content form']");
    private final SelenideElement manualPaymentBlock = $x("//div[@class='col-12 manual-block']");
    private final SelenideElement tableHeaderName = $x("//div[@class='table-header']");
    private final SelenideElement dateColumn = $x("//div[@class='base-table-th'][text()=' Date']");
    private final SelenideElement sumColumn = $x("//div[@class='base-table-th'][text()=' Sum']");
    private final SelenideElement transactionTypeColumn = $x("//div[@class='base-table-th'][text()=' Transaction Type']");
    private final SelenideElement actionByColumn = $x("//div[@class='base-table-th'][text()=' Action by']");
    private final SelenideElement remarksColumn = $x("//div[@class='base-table-th'][text()=' Remarks']");
    private final SelenideElement addPaymentMethodButton = $x("//div[@class='base-btn base-btn-add mt-4 add-payment-btn']");
    private final SelenideElement paymentMethodContent = $x("//div[@class='card-content default']");
    private final SelenideElement devToolsSidebar = $x("//div[text()=\"Developers' Zone\"]");
    private final SelenideElement billingSidebar = $x("//span[normalize-space()='Billing']");
    private final SelenideElement paymentSidebar = $x("//a[normalize-space()='Payment']");
    private final SelenideElement autoRechargeSettings = $x("//div[contains(text(),'Auto-recharge Settings')]");
    private final SelenideElement paymentMethodsInsideTab = $x("//div[@class='base-tab']//div[contains(text(),'Payment Methods')]");
    private final SelenideElement autoRecharge = $x("//div[@class='bh'][normalize-space()='Auto-recharge']");
    private final SelenideElement lowBalanceNotifications = $x("//div[@class='bh'][normalize-space()='Low balance notifications']");
    private final SelenideElement sumDevCreditsInput = $x("//div[@class='col-12']//input[@type='number']");
    private final SelenideElement manualPaymentUpdateCommentField = $x("//textarea[@class='base-input-control']");
    private final SelenideElement giftsDevCreditsCommentField = $x("(//textarea[@class='base-input-control'])[2]");
    private final SelenideElement discountsCommentField = $x("(//textarea[@class='base-input-control'])[3]");
    private final SelenideElement creditsModalTitle = $x("//div[@class='modal-content form']//div[@class='header']");
    private final SelenideElement sumInputRevokeCredits = $x("//div[@class='base-input mb-3 w-50']//input[@type='number']");
    private final SelenideElement remarksFieldRevokeCredits = $x("//div[@class='body attention-modal-text']//textarea[@type='text']");
    private final SelenideElement uploadDocInput = $x("//input[@type='file']");
    private final SelenideElement cancelButton = $x("//div[text()='Cancel']");
    private final SelenideElement yesButton = $x("//div[@class='base-btn'][text()='Yes']");
    private final SelenideElement attachedDocsIcon = $x("//td//*[name()='svg']");
    private final SelenideElement viewDocIcon = $x("//div[@class='documents__item__actions']//*[name()='svg']");
    private final SelenideElement downloadDocIcon = $x("(//div[@class='documents__item__actions']//*[name()='svg'])[2]");
    private final SelenideElement revokeCreditsHistory = $x("//div[text()=' Credits Revocation']");
    private final SelenideElement revokeCreditsHistorySum = $x("//span[text()=' $-1']");
    private final SelenideElement testPopupOrganization = $x("//div[contains(text(),'test popup')]");
    private final SelenideElement remainingBlockSum = $x("//div[@class='o-badge ad yellow']//div[text()=' $100']");
    private final SelenideElement adminUsageDropDown = $x("//div[@aria-label='Last 30 days']");
    private final SelenideElement adminUsageTwelveMonths = $x("//span[normalize-space()='Last 12 months']");
    private final SelenideElement chartTitle = $x("//div[@class='chart-title']");
    private final SelenideElement manualTransactionType = $x("//li[@id='multiselect-option-manual2']");
    private final SelenideElement manualTypeRadioButtonsRow = $x("//div[@class='d-flex justify-content-between']");
    private final SelenideElement manualTypeRadioButtonYes = $x("//span[text()='Yes']/..//span[@class='base-checkbox-checkmark base-checkbox-checkmark-mr']");
    private final SelenideElement manualTypeRadioButtonNo = $x("//span[text()='No']/..//span[@class='base-checkbox-checkmark base-checkbox-checkmark-mr']");
    private final SelenideElement manualTypeHistory = $x("//div[text()=' Transaction Type']/../../../..//div[text()=' Manual']");
    private final SelenideElement elevatePermissionBadge = $x("//div[@class='elevate_badge header-elevate']");
    private final SelenideElement testProjectIntoTestOrgProject = $x("//div[contains(text(),'Test telesales')]");
    private final SelenideElement testApplicationIntoTestOrg = $x("//div[@class='d-flex link-btn'][text()='Test telesales']");
    private final SelenideElement disabledUpdateButton = $x("//div[@class='input-box']");
    private final SelenideElement seeAllApplicationsButtonIntoTestOrg = $x("//div[@class='base-btn base-btn-outline btn w-auto'][text()='See All']");
    private final SelenideElement creditsTestAccount = $x("//div[@class='link-btn bt-td-container'][text()='credits test']");
    private final SelenideElement remainingCreditsValue = $x("//div[text()='Remaining Credits']/..//div[@class='value']");
    private final SelenideElement revokeCreditsErrorText = $x("//div[@class='base-input-error-text']");
    private final SelenideElement modalCloseIcon = $x("//div[@class='modal-close']");
    private final SelenideElement creditBalanceValue = $x("//div[text()=' Credit Balance ']/..//div[@class='b-text']");
    private final SelenideElement accountTypeFilterIcon = $x("//div[normalize-space()='Account Type']//div[@class='filter-icon']");
    private final SelenideElement testDevAccount = $x("//div[@class='link-btn bt-td-container'][text()='QWe test']");
    private final SelenideElement testAffiliateAccount = $x("//div[@class='d-flex link-btn'][text()='affiliates reg by code']");
    private final SelenideElement tableAccountName = $x("//tbody//tr//td[1]");
    private final SelenideElement projectsTable = $x("//div[@class='base-table']//table");
    private final SelenideElement createdApplication = $x("//div[@class='status-badge status-badge__blue']/../..//div[contains(text(),'Test 002')]");
    private final SelenideElement archiveAppButton = $x("//div[@class='base-btn but but-del']");
    private final SelenideElement applyArchiveButton = $x("//div[@class='base-btn mr-2 delete-btn']");
    private final SelenideElement projectInformationBlock = $x("//div[@class='main-form']");
    private final SelenideElement appNameInput = $x("//div[text()='Name ']/../..//input[@class='base-input-control']");
    private final SelenideElement appTypeDropdown = $x("//div[text()='Application Type ']/../..//div[@class='multiselect']");
    private final SelenideElement appNotesInput = $x("//div[text()='Notes ']/../..//input[@class='base-input-control']");
    private final SelenideElement breadcrumbsItemThree = $x("//div[@class='breadcrumbs-main']//div[3]");
    private final SelenideElement breadcrumbsItemActive = $x("//div[@class='breadcrumbs__item breadcrumbs__item-active']");

    public void openTestProject(String newUniqueCompany) {
        searchInput.sendKeys(newUniqueCompany);
        orgListTotalUsageContent.shouldBe(visible).shouldHave(text(" Total Cloud Usage"));
        newTestOrganization.click();
        pageTitle.shouldBe(visible);
        pageTitle.shouldHave(text("Account Information (New unique organization test names)"));
        adminChartGraph.shouldBe(visible);
        adminUsageDropDown.shouldBe(visible);
        chartTitle.shouldHave(text("Last 30 Days Usage"));
        adminUsageDropDown.click();
        adminUsageTwelveMonths.click();
        chartTitle.shouldHave(text("Last 12 Months Usage"));
    }

    public void openCreditsManagementTab() {
        creditsManagementTab.click();
        manualPaymentBlock.shouldBe(visible);
    }

    public void openCloudAnalysisTab() {
        cloudAnalysisHistoryTab.click();
        closeDateRangeAnalysis.shouldBe(visible);
    }

    public void checkTabsInOrganizationsSettings() {
        projectsTab.shouldBe(visible);
        usersTab.shouldBe(visible);
        paymentTab.shouldBe(visible);
        invoicesTab.shouldBe(visible);
        creditsManagementTab.shouldBe(visible);
        notificationsTab.shouldBe(visible);
        configurationTab.shouldBe(visible);
        cloudAnalysisHistoryTab.shouldBe(visible);
        organizationProfileTab.shouldBe(visible);
        customerSupportTab.shouldBe(visible);

    }

    public void clickAndCheckTabs() {
        projectsTab.click();
        projectNameQwe1.shouldBe(visible);
        projectNameQwe1.shouldHave(text("qwe 1"));
        createNewProjectAddButton.shouldBe(visible);
        projectStatusActive.shouldBe(visible);
        projectStatusSuspended.shouldBe(visible);

        usersTab.click();
        userName.shouldBe(visible);
        inviteNewUserButton.shouldBe(visible);
        inviteNewUserButton.click();
        addUserPopupTitle.shouldBe(visible);
        closePopupWindowButton.click();
        actionButtonEdit.click();
        editPopupTitle.shouldBe(visible);
        closePopupWindowButton.click();
        actionButtonDelete.click();
        deletePopupText.shouldBe(visible);
        cancelPopupWindowButton.click();

        paymentTab.click();
        addPaymentMethodButton.shouldBe(visible);

        invoicesTab.click();
        invoicesIdColumn.shouldBe(visible);

        creditsManagementTab.click();
        badgeAccountInfo.shouldBe(visible);

        notificationsTab.click();
        sendAccountNotificationsText.shouldBe(visible);

        configurationTab.click();
        debtLimitInput.shouldBe(visible);
        permissionLevelDropDown.shouldBe(visible);
        permissionLevelDropDown.click();
        thirdLevel.shouldBe(visible);

        cloudAnalysisHistoryTab.click();
        closeDateRangeAnalysis.shouldBe(visible);

        organizationProfileTab.click();
        userOrgBadge.shouldBe(visible);
    }

    public void checkBadgesIsDisplayed() {
        creditsManagementTab.click();
        badgeAccountInfo.shouldBe(visible);
        badgeStatisticInfo.shouldBe(visible);
        badgeTotalPayments.shouldBe(visible);
        badgeAmountDue.shouldBe(visible);
    }

    public void checkHistoryOfGifts() {
        discountSumColumnContent.shouldBe(visible);
        discountSumColumnContent.shouldHave(text("$1"));
        transactionTypeColumnContent.shouldBe(visible);
        transactionTypeColumnContent.shouldHave(text(" Dev Credits"));
        commentsColumnContent.shouldBe(visible);
        commentsColumnContent.shouldHave(text("test"));
    }

    public void createDiscount(String discountPercent, String comment) {
        discountInput.shouldBe(visible);
        clickAndClear(discountInput);
        discountInput.sendKeys(discountPercent);
        discountsTypeDropDown.click();
        discountsPermanentType.click();
        discountsTextArea.sendKeys(comment);
        discountsUpdateButton.click();
        notificationPopupWindow.shouldBe(visible);
        notificationPopupWindow.shouldHave(text("The data was successfully updated!"));
    }

    public void checkHistoryOfDiscount() {
        discountSumColumnContentPercent.shouldBe(visible);
        discountSumColumnContentPercent.shouldHave(text("40%   "));
        discountSumColumnTextContent.shouldBe(visible);
        discountSumColumnTextContent.shouldHave(text(" (permanent) "));
        transactionTypeDiscountColumnContent.shouldBe(visible);
        transactionTypeDiscountColumnContent.shouldHave(text(" Permanent"));
    }

    public void openBillingOverview() {
        sidebarBilling.click();
        overviewModule.click();
        pageTitle.shouldHave(text("Overview"));
    }

    public void checkBillingOverviewColumnContent() {
        invoiceTotal.shouldBe(visible);
        invoiceTotal.shouldHave(text(" 1$"));
        statusDev.shouldBe(visible);
        statusDev.shouldHave(text("Dev"));
    }

    public void openProjectsTab() {
        projectsTab.click();
        projectsTable.shouldBe(visible);
    }

    public void openTestApplication() {
        projectNameQwe1.click();
        applicationsTabIntoProject.shouldBe(visible);
        applicationTest.click();
        seeAllButton.shouldBe(visible);
    }

    public void checkSeeAllContent() {
        seeAllButton.click();
        dockerIntoAppTest.shouldBe(visible);
        dockerIntoApplicationQwe1.shouldNotBe(visible);
    }

    public void openCreateNewApplicationIntoProject() {
        projectNameQwe1.click();
        applicationsTabIntoProject.click();
        createNewApplicationButton.click();
    }

    public void createNewAppIntoProject(String appName, SelenideElement appType, String appNote) {
        appNameInput.sendKeys(appName);
        appTypeDropdown.click();
        appType.click();
        appNotesInput.sendKeys(appNote);
        generateApiKeyButton.click();
    }

    public void checkCreatedApplicationIsOpened() {
        updateButton.shouldBe(visible);
        breadcrumbsItemActive.shouldHave(text("Test 002"));
    }

    public void deleteCreatedApplication() {
        breadcrumbsItemThree.click();
        createdApplication.shouldBe(visible);
        createdApplication.click();
        archiveAppButton.shouldBe(visible);
        archiveAppButton.click();
        approveAction(applyArchiveButton);
        projectInformationBlock.shouldBe(visible);
        createdApplication.shouldNotBe(visible);
    }

    public void checkPermissionLevel() {
        configurationTab.shouldBe(visible);
        configurationTab.click();
        permissionLevelDropDown.click();
        secondLevel.click();
        updateButton.click();
        refresh();
        elevatePermissionBadge.shouldHave(text("2"));
        elevatePermissionLevelIcon.shouldBe(visible);

        configurationTab.shouldBe(visible);
        configurationTab.click();
        permissionLevelDropDown.click();
        thirdLevel.click();
        updateButton.click();
        refresh();
        elevatePermissionBadge.shouldHave(text("3"));
        elevatePermissionLevelIcon.shouldBe(visible);

        configurationTab.shouldBe(visible);
        configurationTab.click();
        permissionLevelDropDown.click();
        fourthLevel.click();
        updateButton.click();
        refresh();
        elevatePermissionBadge.shouldHave(text("4"));
        elevatePermissionLevelIcon.shouldNotBe(visible);

    }

    public void checkCloudAnalysisHistory() {
        cloudAnalysisHistoryTab.click();
        cancelDateFilter.click();
        notificationInfoIcon.click();
        notificationIconModalWindow.shouldBe(visible);
        modalWindowTitle.shouldHave(text("Cloud Request Info"));
        closePopupWindowButton.click();
        showOnlyErrorsCheckbox.click();
        cloudErrorText.shouldBe(visible).shouldHave(text("No segments found"));

    }

    public void checkCloudAnalysisApplication() {
        cancelDateFilter.shouldBe(visible);
        cancelDateFilter.click();
        cloudAnalysisApplication.click();
        popupWindow.shouldNotBe(visible);
        pageTitle.shouldHave(text("Project (ANALYZE NOW PROJECT)"));
    }

    public void checkOrganizationsListFilters() {
        orgListNameFilter.shouldBe(visible);
        orgListCountryFilter.shouldBe(visible);
        orgCreationDateFilter.shouldBe(visible);
        orgListAccountTypeFilter.shouldBe(visible);
        developmentAccountType.shouldHave(text("Development"));
        orgListPermLvlFilter.shouldBe(visible);
        orgListActiveProjectsFilter.shouldBe(visible);
        orgListDailyErrorsFilter.shouldBe(visible);
        orgListTotalDockerMinFilter.shouldBe(visible);
        orgListTotalCloudUsageFilter.shouldBe(visible);
        orgListCurrentBalanceFilter.shouldBe(visible);
        orgListPaymentStatusFilter.shouldBe(visible);
        orgListCountryContent.shouldBe(visible);
        orgListAccountTypeContent.shouldBe(visible);
    }

    public void checkSortByAccountType() {
        orgListAccountTypeFilter.shouldBe(visible);
        accountTypeFilterIcon.click();
        firstStringOfTable.shouldHave(text("QWe test"));
        accountTypeFilterIcon.click();
        firstStringOfTable.shouldNotHave(text("QWe test"));
    }

    public void searchByEmail(String email) {
        searchInput.click();
        searchInput.sendKeys(email);
        newTestOrganization.shouldBe(visible);
        newTestOrganization.click();
        notificationsEmailInput.shouldHave(value("artyom.m@tahion.pro"));
        invoicesEmailInput.shouldHave(value("artyom.m@tahion.pro"));
        billingEmailInput.shouldHave(value("artyom.m+01@tahion.pro"));
    }

    public void openCustomerSupportTab() {
        customerSupportTab.click();
        pageTitle.shouldBe(visible);
        subTitle.shouldHave(text("Support Tickets"));
    }

    public void openTestOrganization(String testPopupOrg) {
//        fourthPage.click();
        searchInput.sendKeys(testPopupOrg);
        testCompany.shouldBe(visible);
        testCompany.click();
        pageTitle.shouldBe(visible);
        pageTitle.shouldHave(text("Account Information (test popup)"));
    }

    public void clickingSeeAsUser() {
        seeAsUserButton.click();
        if (closeIconNumberVerification.is(visible)) {
            closeIconNumberVerification.click();
        }
        userMode.shouldBe(visible);
    }

    public void checkValueOfActiveProjectsAndApplications() {
        activeProjectsValue.shouldHave(text("3"));
        activeApplicationsValue.shouldHave(text("14"));
    }

    public void openingTestQweCompany(String testCompany) {
        searchInput.sendKeys(testCompany);
        testQweCompany.click();
        pageTitle.shouldBe(visible);
        pageTitle.shouldHave(text("Account Information (Qwe company)"));
    }

    public void checkingUserApplicationsSeeAsUser() {
        testProjectIntoTestOrgProject.click();
        pageTitle.shouldHave(text("Project (Test telesales)"));
        seeAllApplicationsButtonIntoTestOrg.click();
        testApplicationIntoTestOrg.shouldBe(visible);
        testApplicationIntoTestOrg.click();
        disabledUpdateButton.shouldBe(visible);
    }

    private final SelenideElement applicationsTable = $x("//div[@class='base-table-container']");

    public void checkingUserApplications() {
        testProjectIntoTestOrgProject.shouldBe(visible);
        testProjectIntoTestOrgProject.click();
        pageTitle.shouldHave(text("Project (Test telesales)"));
        seeAllApplicationsButtonIntoTestOrg.click();
        testApplicationIntoTestOrg.shouldBe(visible);
        applicationsTable.shouldNotHave(text("Nemesysco"));
    }

    public void clickingBackToAdmin() {
        backToAdminButton.click();
        notificationPopupWindow.shouldNotBe(visible);
        closeIconNumberVerification.click();
        userMode.shouldNotBe(visible);
    }

    public void openNotVerifiedOrganization() {
        notVerifiedOrganization.shouldBe(visible);
        notVerifiedOrganization.click();
        pageTitle.shouldBe(visible);
        pageTitle.shouldHave(text("Account Information (dasasdsadas)"));
    }

    public void clickingSeeAsUserNotVerifiedOrganization() {
        seeAsUserButton.click();
        popupWindow.shouldBe(visible);
        popupWindow.shouldHave(text("The user did not verify his/her email"));
    }

    public void checkRevokeCreditsButton() {
        revokeCreditsButton.shouldBe(visible);
        revokeCreditsButton.click();
        revokeCreditsModalWindow.shouldBe(visible);

    }

    public void checkManualPaymentBlock() {
        manualPaymentBlock.shouldBe(visible);

    }

    public void checkNamesOfColumns() {
        tableHeaderName.shouldHave(text(" Credit Management History "));
        dateColumn.shouldHave(text(" Date"));
        sumColumn.shouldHave(text(" Sum"));
        transactionTypeColumn.shouldHave(text(" Transaction Type"));
        actionByColumn.shouldHave(text(" Action by"));
        remarksColumn.shouldHave(text(" Remarks"));
    }

    public void openPaymentTab() {
        paymentTab.shouldBe(visible);
        paymentTab.click();
    }

    public void checkUsersCardIsNotVisibleInAnotherOrg() {
        paymentMethodContent.shouldNotBe(visible);
        addPaymentMethodButton.shouldBe(visible);
    }

    public void checkAutoRechargeSettingsIsVisible() {
        autoRechargeSettings.click();
        autoRecharge.shouldBe(visible);
        lowBalanceNotifications.shouldBe(visible);
        paymentMethodsInsideTab.click();
        addPaymentMethodButton.shouldBe(visible);
    }

    public void openDevToolsBillingPayment() {
        devToolsSidebar.click();
        billingSidebar.shouldBe(visible);
        if (paymentSidebar.is(visible)) {
            paymentSidebar.click();
        } else {
            billingSidebar.click();
            paymentSidebar.click();
            pageTitle.shouldHave(text("Payment"));
        }
        pageTitle.shouldHave(text("Payment"));
    }

    public void addingDevCredits(String sum, String comment) {
        clickAndClear(sumDevCreditsInput);
        sumDevCreditsInput.sendKeys(sum);
        giftsDevCreditsCommentField.sendKeys(comment);
        giftUpdateButton.click();
        creditsModalTitle.shouldBe(visible);
        creditsModalTitle.shouldHave(text("Adding Free Credits"));
        yesButton.click();
        notificationPopupWindow.shouldBe(visible);
        notificationPopupWindow.shouldHave(text("The data was successfully updated!"));
    }

    public void addingManualCredits(String sum, String comment) {
        transactionTypeDropDown.click();
        manualTransactionType.click();
        manualTypeRadioButtonsRow
                .shouldBe(visible)
                .shouldHave(text("Send P.O?"));
        manualTypeRadioButtonYes.shouldBe(visible);
        manualTypeRadioButtonNo.shouldBe(visible);
        clickAndClear(sumDevCreditsInput);
        sumDevCreditsInput.sendKeys(sum);
        manualTypeRadioButtonYes.click();
        giftsDevCreditsCommentField.sendKeys(comment);
        giftUpdateButton.click();
        creditsModalTitle.shouldBe(visible);
        creditsModalTitle.shouldHave(text("Adding Free Credits"));
        yesButton.click();
        notificationPopupWindow.shouldBe(visible);
        notificationPopupWindow.shouldHave(text("The data was successfully updated!"));
        manualTypeHistory.shouldBe(visible);
    }

    public void revokingCredits(String sum, String comment) {
        revokeCreditsButton.click();
        revokeCreditsModalWindow.shouldBe(visible);
        sumInputRevokeCredits.sendKeys(sum);
        remarksFieldRevokeCredits.sendKeys(comment);
        uploadDocInput.uploadFile(new File("src/main/resources/123.doc"));
        revokeCreditsModalButton.click();
        creditsModalTitle.shouldBe(visible);
        creditsModalTitle.shouldHave(text("Revoke Credits"));
        yesButton.click();
        notificationPopupWindow.shouldBe(visible);
        notificationPopupWindow.shouldHave(text("The data was successfully updated!"));
    }

    public void checkingRevokeCreditsHistory() {
        revokeCreditsHistory.shouldBe(visible);
        revokeCreditsHistorySum.shouldBe(visible);
    }

    public void checkingAttachedDocs() {
        attachedDocsIcon.click();
        viewDocIcon.shouldBe(visible);
        downloadDocIcon.shouldBe(visible);
        closePopupWindowButton.click();
    }

    public void checkingCommentFields() {
        manualPaymentUpdateCommentField.shouldBe(visible);
        giftsDevCreditsCommentField.shouldBe(visible);
        discountsCommentField.shouldBe(visible);
    }

    public void openTestPopupOrganization(String testPopup) {
        searchInput.sendKeys(testPopup);
        testPopupOrganization.shouldBe(visible);
        testPopupOrganization.click();
        pageTitle.shouldHave(text("Account Information (test popup)"));
    }

    public void checkingRemainingBlockSum() {
        remainingBlockSum.shouldBe(visible);
        remainingBlockSum.shouldHave(text(" $100"));
    }


    public void openingCreditsTestAccount(String creditsTest) {
        searchInput.sendKeys(creditsTest);
        creditsTestAccount.click();
        pageTitle.shouldHave(text("Account Information (credits test)"));
    }

    public void copyingRemainingCreditsValue() {
        refresh();
        remainingCreditsValue.shouldBe(visible);
//        sleep(4000);
//        remainingCreditsValue.doubleClick().sendKeys(Keys.CONTROL + "c");;
//        remainingCreditsValue.sendKeys(Keys.CONTROL + "c");
        actions()
                .doubleClick(remainingCreditsValue)
                .keyDown(Keys.CONTROL) // Hold down the Control key
                .sendKeys("c") // Press the "C" key to copy
                .keyUp(Keys.CONTROL) // Release the Control key
                .build() // Build the actions chain
                .perform(); // Perform the actions
    }

    public void revokingCreditsFromCreditsTestAccount(String sum, String comment) {
        revokeCreditsButton.click();
//        sumInputRevokeCredits.sendKeys(Keys.CONTROL + "v");
        sumInputRevokeCredits.sendKeys(sum);
        remarksFieldRevokeCredits.sendKeys(comment);
        revokeCreditsModalButton.click();
        creditsModalTitle.shouldBe(visible);
        creditsModalTitle.shouldHave(text("Revoke Credits"));
//        if (revokeCreditsErrorText.is(visible)) {
//            modalCloseIcon.click();
//            actions()
//                    .doubleClick(creditBalanceValue)
//                    .keyDown(Keys.CONTROL) // Hold down the Control key
//                    .sendKeys("c") // Press the "C" key to copy
//                    .keyUp(Keys.CONTROL) // Release the Control key
//                    .build() // Build the actions chain
//                    .perform(); // Perform the actions
//            revokeCreditsButton.click();
//            sumInputRevokeCredits.sendKeys(Keys.CONTROL + "v");
//            remarksFieldRevokeCredits.sendKeys(comment);
//            revokeCreditsModalButton.click();
//            creditsModalTitle.shouldBe(visible);
//            creditsModalTitle.shouldHave(text("Revoke Credits"));
//        }
        yesButton.click();
        notificationPopupWindow.shouldBe(visible);
        notificationPopupWindow.shouldHave(text("The data was successfully updated!"));
    }

    public void checkSpecSymbolsAccountName(String assertText) {
        tableAccountName
                .shouldBe(visible)
                .shouldHave(text(assertText));
    }


    private final SelenideElement distributionTab = $x("//div[@class='base-tab']//div[text()=' Distribution']");
    private final SelenideElement authorizedDistributorSwitchButton = $x("//div[text()='Authorized distributor']/..//div[@class='toggle-container']");
    private final SelenideElement assignButton = $x("//div[text()='Assign']");
    private final SelenideElement distributorContainer = $x("//div[@class='distributor-container']");

    ElementsCollection accountsTable = $$("tbody tr");
    ElementsCollection accountsTableLines = $$("tbody tr td");

    @Step("Checking that account have a empty value in the column")
    public void checkAccountInfoColumnIsEmpty(int distributorColumn, String distributorName) {
        accountsTableLines.get(distributorColumn).shouldHave(Condition.text(distributorName));
    }

    @Step("Checking that account have a value in the column")
    public void checkAccountInfoColumn(int distributorColumn, String distributorName) {
        accountsTableLines.get(distributorColumn).shouldHave(Condition.text(distributorName));
    }

    ElementsCollection distributorsList = $$("table > tbody > tr");

    @Step("Assigning distributor")
    public void assigningDistributor(String distributorName, int distributorRow) {
        CustomFramework.modalSearchByInput(distributorName);
        distributorsList.get(distributorRow).click();
        assignButton.click();
    }

    @Step("Checking that distributors container is visible and have a distributor name value")
    public void checkDistributorsContainer(String distributorName) {
        distributorContainer
                .shouldHave(Condition.text(distributorName))
                .shouldBe(Condition.visible);
    }

    private final SelenideElement bankDetails = $(".bank-details.mt-2");

    @Step("Opening distribution tab and checks the tab elements")
    public void openDistributionTab() {
        distributionTab.click();
        authorizedDistributorSwitchButton.shouldBe(visible);
        if (pageTitle.is(text(ACCOUNTS_DISTRIBUTOR_PAGE_TITLE))) {
            bankDetails.shouldHave(text(TEST_BASIC_TEXT));
        }
    }

    @Step("Clicking the authorized distributor switch-button and checking button status: enabled or disabled")
    public void checkAuthorizedDistributorSwitchButtonStatus(SelenideElement buttonStatus) {
        buttonStatus.shouldBe(visible);
    }
}
