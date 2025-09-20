package specs.adminTools.adminReports;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.Test;
import specs.BaseTest;

import static specs.BaseConstant.PaymentsReport.ORG_NAME;

public class PaymentsReportTest extends BaseTest {

    @Description("ND-1399")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void paymentsReportFilters() {
        paymentsReportPage.openingPaymentsReport();
        paymentsReportPage.checkingFiltersAndPaginator();
        paymentsReportPage.filteringByName(ORG_NAME);
        paymentsReportPage.filteringByDate();
    }
}
