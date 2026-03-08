package specs;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import pages.Translations.TranslationsPage;
import pages.adminTools.adminReports.PaymentsReportPage;
import pages.adminTools.emailBroadcast.EmailBroadcastPage;
import pages.administrationSettings.notificationsTemplates.NotificationsTemplatesPage;
import pages.administrationSettings.applicationType.ApplicationTypePage;
import pages.administrationSettings.research.UploadFilesPage;
import pages.administrationSettings.roles.RolesPage;
import pages.administrationSettings.systemSettings.SystemSettingsPage;
import pages.administrationSettings.systemText.SystemTextPage;
import pages.analyzeNow.*;
import pages.billing.OverviewPage;
import pages.billing.PaymentPage;
import pages.createNewProject.CreateNewProjectPage;
import pages.customerSupport.CustomerSupportPage;
import pages.dashboard.DashboardPage;
import pages.distributors.DistributorsPage;
import pages.documentation.DocumentationPage;
import pages.documentation.EditDocsPage;
import pages.documentation.ImagePage;
import pages.login.LoginPage;
import pages.organizations.AccountsPage;
import pages.projects.ProjectsPage;
import pages.registration.RegistrationPage;
import pages.reports.ReportsPage;
import pages.account.AccountInformationPage;
import pages.account.AccountUsersPage;
import pages.account.NotificationsPage;
import pages.account.PersonalInformationPage;
import pages.sidebar.SidebarBlock;
import utils.CustomFramework;
import utils.ProfilesMethods;
import utils.TestConfig;

import static com.codeborne.selenide.Selenide.open;
import static specs.BaseConstant.LoginInformation.LOGIN;
import static specs.BaseConstant.LoginInformation.PASSWORD;
import static specs.BaseConstant.Urls.DEV_ORG_URL;

public class BaseTest {

    protected LoginPage loginPage = new LoginPage();
    protected RegistrationPage registrationPage = new RegistrationPage();
    protected CustomerSupportPage customerSupportPage = new CustomerSupportPage();
    protected CreateNewProjectPage createNewProjectPage = new CreateNewProjectPage();
    protected PersonalInformationPage personalInformationPage = new PersonalInformationPage();
    protected AccountInformationPage organizationInformationPage = new AccountInformationPage();
    protected ImagePage imagePage = new ImagePage();
    protected EditDocsPage editDocsPage = new EditDocsPage();
    protected DocumentationPage documentationPage = new DocumentationPage();
    protected ApplicationTypePage applicationTypePage = new ApplicationTypePage();
    protected RolesPage rolesPage = new RolesPage();
    protected UploadFilesPage uploadFilesPage = new UploadFilesPage();
    protected AnalyzeFilePage analyzeFilePage = new AnalyzeFilePage();
    protected SystemTextPage systemTextPage = new SystemTextPage();
    protected ReportsPage reportsPage = new ReportsPage();
    protected AccountsPage accountsPage = new AccountsPage();
    protected NotificationsPage notificationsPage = new NotificationsPage();
    protected OverviewPage overviewPage = new OverviewPage();
    protected DashboardPage dashboardPage = new DashboardPage();
    protected ProjectsPage projectsPage = new ProjectsPage();
    protected PaymentPage paymentPage = new PaymentPage();
    protected SystemSettingsPage systemSettingsPage = new SystemSettingsPage();
    protected NotificationsTemplatesPage notificationsTemplatesPage = new NotificationsTemplatesPage();
    protected SidebarBlock sidebarBlock = new SidebarBlock();
    protected EmotionalDiamondPage emotionalDiamondPage = new EmotionalDiamondPage();
    protected FeelGptAiPage feelGptAiPage = new FeelGptAiPage();
    protected PaymentsReportPage paymentsReportPage = new PaymentsReportPage();
    protected EmailBroadcastPage emailBroadcastPage = new EmailBroadcastPage();
    protected DiscoveryReportPage discoveryReportPage = new DiscoveryReportPage();
    protected AppTonePage appTonePage = new AppTonePage();
    protected AnalyzeNowPage analyzeNowPage = new AnalyzeNowPage();
    protected AccountUsersPage accountUsersPage = new AccountUsersPage();
    protected CustomFramework customFramework = new CustomFramework();
    protected ProfilesMethods profilesMethods = new ProfilesMethods();
    protected TranslationsPage translationsPage = new TranslationsPage();
    protected DistributorsPage distributorsPage = new DistributorsPage();

    private static String requireValue(String value, String hint) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalStateException("Missing required test configuration: " + hint);
        }
        return value;
    }

    public void setUp() {
        Configuration.browser = TestConfig.get("test.browser", "TEST_BROWSER", "firefox");
        Configuration.browserSize = TestConfig.get("test.browserSize", "TEST_BROWSER_SIZE", "1920x1080");
        Configuration.headless = Boolean.parseBoolean(TestConfig.get("test.headless", "TEST_HEADLESS", "false"));
        Configuration.timeout = Long.parseLong(TestConfig.get("test.timeoutMs", "TEST_TIMEOUT_MS", "10000"));
        Configuration.pageLoadTimeout = Long.parseLong(TestConfig.get("test.pageLoadTimeoutMs", "TEST_PAGELOAD_TIMEOUT_MS", "60000"));
        open(TestConfig.get("test.baseUrl", "TEST_BASE_URL", DEV_ORG_URL));

    }

    @BeforeEach()
    public void init() {
        setUp();
        String login = requireValue(TestConfig.get("test.login", "TEST_LOGIN", LOGIN), "test.login / TEST_LOGIN");
        String password = requireValue(TestConfig.get("test.password", "TEST_PASSWORD", PASSWORD), "test.password / TEST_PASSWORD");
        loginPage.login(
                login,
                password
        );
    }

    @AfterEach()
    public void closeBrowser(){
        Selenide.clearBrowserLocalStorage();
        Selenide.closeWebDriver();
    }

    @AfterAll()
    public static void clearBrowserCookiesAndLocalStorage(){
        Selenide.clearBrowserCookies();
    }

    public void tearDown(){
        Selenide.closeWebDriver();
    }
}
