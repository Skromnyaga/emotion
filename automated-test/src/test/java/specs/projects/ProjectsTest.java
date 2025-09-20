package specs.projects;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.Test;
import specs.BaseTest;

import static specs.BaseConstant.ProjectInformation.APPROVE_ACTION;
import static specs.BaseConstant.ProjectInformation.TEST_PROJECT_NAME;

public class ProjectsTest extends BaseTest {

    @Description("")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkProjectsPage() {
        projectsPage.openProjectsModule();
        projectsPage.openTestProject();
        projectsPage.checkProjectInputs(TEST_PROJECT_NAME);
        projectsPage.setupDefaultProjectInfo();
        projectsPage.checkQuestionMark();
        projectsPage.checkSwitchButton();
        projectsPage.checkCreateNewProjectApplicationButton();
        projectsPage.openTestProject();
        projectsPage.checkListOfApplications();
        projectsPage.openTestProject();
        projectsPage.checkButtonPanel(APPROVE_ACTION);
        projectsPage.openTestApplication();
        projectsPage.suspendApplicationAndActivation(APPROVE_ACTION);
    }

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1135")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkApplicationsIsSuspendedInSuspendedProject() {
        projectsPage.openProjectsModule();
        projectsPage.suspendProject(APPROVE_ACTION);
        projectsPage.checkApplicationsIsSuspendedIntoSuspendedProject();
        projectsPage.activateProject(APPROVE_ACTION);
        projectsPage.checkApplicationsIsActiveIntoActiveProject();
    }

    @Description
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkAnalyzeNowProjectIsNotDisplayed() {
        sidebarBlock.openingDevelopmentTools();
        sidebarBlock.openingProjects();
        projectsPage.checkAnalyzeNowProjectIsDisappear();
    }
}
