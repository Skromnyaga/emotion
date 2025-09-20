package specs.analyzeNow;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.Test;
import specs.BaseTest;
import utils.CustomFramework;

import static specs.BaseConstant.AnalyzeNowHomePage.*;
import static specs.BaseConstant.LoginInformation.*;
import static specs.BaseConstant.LoginInformation.DEFAULT_USER_PASS;
import static specs.BaseConstant.PageTitles.APP_TONE_PAGE_TITLE;
import static specs.BaseConstant.SelenideElements.*;

public class AnalyzeNowPageTest extends BaseTest {

    @Description("Opening and checking applications from new main page")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    public void checkingAnalyzeNowMainPageApps() {
        analyzeNowPage.openAnalyzeNowMainPage();
        analyzeNowPage.checkAboutEmotionLogic();
        analyzeNowPage.checkFeelGptAiApp();
        analyzeNowPage.selectFeelGptAiApp();
        analyzeNowPage.openAnalyzeNowMainPage();
        analyzeNowPage.checkEmotionalDiamondApp();
        analyzeNowPage.selectEmotionalDiamondApp();
        analyzeNowPage.openAnalyzeNowMainPage();
        analyzeNowPage.checkDiscoveryReportApp();
        analyzeNowPage.selectDiscoveryReportApp();
        analyzeNowPage.openAnalyzeNowMainPage();
        analyzeNowPage.checkDevelopersZone();
        analyzeNowPage.selectDevelopersZone();
        loginPage.logout();
        loginPage.login(DEFAULT_USER_LOGIN, DEFAULT_USER_PASS);
        analyzeNowPage.checkPhoneStrip();
    }

    @Description("Checking emotional diamond popup after it's opened from discovery report")
    @Severity(SeverityLevel.BLOCKER)
    @Test
    public void checkingEmotionalDiamondHelloPopup() {
        analyzeNowPage.openAnalyzeNowMainPage();
        analyzeNowPage.selectEmotionalDiamondApp();
        sidebarBlock.openingDiscoveryReport();
        sidebarBlock.openingEmotionalDiamond();
    }

    @Description("ND-1732; ND-1722; Add new service, change it, and delete created service")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkingAddNewService() {
        analyzeNowPage.openAnalyzeNowMainPage();
        analyzeNowPage.addNewService(SERVICE_NAME, SERVICE_DESCRIPTION, SERVICE_BULLET_TITLE, SERVICE_BULLET_TEXT);
        analyzeNowPage.checkNewServiceIsCreated();
        analyzeNowPage.editNewService(EDIT_SERVICE_DESCRIPTION);
        analyzeNowPage.checkNewServiceIsChanged();
        analyzeNowPage.deleteCreatedService();
        analyzeNowPage.checkAboutEmotionLogic();
    }

    @Description("Check hello app pop-up is disappear after second click")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkingPopupWhenMovesBetweenApps() {
        analyzeNowPage.openAnalyzeNowMainPage();
        analyzeNowPage.selectEmotionalDiamondApp();
        analyzeNowPage.openAnalyzeNowMainPage();
        analyzeNowPage.selectFeelGptAiApp();
        analyzeNowPage.openAnalyzeNowMainPage();
        analyzeNowPage.selectDiscoveryReportApp();
        sidebarBlock.openingAppTone();
        sidebarBlock.openingAnalyzeFile();
        analyzeNowPage.openAnalyzeNowMainPage();
        analyzeNowPage.checkEmotionalDiamondPopupIsDisappear();
        analyzeNowPage.openAnalyzeNowMainPage();
        analyzeNowPage.checkFeelGptPopupIsDisappear();
        analyzeNowPage.openAnalyzeNowMainPage();
        analyzeNowPage.checkDiscoveryReportPopupIsDisappear();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1845")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkingSetNewHomePageAppTone() {
        sidebarBlock.openingAppTone();
        customFramework.setNewHomePage();
        loginPage.logout();
        loginPage.login(LOGIN, PASSWORD);
        CustomFramework.checkPageTitle(APP_TONE_PAGE_TITLE);
        analyzeNowPage.openAnalyzeNowMainPage();
        customFramework.setNewHomePage();
        loginPage.logout();
        loginPage.login(LOGIN, PASSWORD);
        customFramework.checkingHomePageAfterLogin(ICON_ON_ANALYZE_PAGE);
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1845")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void CancelSetNewHomePageAppTone() {
        sidebarBlock.openingAppTone();
        customFramework.cancelSetHomePage();
        loginPage.logout();
        loginPage.login(LOGIN, PASSWORD);
        customFramework.checkingHomePageAfterLogin(ICON_ON_ANALYZE_PAGE);
    }
}
