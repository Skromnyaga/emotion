package pages.dashboard;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class DashboardPage {

    private final SelenideElement developmentTools = $x("//div[text()=\"Developers' Zone\"]");
    private final SelenideElement sidebarDashboard = $x("//span[normalize-space()='Dashboard']");
    private final SelenideElement pageTitle = $x("//div[@class='breadcrumbs__title']");
    private final SelenideElement elevatePermissionLevelButton = $x("(//div[@class='icon green'])[1]");
    private final SelenideElement modalWindowMissingDetails = $x("//div[@class='modal-content onboarding-perm-request']");
    private final SelenideElement modalWindowMissingDetailsHeader = $x("//div[@class='modal-content onboarding-perm-request']//div[@class='header']");
    private final SelenideElement doItLaterButton = $x("//div[@class='base-btn base-btn-outline ml-2']");
    private final SelenideElement completeDetailsButton = $x("//div[text()='Complete Details']");
    private final SelenideElement allProjectsDropDown = $x("//div[@class='multiselect']");
    private final SelenideElement applicationDockerHrp = $x("//li[@id='multiselect-option-48b1c497-4551-45c5-9600-305d437ab5a3']");
    private final SelenideElement allApplicationsDropDown = $x("(//div[@class='multiselect'])[2]");
    private final SelenideElement daysDropDown = $x("(//div[@class='multiselect'])[3]");
    private final SelenideElement selectDropDownProject = $x("//li[@id='multiselect-option-48b1c497-4551-45c5-9600-305d437ab5a3']");
    private final SelenideElement selectDropDownApplication = $x("//li[@id='multiselect-option-a4d4d48d-b81d-41b9-aac6-5f7debbc5957']//span[contains(text(),'dockerHRPtest')]");
    private final SelenideElement selectDropDownDays = $x("//span[normalize-space()='Last 12 months']");
    private final SelenideElement usagePercent = $x("//tbody/tr/td[5]/div[1]");
    private final SelenideElement dashboardLicenseStatusFilter = $x("//div[@id='app']//th[7]//div[1][1]//div[1]//div[1]//*[name()='svg']");
    private final SelenideElement dockerFlexButton = $x("//tbody/tr[1]/td[3]/div[1]");
    private final SelenideElement dockerTable = $x("//div[@class='base-table']");
    private final SelenideElement totalRequestsButton = $x("//div[@class='total-badge total']//div[@class='btn-link see-all'][text()='Cloud Requests']");
    private final SelenideElement successfulRequestsButton = $x("//div[@class='total-badge success']//div[@class='btn-link see-all'][text()='Cloud Requests']");
    private final SelenideElement failedRequestsButton = $x("//div[@class='total-badge errors']//div[@class='btn-link see-all'][text()='Cloud Requests']");
    private final SelenideElement dockerErrorsButton = $x("//div[@class='btn-link see-all mx-2'][text()='Docker Errors']");
    private final SelenideElement cloudErrorsButton = $x("//div[@class='btn-link see-all'][text()='Cloud Errors']");
    private final SelenideElement emptyInfoTextInChart = $x("//div[@class='d-flex flex-row gap-2 mb-4 px-4']//div[@class='no-chart-data-text chart-graph'][contains(text(),'There is no data yet for this chart')]");
    private final SelenideElement activeProjectsHeaderButton = $x("//div[@class='icon']");
    private final SelenideElement activeApplicationHeaderButton = $x("(//div[@class='icon'])[2]");
    private final SelenideElement notificationHeaderIcon = $x("//*[@data-name='notifications.svg']");
    private final SelenideElement notificationModalWindow = $x("//div[@class='notification-modal']");
    private final SelenideElement notificationMessage = $x("(//div[@class='notification-text'])[1]");
    private final SelenideElement notificationTableMessage = $x("(//div[@class='notifications-text mt-1'])[2]");
    private final SelenideElement notificationItemActive = $x("//tr[@class='notifications-item active']");
    private final SelenideElement closeIconModalWindow = $x("//div[@class='modal-close']");
    private final SelenideElement submitButton = $x("//div[@class='base-btn mx-auto']");
    private final SelenideElement clearIconDateFilter = $(".dp__icon.dp__clear_icon.dp__input_icons");

    public void checkModalWindowElevatePermission() {
        elevatePermissionLevelButton.click();
        modalWindowMissingDetails.shouldBe(visible);
        modalWindowMissingDetailsHeader.shouldHave(text("Permission upgrade request"));
        modalWindowMissingDetails.shouldHave(text("Due to the sensitivity and security level related with the advanced services, in order to upgrade your permission level, we need to learn more about the intended use of the service. Please provide as much information about the use-case etc."));
        closeIconModalWindow.click();
    }

    public void clickDockerFlexButton() {
        dashboardLicenseStatusFilter.click();
        dockerFlexButton.click();
        pageTitle.shouldBe(visible);
        pageTitle.shouldHave(text("Docker"));
        if (dockerTable.is(disappear)) {
            clearIconDateFilter.click();
        }
        dockerTable.shouldBe(visible);
    }

    public void checkDashboardDropDowns() {
        allProjectsDropDown.click();
        selectDropDownProject.click();
        allApplicationsDropDown.click();
        selectDropDownApplication.click();
        daysDropDown.click();
        selectDropDownDays.click();
    }

    public void checkChartTextWithEmptyInfo() {
        allProjectsDropDown.click();
        applicationDockerHrp.click();
        emptyInfoTextInChart.shouldHave(text("There is no data yet for this chart\n" +
                "but it will be updated according to your services consumption."));
    }

    public void checkRequestsAndErrorTypesButtons() {
        if (totalRequestsButton.is(disappear)) {
            daysDropDown.click();
            selectDropDownDays.click();
        }
        totalRequestsButton.shouldBe(visible);
        successfulRequestsButton.shouldBe(visible);
        failedRequestsButton.shouldBe(visible);
        if (dockerErrorsButton.is(disappear)) {
            daysDropDown.click();
            selectDropDownDays.click();
        }
        dockerErrorsButton.shouldBe(visible);
        dockerErrorsButton.click();
        pageTitle.shouldHave(text("Docker Errors"));
        sidebarDashboard.click();
        if (cloudErrorsButton.is(disappear)) {
            daysDropDown.click();
            selectDropDownDays.click();
        }
        cloudErrorsButton.shouldBe(visible);
        cloudErrorsButton.click();
        pageTitle.shouldHave(text("Cloud Requests"));
    }

    public void checkActiveHeaderActiveButtons() {
        activeProjectsHeaderButton.shouldBe(visible);
        activeProjectsHeaderButton.click();
        pageTitle.shouldHave(text("Projects"));
        activeApplicationHeaderButton.shouldBe(visible);
        activeApplicationHeaderButton.click();
        pageTitle.shouldHave(text("Applications"));
        if (sidebarDashboard.is(disappear)) {
            developmentTools.click();
        }
        sidebarDashboard.click();
        pageTitle.shouldHave(text("Dashboard"));
    }

    public void checkNotificationMessageIsClickable() {
        notificationHeaderIcon.shouldBe(visible);
        notificationHeaderIcon.click();
        notificationModalWindow.shouldBe(visible);
        notificationMessage.click();
    }

    public void checkNotificationModuleIsOpened() {
        pageTitle.shouldBe(visible);
        pageTitle.shouldHave(text("Notifications"));
        notificationTableMessage.shouldBe(visible);
        notificationTableMessage.click();
        notificationItemActive.shouldBe(visible);
    }
}
