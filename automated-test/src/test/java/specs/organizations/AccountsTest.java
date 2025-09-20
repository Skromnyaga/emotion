package specs.organizations;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import specs.BaseTest;

import static constants.accounts.AccountsConstants.AccountsElements.*;
import static constants.accounts.AccountsConstants.DistributorAccountData.*;
import static constants.accounts.AccountsConstants.SwitchButtonStatuses.AUTHORIZED_DISTRIBUTOR_TOGGLE_OFF;
import static constants.accounts.AccountsConstants.SwitchButtonStatuses.AUTHORIZED_DISTRIBUTOR_TOGGLE_ON;
import static constants.accounts.AccountsConstants.TableColumns.DISTRIBUTOR_COLUMN;
import static constants.accounts.AccountsConstants.TableRows.DISTRIBUTOR_LIST_FIRST_ROW;
import static specs.BaseConstant.Accounts.*;
import static specs.BaseConstant.AppToneData.SPEC_SYMBOLS;
import static specs.BaseConstant.ApplicationTypesQwe.CALL_CENTER_STANDARD;
import static specs.BaseConstant.BasicElements.ACCOUNT_LINK_BUTTON;
import static specs.BaseConstant.CustomerSupportInformation.TICKET_MESSAGE;
import static specs.BaseConstant.CustomerSupportInformation.TICKET_SUBJECT;
import static specs.BaseConstant.GiftsAndDiscounts.SUM;
import static specs.BaseConstant.LoginInformation.*;
import static specs.BaseConstant.NotificationPopupText.DATA_UPDATED_SUCCESSFULLY;
import static specs.BaseConstant.PageTitles.ACCOUNTS_DISTRIBUTOR_PAGE_TITLE;
import static specs.BaseConstant.PageTitles.DISTRIBUTOR_PAGE_TITLE;
import static specs.BaseConstant.PaymentInformation.*;
import static specs.BaseConstant.ProjectInformation.*;
import static specs.BaseConstant.SystemText.TEST_BASIC_TEXT;
import static utils.CustomFramework.*;

public class AccountsTest extends BaseTest {

    @Description("Check tabs and click them")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkOrganizationsSettings() {
        sidebarBlock.openAccounts();
        accountsPage.checkOrganizationsListFilters();
        accountsPage.openTestProject(NEW_UNIQUE_COMPANY);
        accountsPage.checkTabsInOrganizationsSettings();
        accountsPage.clickAndCheckTabs();
    }

//    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1020 ;https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1021 ;https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1065")
//    @Severity(SeverityLevel.CRITICAL)
//    @Test
//    public void checkGiftsAndDiscounts() {
//        accountsPage.openOrganizations();
//        accountsPage.openTestProject(NEW_UNIQUE_COMPANY);
//        accountsPage.checkBadgesIsDisplayed();
//        accountsPage.createDevCreditsGift(SUM, GIFTS_AND_DISCOUNT_COMMENT);
//        accountsPage.checkHistoryOfGifts();
//        accountsPage.createDiscount(DISCOUNT_PERCENT, GIFTS_AND_DISCOUNT_COMMENT);
//        accountsPage.checkHistoryOfDiscount();
//        accountsPage.openBillingOverview();
//        accountsPage.checkBillingOverviewColumnContent();
//    }

    @Description("Creating new app into Admin Tools -> Accounts -> exampleAccount -> Projects tab -> exampleProject")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    public void creatingNewApplicationIntoAccountsProject() {
        sidebarBlock.openAccounts();
        accountsPage.openTestProject(NEW_UNIQUE_COMPANY);
        accountsPage.openProjectsTab();
        accountsPage.openCreateNewApplicationIntoProject();
        accountsPage.createNewAppIntoProject(APPLICATION_TITLE, CALL_CENTER_STANDARD, COMMENT);
        accountsPage.checkCreatedApplicationIsOpened();
        accountsPage.deleteCreatedApplication();
    }

    @Description("Ticket ND-1028; https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1028")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkElevatePermissionLevel() {
        sidebarBlock.openAccounts();
        accountsPage.openTestProject(NEW_UNIQUE_COMPANY);
        accountsPage.checkPermissionLevel();
    }

    @Description("Ticket ND-1039; https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1039")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkCloudAnalysisHistory(){
        sidebarBlock.openAccounts();
        accountsPage.openTestProject(NEW_UNIQUE_COMPANY);
        accountsPage.checkCloudAnalysisHistory();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1042")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkSearchByEmail() {
        sidebarBlock.openAccounts();
        accountsPage.searchByEmail(LOGIN);
    }

