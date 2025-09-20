package pages.adminTools.adminReports;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static utils.CustomFramework.clickAndClear;

public class PaymentsReportPage {

    private final SelenideElement adminTools = $x("//div[contains(text(),'Admin Tools')]");
    private final SelenideElement reports = $x("//span[normalize-space()='Reports']");
    private final SelenideElement paymentsReport = $x("//a[normalize-space()='Payments Report']");
    private final SelenideElement pageTitle = $x("//div[@class='breadcrumbs__title']");
    private final SelenideElement dateFilter = $x("//input[@placeholder='Date']");
    private final SelenideElement firstDayOfMonthDateFilter = $x("//div[@class='dp__cell_inner dp__pointer dp__date_hover'][text()='1']");
    private final SelenideElement selectDateButton = $x("//span[@class='dp__action dp__select']");
    private final SelenideElement searchInput = $x("//input[@type='text']");
    private final SelenideElement paginator = $x("//div[@class='d-flex justify-content-between my-3']");
    private final SelenideElement paginatorButtonNext = $x("//div[@class='pagination-btn']");
    private final SelenideElement accountColumn = $x("//div[@class='base-table-th'][normalize-space()='Account']");
    private final SelenideElement amountColumn = $x("//div[@class='base-table-th'][normalize-space()='Amount']");
    private final SelenideElement dateColumn = $x("//div[@class='base-table-th'][normalize-space()='Date']");
    private final SelenideElement testYarivOrg = $x("//a[@href='/admin/organization/5134ba73-2864-4a7f-8e4f-6196297c6816?tab=inv'][text()='test-yariv']");
    private final SelenideElement testNewUniqueOrgTestName = $x("//a[@href='/admin/organization/8b91feeb-8fe7-4810-8dc7-da51b2434bfe?tab=inv'][text()='New unique organization test name']");
    private final SelenideElement reportLine = $x("//tbody/tr[1]");

    public void openingPaymentsReport() {
        adminTools.click();
        reports.click();
        paymentsReport.click();
        pageTitle.shouldHave(Condition.text("Payments Report"));
    }

    public void checkingFiltersAndPaginator() {
        dateFilter.shouldBe(visible);
        searchInput.shouldBe(visible);
        paginator.shouldBe(visible);
        accountColumn.shouldBe(visible);
        amountColumn.shouldBe(visible);
        dateColumn.shouldBe(visible);
    }

    public void filteringByName(String orgName) {
        searchInput.type(orgName);
        testYarivOrg.shouldBe(visible);
        testNewUniqueOrgTestName.shouldNotBe(visible);
        clickAndClear(searchInput);
        testNewUniqueOrgTestName.shouldBe(visible);
    }

    public void filteringByDate() {
        dateFilter.click();
        firstDayOfMonthDateFilter.doubleClick();
        selectDateButton.click();
        reportLine.shouldBe(visible);
    }
}
