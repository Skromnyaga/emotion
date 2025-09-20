package specs.createNewProject;

import com.codeborne.selenide.Selenide;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pages.createNewProject.CreateNewProjectPage;
import pages.customerSupport.CustomerSupportPage;
import pages.login.LoginPage;
import pages.sidebar.SidebarBlock;
import specs.BaseTest;
import utils.CustomFramework;

import static specs.BaseConstant.Documentation.TEXT_AREA_TEXT;
import static specs.BaseConstant.LoginInformation.*;
import static specs.BaseConstant.ProjectInformation.*;

public class CreateNewProjectTest {

    private BaseTest baseTest = new BaseTest();
    private LoginPage loginPage = new LoginPage();
    private CreateNewProjectPage createNewProjectPage = new CreateNewProjectPage();
    private CustomerSupportPage customerSupportPage = new CustomerSupportPage();
    private SidebarBlock sidebarBlock = new SidebarBlock();
    private CustomFramework customFramework = new CustomFramework();

    @BeforeEach
    public void setUp() {
        baseTest.setUp();
        loginPage.loginDefaultUser(LOGIN, PASSWORD);
    }

    @AfterEach()
    public void closeBrowser(){
        Selenide.closeWebDriver();
    }

    @AfterAll()
    public static void clearBrowserCookiesAndLocalStorage(){
        Selenide.clearBrowserCookies();
    }

    @Description("")
    @Severity(SeverityLevel.BLOCKER)
    @Test
    public void creatingNewProject() {
        sidebarBlock.openingDevelopmentTools();
        sidebarBlock.openingCreateNewProject();
        createNewProjectPage.creatingNewProject(PROJECT_TITLE);
        createNewProjectPage.checkDescriptionText();
        createNewProjectPage.checkDatasetsText();
        createNewProjectPage.chooseApplication();
        createNewProjectPage.checkingDockerDeploymentPricing();
        createNewProjectPage.checkingCloudApiDeploymentPricing();
        createNewProjectPage.creatingRestrictIP(MY_IP, MY_IP_NAME);
        createNewProjectPage.checkRestrictIP();
        createNewProjectPage.deleteCreatedIP();
        createNewProjectPage.generateApiKey();
        createNewProjectPage.checkPopup();
        createNewProjectPage.creatingNewApplicationIntoProject(APPLICATION_TITLE, COMMENT);
        createNewProjectPage.checkCreatedApplication();
        createNewProjectPage.deleteCreatedApplication();
        createNewProjectPage.deleteCreatedProject();
    }

    @Description("")
    @Severity(SeverityLevel.BLOCKER)
    @Test
    public void checkingMaxAndMinTestsPerDay() {
        sidebarBlock.openingDevelopmentTools();
        sidebarBlock.openingProjects();
        createNewProjectPage.openingDockerHrpApplication();
        createNewProjectPage.changeMaxConcurrentSeats(
                TESTS_PER_DAY_VALID_VALUE,
                TESTS_PER_DAY_SECOND_VALID_VALUE,
                TESTS_PER_DAY_INVALID_VALUE);
    }

    @Description("Ticket ND-999; https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-999")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void creatingProjectWithoutCountry() {
        loginPage.loginWithoutCountry(LOGIN_USER_98, PASSWORD_USER_98);
        sidebarBlock.openingDevelopmentTools();
        createNewProjectPage.createProjectWithoutCountry(PROJECT_TITLE);
        createNewProjectPage.checkCreatedProjectWithoutCountry();
        createNewProjectPage.deleteCreatedProject();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1078 ; https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1089 ; https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1084")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkApplicationTutorialsButtons() {
        sidebarBlock.openingDevelopmentTools();
        sidebarBlock.openingCreateNewProject();
        createNewProjectPage.creatingNewProject(PROJECT_TITLE);
        createNewProjectPage.chooseApplication();
        createNewProjectPage.checkTutorialButtonsRedirect();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1210")
    @Severity(SeverityLevel.MINOR)
    @Test
    public void checkNotificationIconText() {
        sidebarBlock.openingDevelopmentTools();
        sidebarBlock.openingProjects();
        createNewProjectPage.openArchivedApplication();
        createNewProjectPage.mouseOverApplicationTypeNotificationIcon();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1223 ; https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1211")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkSecondStepIntoProjectWhenCreatingNewApplication() {
        sidebarBlock.openingDevelopmentTools();
        sidebarBlock.openingProjects();
        createNewProjectPage.openNewApplicationTemplatesIntoProject();
        createNewProjectPage.checkTextBlockIsDisplayed();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1218")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkPermissionLvlPopupWhenCreatingApplication() {
        loginPage.logout();
        loginPage.login(LOW_LEVEL_PERMISSION_LOGIN, PASSWORD);
        sidebarBlock.openingDevelopmentTools();
        createNewProjectPage.createApplicationWithoutPermissionLvl(PROJECT_TITLE);
        createNewProjectPage.checkPermissionUpgradeWindowIsDisplayed();
        createNewProjectPage.checkPermissionUpgradeModalWindowErrorText();
        createNewProjectPage.fillTextAreasInPermissionUpgradeModalWindow(TEXT_AREA_TEXT);
        sidebarBlock.openingCustomerSupport();
        customerSupportPage.closeTicket();
    }
}