    @Description("Check search by spec symbols")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkingSearchWithSpecSymbols() {
        sidebarBlock.openAccounts();
        customFramework.searchByInput(SPEC_SYMBOLS);
        accountsPage.checkSpecSymbolsAccountName(SPEC_SYMBOLS);
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1158")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkSeeAllDockersOfApplication() {
        sidebarBlock.openAccounts();
        accountsPage.openTestProject(NEW_UNIQUE_COMPANY);
        accountsPage.openProjectsTab();
        accountsPage.openTestApplication();
        accountsPage.checkSeeAllContent();
    }

    @Description("")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkCustomerSupportTab() {
        sidebarBlock.openAccounts();
        accountsPage.openTestProject(NEW_UNIQUE_COMPANY);
        accountsPage.openCustomerSupportTab();
        customerSupportPage.createTicketAccounts(TICKET_SUBJECT, TICKET_MESSAGE);
        customerSupportPage.closeTicketAccounts();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1263")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkSeeAsUser() {
        sidebarBlock.openAccounts();
        accountsPage.openingTestQweCompany(TEST_COMPANY);
        accountsPage.clickingSeeAsUser();
        accountsPage.checkValueOfActiveProjectsAndApplications();
        sidebarBlock.openingDevelopmentTools();
        sidebarBlock.openingProjects();
        accountsPage.checkingUserApplicationsSeeAsUser();
        accountsPage.clickingBackToAdmin();
    }

//    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1265")
//    @Severity(SeverityLevel.NORMAL)
//    @Test
//    public void checkNotVerifiedOrganizationSeeAsUser() {
//        organizationsPage.openOrganizations();
//        organizationsPage.openNotVerifiedOrganization();
//        organizationsPage.clickingSeeAsUserNotVerifiedOrganization();
//    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1298")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkCloudAnalysisApplicationIsOpened() {
        sidebarBlock.openAccounts();
        accountsPage.openTestProject(NEW_UNIQUE_COMPANY);
        accountsPage.openCloudAnalysisTab();
        accountsPage.checkCloudAnalysisApplication();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1291")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkCreditsManagementTableAndColumnNames() {
        sidebarBlock.openAccounts();
        accountsPage.openTestProject(NEW_UNIQUE_COMPANY);
        accountsPage.openCreditsManagementTab();
        accountsPage.checkNamesOfColumns();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1300")
    @Severity(SeverityLevel.CRITICAL)
    @Disabled
    @Test
    public void checkUserCardIsNotDisplayedInAnotherAccount() {
        sidebarBlock.openingAccount();
        sidebarBlock.openingBilling();
        sidebarBlock.openingPayment();
        paymentPage.addCreditCard();
        paymentPage.checkCardIsCreated();
        sidebarBlock.openAccounts();
        accountsPage.openTestOrganization(TEST_POPUP_COMPANY);
        accountsPage.openPaymentTab();
        accountsPage.checkUsersCardIsNotVisibleInAnotherOrg();
        accountsPage.checkAutoRechargeSettingsIsVisible();
        sidebarBlock.openingAccount();
        sidebarBlock.openingBilling();
        sidebarBlock.openingPayment();
        paymentPage.deleteCreatedCards(APPROVE_ACTION);
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1317 ; https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1311 ; https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1314")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void createDevCredits() {
        sidebarBlock.openAccounts();
        accountsPage.openTestProject(NEW_UNIQUE_COMPANY);
        accountsPage.openCreditsManagementTab();
        accountsPage.checkingCommentFields();
        accountsPage.addingDevCredits(SUM, COMMENT);
        accountsPage.checkHistoryOfGifts();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1309 ; https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1313")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkRevokeCreditsAndAttachedDocs() {
        sidebarBlock.openAccounts();
        accountsPage.openTestProject(NEW_UNIQUE_COMPANY);
        accountsPage.openCreditsManagementTab();
        accountsPage.revokingCredits(SUM, COMMENT);
        accountsPage.checkingRevokeCreditsHistory();
        accountsPage.checkingAttachedDocs();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1312")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkOperatorIsNotDisconnected() {
        loginPage.logout();
        loginPage.login(LOGIN_WITHOUT_JSON_MODIFY_PERMISSION, PASSWORD);
        sidebarBlock.openAccounts();
        accountsPage.openTestProject(NEW_UNIQUE_COMPANY);
        accountsPage.openCreditsManagementTab();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1343")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkRemainingCreditsBlockDisplayingOrgSum() {
        sidebarBlock.openAccounts();
        accountsPage.openTestPopupOrganization(TEST_POPUP_COMPANY);
        accountsPage.openCreditsManagementTab();
        accountsPage.checkingRemainingBlockSum();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1517")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void createManualCredits() {
        sidebarBlock.openAccounts();
        accountsPage.openTestProject(NEW_UNIQUE_COMPANY);
        accountsPage.openCreditsManagementTab();
        accountsPage.addingManualCredits(SUM, COMMENT);
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1545")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkApplicationsIntoOrganizationProjects() {
        sidebarBlock.openAccounts();
        accountsPage.openingTestQweCompany(TEST_COMPANY);
        accountsPage.openProjectsTab();
        accountsPage.checkingUserApplications();
    }

