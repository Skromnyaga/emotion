package specs.reports;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import specs.BaseTest;

public class ReportsTest extends BaseTest {

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-996 ;https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1027 ;https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1047 ; https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1032")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkDockerReports() {
        reportsPage.openReports();
        reportsPage.openDockers();
        reportsPage.checkDockerInfo();
        reportsPage.checkPaginator();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1037")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkCloudRequestInfo() {
        reportsPage.openReports();
        reportsPage.openCloudRequests();
        reportsPage.checkNotificationModalInfo();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1031")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkProjectsList() {
        reportsPage.openReports();
        reportsPage.openProjects();
        reportsPage.checkProjectsFilters();
        reportsPage.checkDateRangeFilter();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1038")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkDockerErrors() {
        reportsPage.openReports();
        reportsPage.openDockerErrors();
        reportsPage.checkDockerErrorsFiltersAndContent();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1188")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkCsvIconInReports() {
        reportsPage.openReports();
        reportsPage.checkCsvFileIsDisplayed();

    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1345")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkReportsApplicationsColumns() {
        reportsPage.openReports();
        reportsPage.openApplications();
        reportsPage.checkingApplicationsFilterColumns();
    }
}
