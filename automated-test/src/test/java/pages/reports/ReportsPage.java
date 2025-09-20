package pages.reports;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class ReportsPage {

    private final SelenideElement sidebarReports = $x("//div[contains(text(),'Reports')]");
    private final SelenideElement dockerModule = $x("//a[normalize-space()='Dockers']");
    private final SelenideElement applicationModule = $x("//a[normalize-space()='Applications']");
    private final SelenideElement projectModule = $x("//a[@href='/reports-sites']//span[@class='sidebar_item-text']");
    private final SelenideElement cloudRequestsModule = $x("//a[normalize-space()='Cloud Requests']");
    private final SelenideElement dockerErrorsModule = $x("//a[normalize-space()='Docker Errors']");
    private final SelenideElement cancelDateFormat = $x("(//*[name()='svg'][@class='dp__icon dp__clear_icon dp__input_icons'])[1]");
    private final SelenideElement notificationIcon = $x("(//div[@class='cursor-pointer'])[2]");
    private final SelenideElement cloudRequestInfoModalWindow = $x("//div[@class='modal-content w768']");
    private final SelenideElement modalInfoTitle = $x("//div[contains(text(),'Cloud Request Info')]");
    private final SelenideElement isPcmInfo = $x("(//div[@class='request-info-item'])[4]");
    private final SelenideElement pageTitle = $x("//div[@class='breadcrumbs__title']");
    private final SelenideElement dockerFlexButton = $x("//div[contains(text(),'teetwtwetwet 124123432423')]");
    private final SelenideElement paginator = $x("//div[@class='d-flex justify-content-between my-3']");
    private final SelenideElement thirdPage = $x("//div[@class='px-2'][normalize-space()='3']");
    private final SelenideElement exampleDocker = $x("//div[contains(text(),'160323 Test application eee')]");
    private final SelenideElement projectStatusSuspended = $x("//div[text()='suspended']");
    private final SelenideElement projectStatusActive = $x("//div[text()='active']");
    private final SelenideElement projectStatusArchived = $x("//div[text()='archived']");
    private final SelenideElement nameFilter = $x("(//th)[1]");
    private final SelenideElement appNameFilter = $x("(//th)[2]");
    private final SelenideElement projectFilter = $x("(//th)[3]");
    private final SelenideElement dockerAccountNameFilter = $x("(//th)[4]");
    private final SelenideElement systemIdFilter = $x("(//th)[5]");
    private final SelenideElement versionFilter = $x("(//th)[6]");
    private final SelenideElement capacityFilter = $x("(//th)[7]");
    private final SelenideElement creditsFilter = $x("(//th)[8]");
    private final SelenideElement activeSinceFilter = $x("(//th)[9]");
    private final SelenideElement lastCommunicationDateFilter = $x("(//th)[10]");
    private final SelenideElement expirationDateFilter = $x("(//th)[11]");
    private final SelenideElement projectNameFilter = $x("//div[text()=' Project Name']");
    private final SelenideElement numberOfApplicationsFilter = $x("//div[text()=' Number of Applications']");
    private final SelenideElement lastActivityFilter = $x("//div[text()=' Last Activity']");
    private final SelenideElement lastThirtyDaysActivityFilter = $x("//div[text()=' Last 30 days Charge']");
    private final SelenideElement statusFilter = $x("//div[text()=' Status']");
    private final SelenideElement dateFilter = $x("//div[text()=' Date']");
    private final SelenideElement errorColumn = $x("//div[text()=' Error']");
    private final SelenideElement audioLengthColumn = $x("//div[text()=' Audio Length']");
    private final SelenideElement clientIpColumn = $x("//div[text()=' Client Ip']");
    private final SelenideElement requestIdColumn = $x("//div[text()=' RequestId']");
    private final SelenideElement costColumn = $x("//div[text()=' Cost']");
    private final SelenideElement errorTypeFilter = $x("//div[text()=' Error Type']");
    private final SelenideElement counterFilter = $x("//div[text()=' Counter']");
    private final SelenideElement timeIntervalFilter = $x("//div[text()=' Time Interval']");
    private final SelenideElement applicationNameFilter = $x("//div[text()=' Application Name']");
    private final SelenideElement dockerNameFilter = $x("//div[text()=' Docker Name']");
    private final SelenideElement fileNotFoundError = $x("//td[normalize-space()='File not Found']");
    private final SelenideElement errorCounter = $x("//div[text()=' 2']");
    private final SelenideElement projectName = $x("//td/div/div[text()='test 1379']");
    private final SelenideElement applicationName = $x("(//td/div/div[text()='test 1379'])[2]");
    private final SelenideElement dockerName = $x("(//td/div/div[text()='test 1379'])[3]");
    private final SelenideElement closeButton = $x("//div[@class='base-btn base-btn-outline'][text()='Close']");
    private final SelenideElement csvFileIcon = $x("//a[@class='btn-export']//*[name()='svg']");
    private final SelenideElement csvFileIconSecond = $x("//span[@class='cursor-pointer mr-2']//*[name()='svg']");
    private final SelenideElement applicationAppNameFilter = $x("//div[text()=' App Name']");
    private final SelenideElement appTypeFilter = $x("//div[text()=' App Type']");
    private final SelenideElement appNotesFilter = $x("//div[text()=' Notes']");
    private final SelenideElement appMonthlyChargeFilter = $x("//div[text()=' Monthly Charge']");
    private final SelenideElement dateRangeButton = $x("//input[@placeholder='Choose dates range']");
    private final SelenideElement yearsOverlay = $x("//div[@aria-label='Open years overlay']");
    private final SelenideElement yearTwentyThree = $x("//div[@class='dp__overlay_cell dp__overlay_cell_pad'][text()='2023']");
    private final SelenideElement monthsOverlay = $x("//div[@aria-label='Open months overlay']");
    private final SelenideElement mayMonth = $x("//div[@class='dp__overlay_cell dp__overlay_cell_pad'][text()='May']");
    private final SelenideElement dateFive = $x("//div[@class='dp__cell_inner dp__pointer dp__date_hover'][text()='5']");
    private final SelenideElement dateRangeSelectButton = $x("//span[@class='dp__action dp__select']");
    private final SelenideElement dateRangeTestProject = $x("//div[@class='d-flex link-btn'][text()='951 test']");
    private final SelenideElement cloudReportFirstLine = $x("//tbody/tr[1]");

    public SelenideElement checkTextOnPage(String text) {
        return $x(String.format("//*[text()='%s']", text));
    }

    public void openReports() {
        sidebarReports.shouldBe(visible);
        sidebarReports.click();
    }

    public void openDockers() {
        dockerModule.click();
        pageTitle.shouldHave(text("Dockers"));
    }

    public void openApplications() {
        applicationModule.click();
        pageTitle.shouldHave(text("Applications"));
    }

    public void openProjects() {
        projectModule.click();
        pageTitle.shouldHave(text("Projects"));
        projectStatusActive.shouldBe(visible);
        projectStatusSuspended.shouldBe(visible);
        projectStatusArchived.shouldBe(visible);
    }

    public void openCloudRequests() {
        cloudRequestsModule.click();
        pageTitle.shouldHave(text("Cloud Requests"));
    }

    public void openDockerErrors() {
        dockerErrorsModule.click();
        pageTitle.shouldHave(text("Docker Errors"));
    }

    public void checkingApplicationsFilterColumns() {
        applicationAppNameFilter.shouldBe(visible);
        appTypeFilter.shouldBe(visible);
        projectNameFilter.shouldBe(visible);
        statusFilter.shouldBe(visible);
        appNotesFilter.shouldBe(visible);
        appMonthlyChargeFilter.shouldBe(visible);
    }

    public void checkDockerInfo() {
        nameFilter.shouldBe(visible);
        nameFilter.shouldHave(text(" Name"));
        appNameFilter.shouldBe(visible);
        appNameFilter.shouldHave(text(" App Name"));
        projectFilter.shouldBe(visible);
        projectFilter.shouldHave(text(" Project"));
        dockerAccountNameFilter.shouldBe(visible);
        dockerAccountNameFilter.shouldHave(text(" Account Name"));
        systemIdFilter.shouldBe(visible);
        systemIdFilter.shouldHave(text(" System ID"));
        versionFilter.shouldBe(visible);
        versionFilter.shouldHave(text(" Version"));
        capacityFilter.shouldBe(visible);
        capacityFilter.shouldHave(text(" Capacity"));
        creditsFilter.shouldBe(visible);
        creditsFilter.shouldHave(text(" Credits"));
        activeSinceFilter.shouldBe(visible);
        activeSinceFilter.shouldHave(text(" Active Since"));
        lastCommunicationDateFilter.shouldBe(visible);
        lastCommunicationDateFilter.shouldHave(text(" Last Communication Date"));
        expirationDateFilter.shouldBe(visible);
        expirationDateFilter.shouldHave(text(" Expiration Date"));


        dockerFlexButton.click();
        pageTitle.shouldBe(visible);
        pageTitle.shouldHave(text("Docker"));

        back();
//        dockerReportInfo.shouldBe(visible);
//        dockerReportInfo.shouldHave(text(" checkUpdates"));
    }

    public void checkPaginator() {
        paginator.shouldBe(visible);
        thirdPage.click();
        exampleDocker.shouldBe(visible);
    }

    public void checkNotificationModalInfo() {
        projectNameFilter.shouldBe(visible);
        projectNameFilter.shouldHave(text(" Project Name"));
        appNameFilter.shouldBe(visible);
        appNameFilter.shouldHave(text(" Application Name"));
        dateFilter.shouldBe(visible);
        dateFilter.shouldHave(text(" Date"));
        errorColumn.shouldBe(visible);
        errorColumn.shouldHave(text(" Error"));
        audioLengthColumn.shouldBe(visible);
        audioLengthColumn.shouldHave(text(" Audio Length"));
        clientIpColumn.shouldBe(visible);
        clientIpColumn.shouldHave(text(" Client Ip"));
        requestIdColumn.shouldBe(visible);
        requestIdColumn.shouldHave(text(" RequestId"));
        costColumn.shouldBe(visible);
        costColumn.shouldHave(text(" Cost"));
        csvFileIcon.shouldBe(visible);
        cancelDateFormat.click();
        notificationIcon.click();
        cloudRequestInfoModalWindow.shouldBe(visible);
        modalInfoTitle.shouldBe(visible);
        modalInfoTitle.shouldHave(text("Cloud Request Info"));
        if (isPcmInfo.is(text("No"))) {
            isPcmInfo.shouldBe(visible);
        } else if (isPcmInfo.is(text("Yes"))) {
            isPcmInfo.shouldBe(visible);
        }
        closeButton.click();

    }

    public void checkDateRangeFilter() {
        dateRangeButton.shouldBe(visible);
        dateRangeButton.click();
        yearsOverlay.click();
        yearTwentyThree.click();
        monthsOverlay.click();
        mayMonth.click();
        dateFive.doubleClick();
        dateRangeSelectButton.click();
        dateRangeTestProject.shouldBe(visible);
    }

    public void checkProjectsFilters() {
        projectNameFilter.shouldBe(visible);
        projectNameFilter.shouldHave(text(" Project Name"));
        numberOfApplicationsFilter.shouldBe(visible);
        numberOfApplicationsFilter.shouldHave(text(" Number of Applications"));
        lastActivityFilter.shouldBe(visible);
        lastActivityFilter.shouldHave(text(" Last Activity"));
        lastThirtyDaysActivityFilter.shouldBe(visible);
        lastThirtyDaysActivityFilter.shouldHave(text(" Last 30 days Charge"));
        statusFilter.shouldBe(visible);
        statusFilter.shouldHave(text(" Status"));
    }

    public void checkDockerErrorsFiltersAndContent() {
        errorTypeFilter.shouldBe(visible);
        counterFilter.shouldBe(visible);
        timeIntervalFilter.shouldBe(visible);
        projectNameFilter.shouldBe(visible);
        applicationNameFilter.shouldBe(visible);
        dockerNameFilter.shouldBe(visible);
        fileNotFoundError.shouldBe(visible);
        errorCounter.shouldBe(visible);
        projectName.shouldBe(visible);
        applicationName.shouldBe(visible);
        dockerName.shouldBe(visible);
    }

    public void checkCsvFileIsDisplayed() {
        dockerModule.click();
        csvFileIcon.shouldBe(visible);
        applicationModule.click();
        csvFileIconSecond.shouldBe(visible);
        projectModule.click();
        csvFileIconSecond.shouldBe(visible);
        cloudRequestsModule.click();
        csvFileIcon.shouldBe(visible);
        dockerErrorsModule.click();
        csvFileIcon.shouldBe(visible);
    }

    public void checkAnalysisCoast() {
        cloudReportFirstLine
                .shouldHave(text("ANALYZE NOW PROJECT"))
                .shouldHave(text("LVA"))
                .shouldHave(text(" -2.5334"));
    }
}
