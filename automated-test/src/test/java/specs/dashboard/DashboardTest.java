package specs.dashboard;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.Test;
import specs.BaseTest;

import static specs.BaseConstant.LoginInformation.*;

public class DashboardTest extends BaseTest {

    @Description("Ticket ND-1002; https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1002")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkElevatePermissionLevel() {
        loginPage.logout();
        loginPage.login(LOGIN_WITHOUT_ORG_INFO, PASS_WITHOUT_ORG_INFO);
        dashboardPage.checkModalWindowElevatePermission();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1049 ;https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1064")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkFlexButtonsAndStatusOfProject() {
        sidebarBlock.openingDevelopmentTools();
        sidebarBlock.openingDashboard();
        dashboardPage.checkDashboardDropDowns();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1049")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkDockerOpening() {
        sidebarBlock.openingDevelopmentTools();
        sidebarBlock.openingDashboard();
        dashboardPage.clickDockerFlexButton();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1040")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkRequestsAndErrorsButtons() {
        sidebarBlock.openingDevelopmentTools();
        sidebarBlock.openingDashboard();
        dashboardPage.checkRequestsAndErrorTypesButtons();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1156")
    @Severity(SeverityLevel.MINOR)
    @Test
    public void checkBlockTextWithEmptyChartInfo() {
        sidebarBlock.openingDevelopmentTools();
        sidebarBlock.openingDashboard();
        dashboardPage.checkChartTextWithEmptyInfo();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1239")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkHeaderActiveProjectsAndApplicationsButtons() {
        dashboardPage.checkActiveHeaderActiveButtons();
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1286")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkNotificationRedirect() {
        sidebarBlock.openingDevelopmentTools();
        sidebarBlock.openingDashboard();
        dashboardPage.checkNotificationMessageIsClickable();
        dashboardPage.checkNotificationModuleIsOpened();
    }
}
