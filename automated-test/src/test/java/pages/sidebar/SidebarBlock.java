package pages.sidebar;

import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class SidebarBlock {

    private final SelenideElement closeIconNumberVerification = $x("//div[@class='modal-close']");
    private final SelenideElement pageTitle = $x("//div[@class='breadcrumbs__title']");
    private final SelenideElement bodyTitle = $x("//div[@class='body-title']");
    private final SelenideElement bodyText = $x("//div[@class='body-text']");
    private final SelenideElement baseCheckbox = $x("//label[@class='base-checkbox']");
    private final SelenideElement breadcrumbs = $x("//div[@class='breadcrumbs']");
    private final SelenideElement activityBreadcrumbsItemName = $x("//div[@class='breadcrumbs__item breadcrumbs__item-active']");
    private final SelenideElement activityFeelGptBreadcrumbsItemName = $x("//div[@class='breadcrumbs__item'][2]");
    private final SelenideElement analyzeNowSidebar = $x("//div[contains(text(),'Analyze Now')]");
    private final SelenideElement feelGptAi = $x("//span[normalize-space()='FeelGPT.AI']");
    private final SelenideElement emotionalDiamond = $x("//span[normalize-space()='Emotional Diamond']");
    private final SelenideElement discoveryReport = $x("//span[normalize-space()='Discovery Report']");
    private final SelenideElement appTone = $x("//span[normalize-space()='AppTone']");
    private final SelenideElement analyzeFile = $x("//span[normalize-space()='Analyze File']");
    private final SelenideElement developmentTools = $x("//div[@class='sidebar__group dev-zone']");
    private final SelenideElement projects = $x("//a[@href='/projects']//span[@class='sidebar_item-text'][normalize-space()='Projects']");
    private final SelenideElement reportsSidebar = $x("//div[contains(text(),'Reports')]");
    private final SelenideElement adminTools = $x("//div[contains(text(),'Admin Tools')]");
    private final SelenideElement adminSettings = $x("//div[contains(text(),'Admin Tools')]/../..//span[text()='Settings']");
    private final SelenideElement notificationTemplates = $x("//div[contains(@class, 'sidebar_item')]//a[@href='/admin/notification_templates']");
    private final SelenideElement account = $x("//div[@class='sidebar__group__header--title'][text()='Account']");
    private final SelenideElement billingPayment = $x("//a[normalize-space()='Payment']");
    private final SelenideElement emailBroadcast = $x("//span[normalize-space()='Email Broadcast']");
    private final SelenideElement documentationButton = $x("//a[@href=\"/documentation\"]");
    private static final SelenideElement customerSupportButton = $x("//span[normalize-space()='Customer Support']");
    private static final SelenideElement customerSupportManagementButton = $x("//span[normalize-space()='CS-Management']");
    private final SelenideElement createNewProjectButton = $x("//span[normalize-space()='Create New Project']");
    private final SelenideElement dashboard = $x("//a[@href='/dashboard']");
    private final SelenideElement projectsDevToolsButton = $x("//a[@href=\"/projects\"]");
    private final SelenideElement notificationButton = $x("//span[normalize-space()='Notifications']");
    private final SelenideElement billingButton = $x("//span[normalize-space()='Billing']");
    private final SelenideElement overviewButton = $x("//a[normalize-space()='Overview']");
    private final SelenideElement paymentButton = $x("//a[normalize-space()='Payment']");
    private final SelenideElement settingsDevToolsButton = $x("(//span[contains(text(),'Settings')])[1]");
    private final SelenideElement personalInformationButton = $x("//a[normalize-space()='Personal Information']");
    private final SelenideElement accountInformationButton = $x("//a[normalize-space()='Account Information']");
    private final SelenideElement accountUsersButton = $x("//a[normalize-space()='Account Users']");
    private final SelenideElement notificationsSettings = $x("//a[@href='/settings/notifications']");
    private final SelenideElement projectsReportsButton = $x("//a[@href=\"/reports-sites\"]");
    private final SelenideElement applicationsButton = $x("//span[normalize-space()='Applications']");
    private final SelenideElement dockersButton = $x("//span[normalize-space()='Dockers']");
    private final SelenideElement cloudRequestsButton = $x("//span[normalize-space()='Cloud Requests']");
    private final SelenideElement dockerErrorsButton = $x("//span[normalize-space()='Docker Errors']");
    private final SelenideElement accounts = $x("//span[normalize-space()='Accounts']");
    private final SelenideElement accountNotificationsSettings = $x("//div[text()='Account']/../..//span[text()='Settings']");
    private final SelenideElement notifications = $x("//span[normalize-space()='Notifications']");
    private final SelenideElement settingsAdminTollsButton = $x("(//span[contains(text(),'Settings')])[2]");
    private final SelenideElement licensesButton = $x("//span[normalize-space()='Licenses']");
    private final SelenideElement researchButton = $x("//span[normalize-space()='Research']");
    private final SelenideElement affiliatesButton = $x("//span[normalize-space()='Affiliates']");
    private final SelenideElement documentationAdminToolsButton = $x("(//span[text()='Documentation'])[1]");
    private final SelenideElement systemSettings = $x("//a[@href='/admin/settings/settings']");
    private final SelenideElement roles = $x("//a[normalize-space()='Roles']");
    private final SelenideElement permissionLevelsButton = $x("//a[normalize-space()='Permission Levels']");
    private final SelenideElement notificationTemplatesButton = $x("//a[normalize-space()='Notification Templates']");
    private final SelenideElement notificationTypesButton = $x("//a[normalize-space()='Notification Types']");
    private final SelenideElement systemText = $x("//a[normalize-space()='System Text']");
    private final SelenideElement dockerVersionsButton = $x("//a[normalize-space()='System Text']");
    private final SelenideElement licenseKeysButton = $x("//a[normalize-space()='License Keys']");
    private final SelenideElement creditKeysButton = $x("//a[normalize-space()='Credit Keys']");
    private final SelenideElement reconfigurationKeysButton = $x("//a[normalize-space()='Reconfiguration Keys']");
    private final SelenideElement analyzeFileButton = $x("//a[normalize-space()='Analyze File']");
    private final SelenideElement uploadFilesButton = $x("//a[normalize-space()='Upload Files']");
    private final SelenideElement projectsResearchAdminToolsButton = $x("//a[@href=\"/admin/research/projects\"]");
    private final SelenideElement couponTypesButton = $x("//a[normalize-space()='Coupon Types']");
    private final SelenideElement editDocsButton = $x("//a[normalize-space()='Edit docs']");
    private final SelenideElement imagesButton = $x("//a[normalize-space()='Images']");
    private final SelenideElement accountTier = $x("//a[@class='org-profile-account']");
    private final SelenideElement accountTierPopupTitle = $x("//div[@class='title'][text()='Account Tier Information']");
    private final SelenideElement currentTierBlock = $x("//div[@class='current-tier']");
    private final SelenideElement threshTierBlock = $x("//div[@class='tier-threshold']");
    private final SelenideElement discountTierBlock = $x("//div[@class='tier-discount']");
    private final SelenideElement nextTierBlock = $x("//div[@class='tier-next']");
    private final SelenideElement createNewProjectTitle = $x("//div[@class='title1']");
    private final SelenideElement gotItButton = $x("//div[@class='base-btn m-auto'][text()='Got it']");
    private final SelenideElement gotItButtonFeelGpt = $x("//div[@class='base-btn'][text()='Got it']");
    private final SelenideElement emotionalDiamondHelloPopup = $x("//div[@class='modal-content form diamond-hello-modal']");
    private final SelenideElement feelGptAiHelloPopup = $x("//div[@class='modal-content feelgpt-advisors-modal']");
    private final SelenideElement appDescription = $x("//div[@class='app-description']");
    private final SelenideElement diamondTitleIcon = $x("//*[name()='svg'][@data-name='diamond.svg']");
    private final SelenideElement feelGptAiTitleIcon = $x("//*[name()='svg'][@data-name='feelgpt.svg']");
    private final SelenideElement applicationTypes = $x("//a[normalize-space()='Application Types']");
    private final SelenideElement modalLeavePageButton = $x("//div[@class='base-btn w-50 ml-2'][text()='Leave Page']");
    private final SelenideElement discoveryReportHelloPopup = $x("//div[@class='modal-content form discovery-report-hello-modal']");
    private final SelenideElement translationsExpandMenu = $x("//span[normalize-space()='Translations']");
    private final SelenideElement translations = $x("//a[@href='/admin/translation']");
    private final SelenideElement distributorsIcon = $x("//*[name()='svg'][@data-name='distributors.svg']");
    private final SelenideElement campaignSideBarButton = $x("//span[normalize-space()='Campaigns']");
    private final SelenideElement keepEditedButton = $x("//div[@class='footer']//div[2]"); // button in the New Prompt Window when user switch to the new Plugin in the advisor settings;
    private final SelenideElement accountUsers = $x("//span[normalize-space()='Account Users']"); // button in the New Prompt Window when user switch to the new Plugin in the advisor settings;

    public void checkSidebar() {
        developmentTools.shouldBe(visible);
        developmentTools.click();
        createNewProjectButton.shouldBe(visible);
        reportsSidebar.shouldBe(visible);
        reportsSidebar.click();
        projectsReportsButton.shouldBe(visible);
        adminTools.shouldBe(visible);
        adminTools.click();
        accounts.shouldBe(visible);
    }

    public void openingAnalyzeNow() {
        if (feelGptAi.is(disappear)) {
            analyzeNowSidebar.click();
        }
        feelGptAi.shouldBe(visible);
        emotionalDiamond.shouldBe(visible);
        appTone.shouldBe(visible);
//        analyzeFile.shouldBe(visible);
    }

    public void openingAnalyzeNowWithoutDiscoveryReportAnalyzeFile() {
        if (feelGptAi.is(disappear)) {
            analyzeNowSidebar.click();
        }
        feelGptAi.shouldBe(visible);
        emotionalDiamond.shouldBe(visible);
        appTone.shouldBe(visible);
        analyzeFile.shouldNotBe(visible);
        discoveryReport.shouldNotBe(visible);
    }

    public void openingAnalyzeNowViaAppToneAdmin() {
        if (appTone.is(disappear)) {
            analyzeNowSidebar.click();
        }
        appTone.shouldBe(visible);
        feelGptAi.shouldNotBe(visible);
        emotionalDiamond.shouldNotBe(visible);
        analyzeFile.shouldNotBe(visible);
        discoveryReport.shouldNotBe(visible);
    }
    public void openingDiscoveryReport() {
        if (discoveryReport.is(disappear)) {
            developmentTools.click();
        }
        discoveryReport.click();
        sleep(3000);
        if (discoveryReportHelloPopup.is(visible)) {
            verifyHelloPopupDiscoveryReport();
        }
        pageTitle.shouldHave(text("Discovery Report"));
    }
    private void verifyHelloPopupDiscoveryReport() {
        discoveryReportHelloPopup
                .shouldBe(visible)
                .shouldHave(text("Discovery Reports"))
                .shouldHave(text("Welcome to Discovery Reports!"))
                .shouldHave(text("The Discovery Reports are designed to provide basic visualization concepts for Emotion Logic’s use-case-specific API applications. Use them as inspiration for crafting your own reports and dashboards with Emotion Logic’s analytics. Simply upload and analyze your audio files, and witness the transformation of JSON responses into informative infographics, charts, and summaries. Start exploring your data today!"))
                .shouldHave(text("Don’t show me again"));

        gotItButton.click();

        activityBreadcrumbsItemName.shouldHave(text("Discovery Reports"));
        appDescription.shouldHave(text("Discover the range of emotion datasets with these graphic reports designed to visualize Emotion Logic’s use-case-specific API applications. Choose the application that best suits your needs or try all reports to explore the full spectrum of possibilities."));
    }

    public void openingAppTone() {
        appTone.shouldBe(visible).click();
        pageTitle.shouldHave(text("AppTone"));
        breadcrumbs.shouldHave(text("AppTone"));
    }

    public void openingCampaign() {
        if (campaignSideBarButton.is(not(visible))) {
            appTone.shouldBe(visible).click();
        }
        campaignSideBarButton.shouldBe(visible).click();
    }

    public void openingAnalyzeFile() {
        analyzeFile.click();
        pageTitle.shouldHave(text("Analyze File"));
    }

    public void openingEmotionalDiamond() {
        if (emotionalDiamond.is(disappear)) {
            open("https://dev-org.nemesysco-api.com/emotional-diamond/");
        } else{
            emotionalDiamond.shouldBe(visible).click();
        }

        sleep(2000);
        if (emotionalDiamondHelloPopup.is(visible)) {
            verifyHelloPopupEmotionalDiamond();
        }
    }
    private void verifyHelloPopupEmotionalDiamond() {
        pageTitle.shouldHave(text("Emotional Diamond"));
        diamondTitleIcon.shouldBe(visible);
        activityBreadcrumbsItemName.shouldHave(text("Emotional Diamond"));
        appDescription.shouldHave(text("The Emotional Diamond is a dynamic visualizer of genuine emotions and risk indications" +
                " detected in spoken content of video or audio files. Choose Lite or Enhanced analysis to unlock deep insights," +
                " emotional profiles and a textual transcription of supported languages. The Emotional Diamond can be downloaded as a video for sharing and review."));
        gotItButton.click();
    }

    public void openingFeelGptAi() {
        if (feelGptAi.is(disappear)) {
            analyzeNowSidebar.click();
        }
        feelGptAi.shouldBe(visible).click();
        sleep(200);
        if (feelGptAiHelloPopup.is(visible)) {
            verifyHelloPopupFeelGptAi();
        }
    }

    private void verifyHelloPopupFeelGptAi() {
        pageTitle.shouldHave(text("FeelGPT Advisors: Pre-recorded file analyzers"));
        bodyTitle.shouldHave(text("FeelGPT Advisors: Smart Help, Just a Click Away"));
        bodyText.shouldHave(text("Dive into a world where technology gets personal. Have an audio clip? Whether it's for insurance" +
                " claims or call management tips, a FeelGPT expert is ready to assist. Upload your media and receive insights quickly and easily."));
        baseCheckbox.shouldHave(text("Don't show me again"));
        gotItButtonFeelGpt.shouldBe(visible);
        gotItButtonFeelGpt.click();
    }


//    public void openingFeelGptAi() {
//        if (feelGptAi.is(disappear)) {
//            analyzeNowSidebar.click();
//            feelGptAi.click();
//        } else if (feelGptAi.is(visible)) {
//            feelGptAi.click();
//        }
//        if (feelGptAiHelloPopup.is(visible)) {
//            feelGptAiHelloPopup
//                    .shouldBe(visible)
//                    .shouldHave(text(" FeelGPT Advisors: Pre-recorded file analyzers"))
//                    .shouldHave(text("FeelGPT Advisors: Smart Help, Just a Click Away"))
//                    .shouldHave(text("Dive into a world where technology gets personal. Have an audio clip? Whether it's for insurance claims or call management tips, a FeelGPT expert is ready to assist. Upload your media and receive insights quickly and easily."))
//                    .shouldHave(text("Don't show me again"));
//            gotItButtonFeelGpt.click();
//            pageTitle.shouldHave(text("FeelGPT Advisors: Pre-recorded file analyzers"));
//            feelGptAiTitleIcon.shouldBe(visible);
//            activityFeelGptBreadcrumbsItemName.shouldHave(text("FeelGPT Advisors: Pre-recorded file analyzers"));
//            appDescription.shouldHave(text("Designed to revolutionize the way you gather and utilize audio input across a wide range of professional fields. FeelGPT Advisors offers a comprehensive and efficient solution to capture, transcribe, analyse, and derive insights from spoken content. Select your Advisor and explore the transformative capabilities of our advanced audio management solution today."));
//        }
//        pageTitle.shouldHave(text("FeelGPT Advisors: Pre-recorded file analyzers"));
//    }

    public void openAdminTools() {
        if (modalLeavePageButton.is(visible)) {
            modalLeavePageButton.click();
        }
        adminTools.shouldBe(visible).click();
        //need add asserts to admin tools is displayed
    }

    public void openApplicationsTypes() {
        if (applicationTypes.is(disappear)) {
            adminSettings.click();
            if (keepEditedButton.is(visible)) {
                keepEditedButton.click();
            }
        }
        applicationTypes.shouldBe(visible).click();
    }

    public void openingAdminSettings() {
        if (applicationTypes.is(disappear)) {
            adminSettings.click();
        }
//        adminSettings.click();
        //assert
    }

    public void openingNotificationTemplates() {
        executeJavaScript("arguments[0].click();", notificationTemplates);
        pageTitle.shouldHave(text("Notification Templates"));
    }

    public void openingRoles() {
        roles.click();
        pageTitle.shouldHave(text("Roles"));
    }

    public void openingSystemSettings() {
        systemSettings.click();
        pageTitle.shouldHave(text("Settings"));
    }

    public void openingSystemText() {
        systemText.click();
        pageTitle.shouldHave(text("System Text"));
    }

    public void openingEmailBroadcast() {
        emailBroadcast.click();
        pageTitle.shouldHave(text("Email Broadcast"));
    }

    public void openingDevelopmentTools() {
        developmentTools.click();
        createNewProjectButton.shouldBe(visible);
        discoveryReport.shouldBe(visible);
    }

    public void openingProjects() {
        if (projects.is(disappear)) {
            developmentTools.click();
            projects.shouldBe(visible);
            projects.click();
        }
        if (pageTitle.is(text("Dashboard"))) {
            projects.click();
        }
        else {
            projects.click();
        }
        pageTitle.shouldHave(text("Projects"));
    }

    public void openingCreateNewProject() {
        createNewProjectButton.click();
        createNewProjectTitle.shouldHave(text("Let’s get started!"));
    }

    public void openingDashboard() {
        if (dashboard.is(disappear)) {
            developmentTools.click();
            dashboard.click();
        } else if (pageTitle.is(disappear)) {
            dashboard.click();
        }
        pageTitle.shouldHave(text("Dashboard"));
    }

    public void openAccounts() {
        if (accounts.is(disappear)) {
            adminTools.click();
            accounts.click();
        } else if (pageTitle.is(disappear)) {
            accounts.click();
        } else accounts.click();
        pageTitle.shouldHave(text("Accounts"));
    }

    public void openingReports() {
        reportsSidebar.click();
        //need add asserts to report is displayed
    }

    public void openingAccount() {
        account.shouldBe(visible).click();
        //need add asserts to account is displayed
    }

    public void openingNotificationsSettings() {
        accountNotificationsSettings.click();
        pageTitle.shouldHave(text("Notifications"));
    }

    public void openingNotifications() {
        notifications.click();
        pageTitle.shouldHave(text("Notifications"));
    }

    public void openingBilling() {
        if (billingPayment.is(disappear)) {
            billingButton.click();
        } else if (billingPayment.is(visible)) {
            overviewButton.shouldBe(visible);
            billingPayment.shouldBe(visible);
        }
    }

    public void openingOverview() {
        if (overviewButton.is(disappear)) {
            if (billingButton.is(disappear)) {
                accounts.click();
            }
            billingButton.click();
        }
        overviewButton.click();
        pageTitle.shouldHave(text("Overview"));
    }

    private final SelenideElement importantNoticeModalWindow = $x("//div[@class='modal-content form']");
    private final SelenideElement leavePageButton = $x("//div[@class='base-btn w-50 ml-2']");
    public void openingPayment() {
        billingPayment.shouldBe(visible);
        billingPayment.click();
        if (importantNoticeModalWindow.is(visible)) {
            leavePageButton.click();
        }
        pageTitle.shouldHave(text("Payment Settings"));
    }

    public void openingAccountTier() {
        accountTier.click();
        accountTierPopupTitle.shouldHave(text("Account Tier Information"));
    }

    public void checkingAccountTierBlocks() {
        currentTierBlock
                .shouldBe(visible)
                .shouldHave(text("Your current account tier"))
                .shouldHave(text("Platinum"));
        threshTierBlock
                .shouldBe(visible)
                .shouldHave(text(" $10,000 monthly credits"));
        discountTierBlock
                .shouldBe(visible)
                .shouldHave(text("25%"));
        nextTierBlock
                .shouldBe(visible)
                .shouldHave(text("Congrats! Top tier reached!"));
    }

    public void openingCustomerSupport() {
        customerSupportButton.click();
        pageTitle
                .shouldBe(visible)
                .shouldHave(text("Customer Support"));
    }

    public void openingCustomerSupportManagement() {
        customerSupportManagementButton.click();
        pageTitle
                .shouldBe(visible)
                .shouldHave(text("CS-Management"));
    }

    public void openTranslations() {
        if (translations.is(disappear)) {
            translationsExpandMenu.click();
            translations.click();
        } else if (translationsExpandMenu.is(disappear)) {
            adminTools.click();
            if (translations.is(visible)) {
                translations.click();
            } else {
                translations.is(disappear);
                translationsExpandMenu.click();
                translations.click();
            }
        }
        pageTitle
                .shouldBe(visible)
                .shouldHave(text("Translations"));
    }

    public void openDistributors() {
        if (distributorsIcon.is(disappear)) {
            adminTools.click();
            distributorsIcon.click();
        } else {
            distributorsIcon.click();
        }
        pageTitle.shouldHave(text("Admin Tools - Distributors"));
    }

    public void openingAccountUsers () {
        accountUsers.shouldBe(visible).click();
    }
}
