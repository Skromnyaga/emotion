package specs.analyzeNow;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import specs.BaseTest;

import static specs.BaseConstant.Accounts.ACCOUNT_ID;
import static specs.BaseConstant.Accounts.NEW_UNIQUE_COMPANY;
import static specs.BaseConstant.AppToneErrors.NOTIFY_TOO_LOW_BALANCE;
import static specs.BaseConstant.AppToneData.*;
import static specs.BaseConstant.LoginInformation.*;
import static specs.BaseConstant.SelenideElements.*;

public class AppToneCampaignTest extends BaseTest {

    @Description("Check that user can create and delete AppTone Campaigns")
    @Severity(SeverityLevel.BLOCKER)
    @Test
    public void smokeTestForCreatingDeletingAppToneCampaign() {
        loginPage.logout();
        loginPage.login(DEFAULT_APPTONE_USER, PASSWORD2);
        sidebarBlock.openingAnalyzeNow();
        sidebarBlock.openingAppTone();
        sidebarBlock.openingCampaign();
        appTonePage.createAppToneCampaign(CAMPAIGN_NAME);
        appTonePage.clickOnTheBackButtonInTheSettings();
        appTonePage.checkThatCampaignExistInTheTable(CAMPAIGN_NAME);
        appTonePage.clickOnTheFirstCampaignInTheTable();
        appTonePage.deleteCampaignInTheSettings();
        sidebarBlock.openingCampaign();
        appTonePage.checkThatCampaignIsNotExistInTheTable(CAMPAIGN_NAME);
    }

    @Description("Check that statuses of the campaign is correct")
    @Severity(SeverityLevel.BLOCKER)
    @Test
    public void checkStatusesOfTheCampaigns() {
        //Log in and create Campaign
        loginPage.logout();
        loginPage.login(DEFAULT_APPTONE_USER, PASSWORD2);
        sidebarBlock.openingAnalyzeNow();
        sidebarBlock.openingAppTone();
        sidebarBlock.openingCampaign();
        appTonePage.createAppToneCampaign(CAMPAIGN_NAME);
        //Check new status for the campaign
        appTonePage.checkStatusOfTheCampaignInTheSettings(NEW_STATUS_CAMPAIGN);
        appTonePage.clickOnTheBackButtonInTheSettings();
        appTonePage.checkStatusOfTheCampaignInTheTable(NEW_STATUS_CAMPAIGN);
        //Open settings of the campaign
        appTonePage.clickOnTheFirstCampaignInTheTable();
        appTonePage.clickOnTheStartButton();
        //Check ongoing status for the campaign
        appTonePage.checkStatusOfTheCampaignInTheSettings(ONGOING_STATUS_CAMPAIGN);
        appTonePage.clickOnTheBackButtonInTheSettings();
        appTonePage.checkStatusOfTheCampaignInTheTable(ONGOING_STATUS_CAMPAIGN);
        //Open settings of the campaign
        appTonePage.clickOnTheFirstCampaignInTheTable();
        appTonePage.clickOnThePauseButton();
        //Check paused status of the campaign
        appTonePage.checkStatusOfTheCampaignInTheSettings(PAUSED_STATUS_CAMPAIGN);
        appTonePage.clickOnTheBackButtonInTheSettings();
        appTonePage.checkStatusOfTheCampaignInTheTable(PAUSED_STATUS_CAMPAIGN);
        //Open settings and delete campaigns
        appTonePage.clickOnTheFirstCampaignInTheTable();
        appTonePage.deleteCampaignInTheSettings();
    }

    @Description("Check that user with read permissions can't create, delete, start Campaigns")
    @Severity(SeverityLevel.BLOCKER)
    @Test
    public void checkCampaignForReadUserPermissions() {
        loginPage.logout();
        loginPage.login(USER_WITH_CAMPAIGN_READ_PERMISSION, DEFAULT_USER_PASS);
        sidebarBlock.openingAnalyzeNowWithoutDiscoveryReportAnalyzeFile();
        sidebarBlock.openingAppTone();
        sidebarBlock.openingCampaign();
        appTonePage.checkCampaignReadPermissionsCampaignPage();
        sidebarBlock.openingAppTone();
        appTonePage.openHistoryTab();
        appTonePage.checkCampaignReadPermissionHistoryTab();
    }

    @Description("Check that user without read and edit permissions can't see Campaigns elements")
    @Severity(SeverityLevel.BLOCKER)
    @Test
    public void checkCampaignFoUserWithoutReadAndEditPermissions() {
        loginPage.logout();
        loginPage.login(USER_WITHOUT_CAMPAIGN_READ_EDIT_PERMISSION, DEFAULT_USER_PASS);
        sidebarBlock.openingAnalyzeNowWithoutDiscoveryReportAnalyzeFile();
        sidebarBlock.openingAppTone();
        appTonePage.checkCampaignWithoutReadAndEditPermissionsCampaignPage();
        sidebarBlock.openingAppTone();
        appTonePage.openHistoryTab();
        appTonePage.checkCampaignWithoutReadAndEditPermissionsHistoryTab();
    }

    @Description("Check that user can delete AppTone Campaigns from the Table page")
    @Severity(SeverityLevel.BLOCKER)
    @Test
    public void checkDeletionOfTheCampaignFromTheTablePage() {
        loginPage.logout();
        loginPage.login(DEFAULT_APPTONE_USER, PASSWORD2);
        sidebarBlock.openingAnalyzeNow();
        sidebarBlock.openingAppTone();
        sidebarBlock.openingCampaign();
        appTonePage.createAppToneCampaign(CAMPAIGN_NAME);
        appTonePage.clickOnTheBackButtonInTheSettings();
        appTonePage.checkThatCampaignExistInTheTable(CAMPAIGN_NAME);
        appTonePage.deleteCampaignInTheTable();
        appTonePage.checkThatCampaignIsNotExistInTheTable(CAMPAIGN_NAME);
    }
}

