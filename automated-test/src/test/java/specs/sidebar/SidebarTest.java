package specs.sidebar;

import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import specs.BaseTest;

import static specs.BaseConstant.LoginInformation.PASSWORD;
import static specs.BaseConstant.LoginInformation.PLATINUM_ACCOUNT_LOGIN;

@Execution(ExecutionMode.CONCURRENT)
public class SidebarTest extends BaseTest {

    @Description("https://tahion-pro.youtrack.cloud/agiles/141-3/current?issue=ND-1200")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkSidebarGroups() {
        sidebarBlock.checkSidebar();
    }

    @Description("")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void checkAccountTier() {
        loginPage.logout();
        loginPage.login(PLATINUM_ACCOUNT_LOGIN, PASSWORD);
        sidebarBlock.openingAccountTier();
        sidebarBlock.checkingAccountTierBlocks();
    }
}