    @Description("Checking distributors assignment flow and that distributors is displayed in the Accounts table")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    public void distributorsAssignment() {
        sidebarBlock.openAdminTools();
        sidebarBlock.openAccounts();
        searchByInput(DISTRIBUTOR_ACCOUNT_ID);
        checkButtonName(ACCOUNT_LINK_BUTTON, DISTRIBUTOR_ACCOUNT_NAME);
        accountsPage.checkAccountInfoColumnIsEmpty(DISTRIBUTOR_COLUMN, EMPTY_TEXT);
        clickButton(ACCOUNT_LINK_BUTTON);
        checkPageTitle(ACCOUNTS_DISTRIBUTOR_PAGE_TITLE);
        clickButton(ASSIGN_DISTRIBUTOR_BUTTON);
        accountsPage.assigningDistributor(LINKED_ACCOUNT_DIS, DISTRIBUTOR_LIST_FIRST_ROW);
        accountsPage.checkDistributorsContainer(LINKED_ACCOUNT_DIS);
        sidebarBlock.openAccounts();
        searchByInput(DISTRIBUTOR_ACCOUNT_ID);
        checkButtonName(ACCOUNT_LINK_BUTTON, DISTRIBUTOR_ACCOUNT_NAME);
        accountsPage.checkAccountInfoColumn(DISTRIBUTOR_COLUMN, LINKED_ACCOUNT_DIS);
        clickButton(ACCOUNT_LINK_BUTTON);
        checkPageTitle(ACCOUNTS_DISTRIBUTOR_PAGE_TITLE);
        clickButton(DISTRIBUTOR_CONTAINER_UNLINK_BUTTON);
        clickButton(UNLINK_ACCOUNT_MODAL_PROCEED_BUTTON);
        checkElementIsDisappear(DISTRIBUTOR_CONTAINER);
    }

    @Description("Checking distributor authorization flow and that authorized distributor is displayed in the Distributors table")
    @Severity(SeverityLevel.BLOCKER)
    @Test()
    public void distributorsAuthorization() {
        sidebarBlock.openAdminTools();
        sidebarBlock.openDistributors();
        checkPageTitle(DISTRIBUTOR_PAGE_TITLE);
        searchByInput(DISTRIBUTOR_ACCOUNT_NAME);
        checkElementIsDisappear(ACCOUNT_LINK_BUTTON);
        sidebarBlock.openAccounts();
        searchByInput(DISTRIBUTOR_ACCOUNT_NAME);
        checkButtonName(ACCOUNT_LINK_BUTTON, DISTRIBUTOR_ACCOUNT_NAME);
        clickButton(ACCOUNT_LINK_BUTTON);
        checkPageTitle(ACCOUNTS_DISTRIBUTOR_PAGE_TITLE);
        accountsPage.openDistributionTab();
        accountsPage.checkAuthorizedDistributorSwitchButtonStatus(AUTHORIZED_DISTRIBUTOR_TOGGLE_OFF);
        clickButton(AUTHORIZED_DISTRIBUTOR_SWITCH_BUTTON);
        accountsPage.checkAuthorizedDistributorSwitchButtonStatus(AUTHORIZED_DISTRIBUTOR_TOGGLE_ON);
        clickButton(UPDATE_BUTTON);
        checkNotificationPopupText(DATA_UPDATED_SUCCESSFULLY);
        sidebarBlock.openDistributors();
        checkPageTitle(DISTRIBUTOR_PAGE_TITLE);
        searchByInput(DISTRIBUTOR_ACCOUNT_NAME);
        checkButtonName(ACCOUNT_LINK_BUTTON, DISTRIBUTOR_ACCOUNT_NAME);
        clickButton(ACCOUNT_LINK_BUTTON);
        accountsPage.openDistributionTab();
        accountsPage.checkAuthorizedDistributorSwitchButtonStatus(AUTHORIZED_DISTRIBUTOR_TOGGLE_ON);
        clickButton(AUTHORIZED_DISTRIBUTOR_SWITCH_BUTTON);
        accountsPage.checkAuthorizedDistributorSwitchButtonStatus(AUTHORIZED_DISTRIBUTOR_TOGGLE_OFF);
        clickButton(UPDATE_BUTTON);
        checkModalWindow(MODAL_WINDOW_TITLE_REVOKE);
        fillingTextArea(TEST_BASIC_TEXT);
        clickButton(REVOKE_PRIVILEGES_BUTTON);
        checkNotificationPopupText(DATA_UPDATED_SUCCESSFULLY);
        accountsPage.checkAuthorizedDistributorSwitchButtonStatus(AUTHORIZED_DISTRIBUTOR_TOGGLE_OFF);
    }
}
