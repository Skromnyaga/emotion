package specs.login;

import com.codeborne.selenide.Selenide;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pages.analyzeNow.AnalyzeNowPage;
import pages.dashboard.DashboardPage;
import pages.login.LoginPage;
import specs.BaseTest;

import static specs.BaseConstant.LoginInformation.*;

//@Execution(ExecutionMode.CONCURRENT)
public class LoginTest {

    private BaseTest baseTest = new BaseTest();
    private LoginPage loginPage = new LoginPage();
    private AnalyzeNowPage analyzeNowPage = new AnalyzeNowPage();
    private DashboardPage dashboardPage = new DashboardPage();

    @BeforeEach
    public void setUp() {
        baseTest.setUp();
    }

    @AfterEach()
    public void closeBrowser(){
        Selenide.closeWebDriver();
    }

    @AfterAll()
    public static void clearBrowserCookiesAndLocalStorage(){
        Selenide.clearBrowserCookies();
    }

    @Description("Open login page and logging with correct log/pass")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void loginTestPositive() {
        loginPage.login(LOGIN, PASSWORD);
        loginPage.checkLoginSuccessful();
    }

    @Description("User can Log in with the same email but a different case")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void loginTestWithDifferentCase() {
        loginPage.login(EXIST_LOGIN_WITH_DIFFERENT_CASE, DEFAULT_USER_PASS);
        loginPage.checkLoginSuccessful();
    }

    @Description("Open login page and logging with incorrect log/pass")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void loginTestNegative() {
        loginPage.invalidLogin(INCORRECT_LOGIN, INCORRECT_PASSWORD);
        loginPage.checkLoginUnsuccessful();
    }

    @Description("Ticket ND-874; User have roles System operator and Licenses manager; https://tahion-pro.youtrack.cloud/agiles/141-3/current?query=%23%7BReported%20by%20me%7D%20&issue=ND-874")
    @Severity(SeverityLevel.BLOCKER)
    @Test
    public void loginWithRoleSoAndLm() {
        loginPage.loginWithRolesSOAndLM(ROLES_LOGIN, ROLES_PASS);
        loginPage.checkLoginSuccessful();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1071")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkForgotPassAndBackToLogButtons() {
        loginPage.checkForgotPasswordAndBackButtons();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1333")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void sendEmailForgotPassword() {
        loginPage.sendingPasswordReset(LOGIN);
        loginPage.checkPasswordResetPopup();
    }

    @Description("ND-1406")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkingFooterBlockLvaTeachResearchedBy() {
        loginPage.checkingLvaTeachFooterBlock();
    }

    @Description("ND-1585")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void backToLoginButtonFromHavingTroublePage() {
        loginPage.checkingBackToLoginButton();
    }

    @Description("ND-1737; User with activities see Dashboard, and user without activities see Analyze now page")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkMainPageOfNewUser() {
        loginPage.login(LOW_LEVEL_PERMISSION_LOGIN, PASSWORD);
        analyzeNowPage.checkAboutEmotionLogic();
        loginPage.logout();
        loginPage.login(LOGIN, PASSWORD);
        analyzeNowPage.checkAboutEmotionLogic();
    }
}